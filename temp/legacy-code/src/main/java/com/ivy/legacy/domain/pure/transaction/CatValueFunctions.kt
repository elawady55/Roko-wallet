package com.ivy.wallet.domain.pure.transaction

import arrow.core.Option
import arrow.core.toOption
import com.ivy.base.model.TransactionType
import com.ivy.data.model.Account
import com.ivy.data.model.Transaction
import com.ivy.data.temp.migration.getAccountId
import com.ivy.data.temp.migration.getTransactionType
import com.ivy.data.temp.migration.getValue
import com.ivy.frp.SideEffect
import java.math.BigDecimal
import java.util.UUID

typealias CategoryValueFunction = SuspendValueFunction<CategoryValueFunctions.Argument>

object CategoryValueFunctions {
    data class Argument(
        val categoryId: UUID?,
        val accounts: List<Account>,

        @SideEffect
        val exchangeToBaseCurrency: suspend (
            fromCurrency: Option<String>,
            amount: BigDecimal
        ) -> Option<BigDecimal>
    )

    suspend fun balance(
        transaction: Transaction,
        arg: Argument,
    ): BigDecimal = with(transaction) {
        if (this.category?.value == arg.categoryId) {
            when (getTransactionType()) {
                TransactionType.INCOME -> getValue().toBaseCurrencyOrZero(arg, getAccountId())
                TransactionType.EXPENSE -> getValue().toBaseCurrencyOrZero(arg, getAccountId()).negate()
                TransactionType.TRANSFER -> BigDecimal.ZERO
            }
        } else {
            BigDecimal.ZERO
        }
    }

    suspend fun income(
        transaction: Transaction,
        arg: Argument,
    ): BigDecimal = with(transaction) {
        if (this.category?.value == arg.categoryId) {
            when (getTransactionType()) {
                TransactionType.INCOME -> getValue().toBaseCurrencyOrZero(arg, getAccountId())
                else -> BigDecimal.ZERO
            }
        } else {
            BigDecimal.ZERO
        }
    }

    suspend fun expense(
        transaction: Transaction,
        arg: Argument,
    ): BigDecimal = with(transaction) {
        if (this.category?.value == arg.categoryId) {
            when (getTransactionType()) {
                TransactionType.EXPENSE -> getValue().toBaseCurrencyOrZero(arg, getAccountId())
                else -> BigDecimal.ZERO
            }
        } else {
            BigDecimal.ZERO
        }
    }

    suspend fun incomeCount(
        transaction: Transaction,
        arg: Argument,
    ): BigDecimal = with(transaction) {
        if (this.category?.value == arg.categoryId) {
            when (getTransactionType()) {
                TransactionType.INCOME -> BigDecimal.ONE
                else -> BigDecimal.ZERO
            }
        } else {
            BigDecimal.ZERO
        }
    }

    suspend fun expenseCount(
        transaction: Transaction,
        arg: Argument,
    ): BigDecimal = with(transaction) {
        if (this.category?.value == arg.categoryId) {
            when (getTransactionType()) {
                TransactionType.EXPENSE -> BigDecimal.ONE
                else -> BigDecimal.ZERO
            }
        } else {
            BigDecimal.ZERO
        }
    }

    private suspend fun BigDecimal.toBaseCurrencyOrZero(
        arg: Argument,
        accountId: UUID
    ): BigDecimal {
        return this.convertToBaseCurrency(
            arg = arg,
            accountId = accountId
        ).orNull() ?: BigDecimal.ZERO
    }

    private suspend fun BigDecimal.convertToBaseCurrency(
        accountId: UUID,
        arg: Argument
    ): Option<BigDecimal> {
        val trnCurrency = arg.accounts.find { it.id.value == accountId }?.asset?.code.toOption()
        return arg.exchangeToBaseCurrency(trnCurrency, this)
    }
}
