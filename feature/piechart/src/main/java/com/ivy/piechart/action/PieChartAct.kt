package com.ivy.piechart.action

import androidx.compose.ui.graphics.toArgb
import com.ivy.base.legacy.Transaction
import com.ivy.base.model.TransactionType
import com.ivy.base.resource.ResourceProvider
import com.ivy.data.model.Category
import com.ivy.data.model.CategoryId
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.IconAsset
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.repository.CategoryRepository
import com.ivy.data.repository.mapper.TransactionMapper
import com.ivy.design.system.colors.ItemColors.RedLight
import com.ivy.legacy.datamodel.Account
import com.ivy.legacy.datamodel.temp.toDomain
import com.ivy.legacy.datamodel.temp.toLegacy
import com.ivy.piechart.CategoryAmount
import com.ivy.ui.R
import com.ivy.wallet.domain.action.account.AccountsAct
import com.ivy.wallet.domain.action.category.CategoryIncomeWithAccountFiltersAct
import com.ivy.wallet.domain.action.transaction.CalcTrnsIncomeExpenseAct
import com.ivy.wallet.domain.action.transaction.TrnsWithRangeAndAccFiltersAct
import com.ivy.wallet.domain.pure.account.filterExcluded
import com.ivy.wallet.domain.pure.data.IncomeExpenseTransferPair
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.math.BigDecimal
import java.util.UUID
import javax.inject.Inject

