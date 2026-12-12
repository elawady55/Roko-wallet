package com.ivy.wallet.domain.deprecated.logic.currency

import com.ivy.data.db.dao.read.ExchangeRatesDao
import com.ivy.data.model.Account
import com.ivy.data.model.PlannedPaymentRule
import com.ivy.data.model.Transaction
import com.ivy.data.model.getToAccount
import com.ivy.data.model.getToValue
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.CurrencyRepository
import com.ivy.data.temp.migration.getAccountId
import com.ivy.data.temp.migration.getValue
import java.util.UUID
import javax.inject.Inject

class ExchangeRatesLogic @Inject constructor(
    private val exchangeRatesDao: ExchangeRatesDao,
    private val accountRepository: AccountRepository,
    private val currencyRepository: CurrencyRepository,
) {
    /** Sums the transactions' amounts in the base currency. */
    suspend fun sumInBaseCurrency(transactions: Iterable<Transaction>): Double {
        val baseCurrency = currencyRepository.getBaseCurrency().code
        val accounts = accountRepository.findAll()
        return transactions.sumOf {
            amountBaseCurrency(transaction = it, baseCurrency = baseCurrency, accounts = accounts)
        }
    }

    /** Sums the planned payments' amounts in the base currency. */
    suspend fun sumPlannedInBaseCurrency(plannedPayments: Iterable<PlannedPaymentRule>): Double {
        val baseCurrency = currencyRepository.getBaseCurrency().code
        val accounts = accountRepository.findAll()
        return plannedPayments.sumOf {
            amountBaseCurrency(plannedPayment = it, baseCurrency = baseCurrency, accounts = accounts)
        }
    }

    suspend fun amountBaseCurrency(
        plannedPayment: PlannedPaymentRule,
        baseCurrency: String,
        accounts: List<Account> // helper
    ): Double {
        return amountBaseCurrency(
            amount = plannedPayment.amount.value,
            accountId = plannedPayment.account.value,
            baseCurrency = baseCurrency,
            accounts = accounts
        )
    }

    suspend fun amountBaseCurrency(
        transaction: Transaction,
        baseCurrency: String,
        accounts: List<Account> // helper
    ): Double {
        return amountBaseCurrency(
            amount = transaction.getValue().toDouble(),
            accountId = transaction.getAccountId(),
            baseCurrency = baseCurrency,
            accounts = accounts
        )
    }

    suspend fun toAmountBaseCurrency(
        transaction: Transaction,
        baseCurrency: String,
        accounts: List<Account> // helper
    ): Double {
        val amount = transaction.getToValue()?.amount?.value?.toBigDecimal() ?: transaction.getValue()
        val toCurrency = accounts.find { it.id.value == transaction.getToAccount()?.value }?.asset?.code
            ?: return amount.toDouble() // no conversion

        return amountBaseCurrency(
            amount = amount.toDouble(),
            amountCurrency = toCurrency,
            baseCurrency = baseCurrency
        )
    }

    private suspend fun amountBaseCurrency(
        amount: Double,
        accountId: UUID,
        baseCurrency: String,
        accounts: List<Account> // helper
    ): Double {
        val trnCurrency = accounts.find { it.id.value == accountId }?.asset?.code
            ?: return amount // no conversion

        return amountBaseCurrency(
            amount = amount,
            amountCurrency = trnCurrency,
            baseCurrency = baseCurrency
        )
    }

    suspend fun amountBaseCurrency(
        amount: Double,
        amountCurrency: String,
        baseCurrency: String
    ): Double {
        return if (amountCurrency != baseCurrency) {
            // convert to base currency
            amount / exchangeRate(baseCurrency = baseCurrency, currency = amountCurrency)
        } else {
            // no conversion needed, return amount
            amount
        }
    }

    suspend fun convertAmount(
        baseCurrency: String,
        amount: Double,
        fromCurrency: String,
        toCurrency: String
    ): Double {
        if (fromCurrency == toCurrency) return amount

        val amountBaseCurrency =
            amount / exchangeRate(baseCurrency = baseCurrency, currency = fromCurrency)
        return amountBaseCurrency * exchangeRate(baseCurrency = baseCurrency, currency = toCurrency)
    }

    /**
     * base = BGN, currency = EUR => rate = 0.51
     */
    private suspend fun exchangeRate(
        baseCurrency: String,
        currency: String
    ): Double {
        val rate = exchangeRatesDao.findByBaseCurrencyAndCurrency(
            baseCurrency = baseCurrency,
            currency = currency
        )?.rate ?: return 1.0
        if (rate <= 0) {
            return 1.0
        }
        return rate
    }
}
