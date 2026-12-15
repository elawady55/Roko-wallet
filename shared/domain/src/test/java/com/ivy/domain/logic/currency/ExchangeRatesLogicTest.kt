package com.ivy.domain.logic.currency

import com.ivy.data.model.ExchangeRate
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.PositiveDouble
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.CurrencyRepository
import com.ivy.data.repository.ExchangeRatesRepository
import com.ivy.domain.TestData
import io.kotest.matchers.doubles.plusOrMinus
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class ExchangeRatesLogicTest {
    private val usd = TestData.account(currency = "USD")
    private val eur = TestData.account(currency = "EUR")
    private val ratesRepository = mockk<ExchangeRatesRepository>()
    private val accountRepository = mockk<AccountRepository>()
    private val currencyRepository = mockk<CurrencyRepository>()
    private val logic = ExchangeRatesLogic(ratesRepository, accountRepository, currencyRepository)

    @Before
    fun setUp() {
        // 1 USD = 0.5 EUR; no other rates
        coEvery { ratesRepository.findRate(any(), any()) } returns null
        coEvery { ratesRepository.findRate("USD", "EUR") } returns ExchangeRate(
            baseCurrency = AssetCode.unsafe("USD"),
            currency = AssetCode.unsafe("EUR"),
            rate = PositiveDouble.unsafe(0.5),
            manualOverride = false,
        )
        coEvery { currencyRepository.getBaseCurrency() } returns AssetCode.unsafe("USD")
        coEvery { accountRepository.findAll() } returns listOf(usd, eur)
    }

    @Test
    fun `amounts in another currency are divided by the base rate`() = runTest {
        // Given / When / Then
        logic.amountBaseCurrency(amount = 10.0, amountCurrency = "EUR", baseCurrency = "USD") shouldBe 20.0
        logic.amountBaseCurrency(amount = 10.0, amountCurrency = "USD", baseCurrency = "USD") shouldBe 10.0
    }

    @Test
    fun `a missing rate counts as 1`() = runTest {
        // Given / When / Then
        logic.amountBaseCurrency(amount = 10.0, amountCurrency = "JPY", baseCurrency = "USD") shouldBe 10.0
    }

    @Test
    fun `convertAmount goes through the base currency`() = runTest {
        // Given / When / Then
        logic.convertAmount(baseCurrency = "USD", amount = 10.0, fromCurrency = "USD", toCurrency = "EUR") shouldBe 5.0
        logic.convertAmount(baseCurrency = "USD", amount = 10.0, fromCurrency = "EUR", toCurrency = "EUR") shouldBe 10.0
    }

    @Test
    fun `sums transactions in the base currency using each account's currency`() = runTest {
        // Given
        val trns = listOf(TestData.expense(10.0, eur), TestData.income(5.0, usd))

        // When
        val result = logic.sumInBaseCurrency(trns)

        // Then
        result shouldBe (25.0 plusOrMinus 1e-9)
    }

    @Test
    fun `transfer to-amount uses the destination account's currency`() = runTest {
        // Given: 30 USD sent, 10 EUR received (= 20 USD)
        val transfer = TestData.transfer(amount = 30.0, from = usd, to = eur, toAmount = 10.0)

        // When
        val result = logic.toAmountBaseCurrency(transfer, baseCurrency = "USD", accounts = listOf(usd, eur))

        // Then
        result shouldBe 20.0
    }
}
