package com.ivy.domain.pure.transaction

import arrow.core.Option
import arrow.core.Some
import com.ivy.domain.TestData
import com.ivy.domain.pure.exchange.ExchangeData
import io.kotest.matchers.comparables.shouldBeEqualComparingTo
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.math.BigDecimal

class WalletValueFunctionsTest {
    private val usd = TestData.account(currency = "USD")
    private val eur = TestData.account(currency = "EUR")
    private val outside = TestData.account(currency = "USD")

    /** 1 EUR = 2 USD; amounts already in the base currency stay as they are. */
    private val exchange: suspend (ExchangeData, BigDecimal) -> Option<BigDecimal> = { data, amount ->
        val from = data.fromCurrency.getOrNull()
        Some(if (from == "EUR" && data.toCurrency == "USD") amount * BigDecimal(2) else amount)
    }

    private val arg = WalletValueFunctions.Argument(
        accounts = listOf(usd, eur),
        baseCurrency = "USD",
        exchange = exchange,
    )

    @Test
    fun `income and expense are exchanged to the base currency`() = runTest {
        // Given
        val income = TestData.income(10.0, eur)
        val expense = TestData.expense(5.0, usd)

        // When / Then
        WalletValueFunctions.income(income, arg) shouldBeEqualComparingTo BigDecimal("20.0")
        WalletValueFunctions.expense(expense, arg) shouldBeEqualComparingTo BigDecimal("5.0")
        WalletValueFunctions.income(expense, arg) shouldBeEqualComparingTo BigDecimal.ZERO
    }

    @Test
    fun `transfer income counts the received amount in the destination currency`() = runTest {
        // Given: 100 USD sent, 40 EUR received (= 80 USD)
        val transfer = TestData.transfer(amount = 100.0, from = usd, to = eur, toAmount = 40.0)

        // When
        val result = WalletValueFunctions.transferIncome(transfer, arg)

        // Then
        result shouldBeEqualComparingTo BigDecimal("80.0")
    }

    @Test
    fun `transfer expense counts the sent amount in the source currency`() = runTest {
        // Given: 40 EUR sent (= 80 USD), 100 USD received
        val transfer = TestData.transfer(amount = 40.0, from = eur, to = usd, toAmount = 100.0)

        // When
        val result = WalletValueFunctions.transferExpenses(transfer, arg)

        // Then
        result shouldBeEqualComparingTo BigDecimal("80.0")
    }

    @Test
    fun `transfers only count for accounts in the argument`() = runTest {
        // Given
        val toOutside = TestData.transfer(amount = 10.0, from = usd, to = outside)
        val fromOutside = TestData.transfer(amount = 10.0, from = outside, to = usd)

        // When / Then
        WalletValueFunctions.transferIncome(toOutside, arg) shouldBeEqualComparingTo BigDecimal.ZERO
        WalletValueFunctions.transferExpenses(fromOutside, arg) shouldBeEqualComparingTo BigDecimal.ZERO
        WalletValueFunctions.transferExpenses(toOutside, arg) shouldBeEqualComparingTo BigDecimal("10.0")
        WalletValueFunctions.transferIncome(fromOutside, arg) shouldBeEqualComparingTo BigDecimal("10.0")
    }
}