class PieChartAct @Inject constructor(
    private val resourceProvider: ResourceProvider,
    private val accountsAct: AccountsAct,
    private val trnsWithRangeAndAccFiltersAct: TrnsWithRangeAndAccFiltersAct,
    private val calcTrnsIncomeExpenseAct: CalcTrnsIncomeExpenseAct,
    private val categoryRepository: CategoryRepository,
    private val categoryIncomeWithAccountFiltersAct: CategoryIncomeWithAccountFiltersAct,
    private val transactionMapper: TransactionMapper,
) {

    private val accountTransfersCategory =
        Category(
            name = NotBlankTrimmedString.unsafe(resourceProvider.getString(R.string.account_transfers)),
            color = ColorInt(RedLight.toArgb()),
            icon = IconAsset.unsafe("transfer"),
            id = CategoryId(UUID.randomUUID()),
            orderNum = 0.0,
        )

    suspend operator fun invoke(input: Input): Output = withContext(Dispatchers.IO) {
        val accountsUsed = usableAccounts(input.accountIdFilterList, accountsAct())
        val accountIdFilterSet = accountsUsed.map { it.id }.toHashSet()

        val transactions = if (input.existingTransactions.isNotEmpty()) {
            input.existingTransactions.mapNotNull { it.toDomain(transactionMapper) }
        } else {
            trnsWithRangeAndAccFiltersAct(
                TrnsWithRangeAndAccFiltersAct.Input(
                    range = input.range,
                    accountIdFilterSet = accountIdFilterSet
                )
            )
        }
        // The category screens still show legacy transactions.
        val legacyTransactions = input.existingTransactions.ifEmpty {
            transactions.map { it.toLegacy(transactionMapper) }
        }

        val incomeExpenseTransfer = calcTrnsIncomeExpenseAct(
            CalcTrnsIncomeExpenseAct.Input(
                transactions = transactions,
                accounts = accountsUsed,
                baseCurrency = input.baseCurrency
            )
        )

        val categoryAmounts = calculateCategoryAmounts(
            type = input.type,
            baseCurrency = input.baseCurrency,
            // add null element for unspecified category
            allCategories = categoryRepository.findAll().plus(null),
            transactions = transactions,
            legacyTransactions = legacyTransactions,
            accountsUsed = accountsUsed,
            addAssociatedTransToCategoryAmt = input.existingTransactions.isNotEmpty()
        )

        val withTransfers = addAccountTransfersCategory(
            showAccountTransfersCategory = input.showAccountTransfersCategory,
            type = input.type,
            accountIdFilterSet = input.accountIdFilterList.toHashSet(),
            incomeExpenseTransfer = incomeExpenseTransfer,
            categoryAmounts = categoryAmounts,
            transactions = legacyTransactions
        )

        val totalAmount = calculateTotalAmount(
            type = input.type,
            treatTransferAsIncExp = input.treatTransferAsIncExp,
            incExpQuad = incomeExpenseTransfer
        )

        Output(totalAmount.toDouble(), withTransfers.toImmutableList())
    }

    private fun usableAccounts(
        accountIdFilterList: List<UUID>,
        allAccounts: List<Account>,
    ): List<Account> = if (accountIdFilterList.isEmpty()) {
        filterExcluded(allAccounts)
    } else {
        allAccounts.filter { accountIdFilterList.contains(it.id) }
    }

    private suspend fun calculateCategoryAmounts(
        type: TransactionType,
        baseCurrency: String,
        allCategories: List<Category?>,
        transactions: List<com.ivy.data.model.Transaction>,
        legacyTransactions: List<Transaction>,
        accountsUsed: List<Account>,
        addAssociatedTransToCategoryAmt: Boolean,
    ): List<CategoryAmount> = allCategories.map { category ->
        val categoryTransactions = if (addAssociatedTransToCategoryAmt) {
            legacyTransactions.filter { it.type == type && it.categoryId == category?.id?.value }
        } else {
            emptyList()
        }

        val catIncomeExpense = categoryIncomeWithAccountFiltersAct(
            CategoryIncomeWithAccountFiltersAct.Input(
                transactions = transactions,
                accountFilterList = accountsUsed,
                category = category,
                baseCurrency = baseCurrency
            )
        )

        CategoryAmount(
            category = category,
            amount = when (type) {
                TransactionType.INCOME -> catIncomeExpense.income.toDouble()
                TransactionType.EXPENSE -> catIncomeExpense.expense.toDouble()
                else -> error("not supported transactionType - $type")
            },
            associatedTransactions = categoryTransactions,
            isCategoryUnspecified = category == null
        )
    }.filter { it.amount != 0.0 }
        .sortedByDescending { it.amount }

    private fun calculateTotalAmount(
        type: TransactionType,
        treatTransferAsIncExp: Boolean,
        incExpQuad: IncomeExpenseTransferPair,
    ): BigDecimal = when (type) {
        TransactionType.INCOME ->
            incExpQuad.income +
                if (treatTransferAsIncExp) incExpQuad.transferIncome else BigDecimal.ZERO

        TransactionType.EXPENSE ->
            incExpQuad.expense +
                if (treatTransferAsIncExp) incExpQuad.transferExpense else BigDecimal.ZERO

        else -> BigDecimal.ZERO
    }

    private fun addAccountTransfersCategory(
        showAccountTransfersCategory: Boolean,
        type: TransactionType,
        accountIdFilterSet: Set<UUID>,
        transactions: List<Transaction>,
        incomeExpenseTransfer: IncomeExpenseTransferPair,
        categoryAmounts: List<CategoryAmount>,
    ): List<CategoryAmount> {
        val noTransfers = incomeExpenseTransfer.transferIncome == BigDecimal.ZERO &&
            incomeExpenseTransfer.transferExpense == BigDecimal.ZERO
        if (!showAccountTransfersCategory || noTransfers) {
            return categoryAmounts.sortedByDescending { it.amount }
        }

        val amt = if (type == TransactionType.INCOME) {
            incomeExpenseTransfer.transferIncome.toDouble()
        } else {
            incomeExpenseTransfer.transferExpense.toDouble()
        }

        val categoryTrans = transactions
            .filter { it.type == TransactionType.TRANSFER }
            .filter {
                if (type == TransactionType.EXPENSE) {
                    accountIdFilterSet.contains(it.accountId)
                } else {
                    accountIdFilterSet.contains(it.toAccountId)
                }
            }

        return categoryAmounts.plus(
            CategoryAmount(
                category = accountTransfersCategory,
                amount = amt,
                associatedTransactions = categoryTrans,
                isCategoryUnspecified = true
            )
        ).sortedByDescending { it.amount }
    }

    data class Input(
        val baseCurrency: String,
        val range: com.ivy.legacy.data.model.FromToTimeRange,
        val type: TransactionType,
        val accountIdFilterList: List<UUID>,
        val treatTransferAsIncExp: Boolean = false,
        val showAccountTransfersCategory: Boolean = treatTransferAsIncExp,
        val existingTransactions: List<Transaction> = emptyList(),
    )

    data class Output(val totalAmount: Double, val categoryAmounts: ImmutableList<CategoryAmount>)
}
