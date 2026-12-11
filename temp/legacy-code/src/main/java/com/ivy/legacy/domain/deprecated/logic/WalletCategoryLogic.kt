package com.ivy.wallet.domain.deprecated.logic

import com.ivy.base.legacy.Transaction
import com.ivy.base.legacy.TransactionHistoryItem
import com.ivy.base.model.TransactionType
import com.ivy.base.time.TimeProvider
import com.ivy.data.db.dao.read.AccountDao
import com.ivy.data.model.Category
import com.ivy.data.model.CategoryId
import com.ivy.data.repository.CurrencyRepository
import com.ivy.data.repository.TransactionRepository
import com.ivy.data.repository.mapper.TransactionMapper
import com.ivy.data.temp.migration.getAccountId
import com.ivy.legacy.data.model.filterOverdue
import com.ivy.legacy.data.model.filterUpcoming
import com.ivy.legacy.datamodel.temp.toDomain
import com.ivy.legacy.datamodel.temp.toLegacy
import com.ivy.legacy.datamodel.temp.toLegacyDomain
import com.ivy.wallet.domain.action.transaction.TrnsWithDateDivsAct
import com.ivy.wallet.domain.deprecated.logic.currency.ExchangeRatesLogic
import java.util.UUID
import javax.inject.Inject

class WalletCategoryLogic @Inject constructor(
    private val accountDao: AccountDao,
    private val currencyRepository: CurrencyRepository,
    private val exchangeRatesLogic: ExchangeRatesLogic,
    private val transactionRepository: TransactionRepository,
    private val transactionMapper: TransactionMapper,
    private val timeProvider: TimeProvider,
    private val trnsWithDateDivsAct: TrnsWithDateDivsAct,
) {

    suspend fun calculateCategoryBalance(
        category: Category,
        range: com.ivy.legacy.data.model.FromToTimeRange,
        accountFilterSet: Set<UUID> = emptySet(),
        transactions: List<Transaction> = emptyList()
    ): Double {
        val baseCurrency = currencyRepository.getBaseCurrency().code
        val accounts = accountDao.findAll().map { it.toLegacyDomain() }

        return historyByCategory(
            category,
            range = range,
            accountFilterSet = accountFilterSet,
            transactions = transactions
        )
            .sumOf {
                val amount = exchangeRatesLogic.amountBaseCurrency(
                    transaction = it,
                    baseCurrency = baseCurrency,
                    accounts = accounts
                )

                when (it.type) {
                    TransactionType.INCOME -> amount
                    TransactionType.EXPENSE -> -amount
                    TransactionType.TRANSFER -> 0.0 // TODO: Transfer zero operation
                }
            }
    }

    suspend fun calculateCategoryIncome(
        category: Category,
        range: com.ivy.legacy.data.model.FromToTimeRange,
        accountFilterSet: Set<UUID> = emptySet(),
    ): Double {
        return transactionRepository
            .findAllByCategoryAndTypeAndBetween(
                categoryId = category.id.value,
                type = TransactionType.INCOME,
                startDate = range.from(),
                endDate = range.to()
            ).map { it.toLegacy(transactionMapper) }
            .filter {
                accountFilterSet.isEmpty() || accountFilterSet.contains(it.accountId)
            }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun calculateCategoryIncome(
        incomeTransaction: List<Transaction>,
        accountFilterSet: Set<UUID> = emptySet()
    ): Double {
        return incomeTransaction
            .filter {
                accountFilterSet.isEmpty() || accountFilterSet.contains(it.accountId)
            }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun calculateCategoryExpenses(
        category: Category,
        range: com.ivy.legacy.data.model.FromToTimeRange,
        accountFilterSet: Set<UUID> = emptySet(),
    ): Double {
        return transactionRepository
            .findAllByCategoryAndTypeAndBetween(
                categoryId = category.id.value,
                type = TransactionType.EXPENSE,
                startDate = range.from(),
                endDate = range.to()
            )
            .map {
                it.toLegacy(transactionMapper)
            }
            .filter {
                accountFilterSet.isEmpty() || accountFilterSet.contains(it.accountId)
            }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun calculateCategoryExpenses(
        expenseTransactions: List<Transaction>,
        accountFilterSet: Set<UUID> = emptySet()
    ): Double {
        return expenseTransactions
            .filter {
                accountFilterSet.isEmpty() || accountFilterSet.contains(it.accountId)
            }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun calculateUnspecifiedBalance(range: com.ivy.legacy.data.model.FromToTimeRange): Double {
        return calculateUnspecifiedIncome(range) - calculateUnspecifiedExpenses(range)
    }

    suspend fun calculateUnspecifiedIncome(range: com.ivy.legacy.data.model.FromToTimeRange): Double {
        return transactionRepository
            .findAllUnspecifiedAndTypeAndBetween(
                type = TransactionType.INCOME,
                startDate = range.from(),
                endDate = range.to()
            ).map { it.toLegacy(transactionMapper) }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun calculateUnspecifiedExpenses(range: com.ivy.legacy.data.model.FromToTimeRange): Double {
        return transactionRepository
            .findAllUnspecifiedAndTypeAndBetween(
                type = TransactionType.EXPENSE,
                startDate = range.from(),
                endDate = range.to()
            ).map { it.toLegacy(transactionMapper) }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun historyByCategoryAccountWithDateDividers(
        category: Category,
        range: com.ivy.legacy.data.model.FromToTimeRange,
        accountFilterSet: Set<UUID>,
        transactions: List<Transaction> = emptyList()
    ): List<TransactionHistoryItem> {
        val trns = transactions.mapNotNull { it.toDomain(transactionMapper) }.ifEmpty {
            transactionRepository.findAllByCategoryAndBetween(
                categoryId = category.id.value,
                startDate = range.from(),
                endDate = range.to()
            )
        }.filter {
            accountFilterSet.isEmpty() || accountFilterSet.contains(it.getAccountId())
        }
        return withDateDividers(trns)
    }

    suspend fun historyByCategory(
        category: Category,
        range: com.ivy.legacy.data.model.FromToTimeRange,
        accountFilterSet: Set<UUID> = emptySet(),
        transactions: List<Transaction> = emptyList()
    ): List<Transaction> {
        val trans = transactions.ifEmpty {
            transactionRepository
                .findAllByCategoryAndBetween(
                    categoryId = category.id.value,
                    startDate = range.from(),
                    endDate = range.to()
                ).map { it.toLegacy(transactionMapper) }
        }

        return trans.filter {
            accountFilterSet.isEmpty() || accountFilterSet.contains(it.accountId)
        }
    }

    suspend fun historyUnspecified(range: com.ivy.legacy.data.model.FromToTimeRange): List<TransactionHistoryItem> {
        return withDateDividers(
            transactionRepository.findAllUnspecifiedAndBetween(
                startDate = range.from(),
                endDate = range.to()
            )
        )
    }

    private suspend fun withDateDividers(
        transactions: List<com.ivy.data.model.Transaction>
    ): List<TransactionHistoryItem> = trnsWithDateDivsAct(
        TrnsWithDateDivsAct.Input(
            baseCurrency = currencyRepository.getBaseCurrency().code,
            transactions = transactions
        )
    )

    suspend fun calculateUpcomingIncomeByCategory(
        category: Category,
        range: com.ivy.legacy.data.model.FromToTimeRange
    ): Double {
        return upcomingByCategory(category = category, range = range).map { it.toLegacy(transactionMapper) }
            .filter { it.type == TransactionType.INCOME }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun calculateUpcomingExpensesByCategory(
        category: Category,
        range: com.ivy.legacy.data.model.FromToTimeRange
    ): Double {
        return upcomingByCategory(category = category, range = range).map { it.toLegacy(transactionMapper) }
            .filter { it.type == TransactionType.EXPENSE }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun calculateUpcomingIncomeUnspecified(range: com.ivy.legacy.data.model.FromToTimeRange): Double {
        return upcomingUnspecified(range = range).map { it.toLegacy(transactionMapper) }
            .filter { it.type == TransactionType.INCOME }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun calculateUpcomingExpensesUnspecified(range: com.ivy.legacy.data.model.FromToTimeRange): Double {
        return upcomingUnspecified(range = range).map { it.toLegacy(transactionMapper) }
            .filter { it.type == TransactionType.EXPENSE }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun upcomingByCategory(
        category: Category,
        range: com.ivy.legacy.data.model.FromToTimeRange
    ): List<com.ivy.data.model.Transaction> {
        return transactionRepository.findAllDueToBetweenByCategory(
            categoryId = CategoryId(category.id.value),
            startDate = range.upcomingFrom(timeProvider),
            endDate = range.to()
        ).filterUpcoming(timeProvider)
    }

    suspend fun upcomingUnspecified(
        range: com.ivy.legacy.data.model.FromToTimeRange
    ): List<com.ivy.data.model.Transaction> {
        return transactionRepository.findAllDueToBetweenByCategoryUnspecified(
            startDate = range.upcomingFrom(timeProvider),
            endDate = range.to()
        ).filterUpcoming(timeProvider)
    }

    suspend fun calculateOverdueIncomeByCategory(
        category: Category,
        range: com.ivy.legacy.data.model.FromToTimeRange
    ): Double {
        return overdueByCategory(category, range = range).map { it.toLegacy(transactionMapper) }
            .filter { it.type == TransactionType.INCOME }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun calculateOverdueExpensesByCategory(
        category: Category,
        range: com.ivy.legacy.data.model.FromToTimeRange
    ): Double {
        return overdueByCategory(category, range = range).map { it.toLegacy(transactionMapper) }
            .filter { it.type == TransactionType.EXPENSE }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun calculateOverdueIncomeUnspecified(range: com.ivy.legacy.data.model.FromToTimeRange): Double {
        return overdueUnspecified(range = range).map { it.toLegacy(transactionMapper) }
            .filter { it.type == TransactionType.INCOME }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun calculateOverdueExpensesUnspecified(range: com.ivy.legacy.data.model.FromToTimeRange): Double {
        return overdueUnspecified(range = range).map { it.toLegacy(transactionMapper) }
            .filter { it.type == TransactionType.EXPENSE }
            .let { exchangeRatesLogic.sumInBaseCurrency(it) }
    }

    suspend fun overdueByCategory(
        category: Category,
        range: com.ivy.legacy.data.model.FromToTimeRange
    ): List<com.ivy.data.model.Transaction> {
        return transactionRepository.findAllDueToBetweenByCategory(
            categoryId = CategoryId(category.id.value),
            startDate = range.from(),
            endDate = range.overdueTo(timeProvider)
        )
            .filterOverdue(timeProvider)
    }

    suspend fun overdueUnspecified(
        range: com.ivy.legacy.data.model.FromToTimeRange
    ): List<com.ivy.data.model.Transaction> {
        return transactionRepository.findAllDueToBetweenByCategoryUnspecified(
            startDate = range.from(),
            endDate = range.overdueTo(timeProvider)
        ).filterOverdue(timeProvider)
    }
}
