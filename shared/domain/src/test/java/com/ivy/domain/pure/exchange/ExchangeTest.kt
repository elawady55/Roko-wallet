package com.ivy.domain.pure.exchange

import arrow.core.None
import arrow.core.Some
import com.ivy.data.model.ExchangeRate
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.PositiveDouble
import io.kotest.matchers.comparables.shouldBeEqualComparingTo
import io.kotest.matchers.shouldBe
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.math.BigDecimal
import java.math.RoundingMode

class ExchangeTest {
    /** Rates from base "USD": 1 USD = 0.5 EUR, 1 USD = 2 BGN. */
    private val rates = mapOf(
        ("USD" to "EUR") to 0.5,
        ("USD" to "BGN") to 2.0,
        ("EUR" to "USD") to 2.0,
    )

    private val getRate: suspend (String, String) -> ExchangeRate? = { base, to ->
        rates[base to to]?.let {
            ExchangeRate(
                baseCurrency = AssetCode.unsafe(base),
                currency = AssetCode.unsafe(to),
                rate = PositiveDouble.unsafe(it),
                manualOverride = false,
            )
        }
    }

    private suspend fun exchange(from: String?, to: String, amount: String) = exchange(
        data = ExchangeData(
            baseCurrency = "USD",
            fromCurrency = if (from == null) None else Some(from),
            toCurrency = to,
        ),
        amount = BigDecimal(amount),
        getExchangeRate = getRate,
    )

    @Test
    fun `same currency and zero amounts are returned as they are`() = runTest {
        // Given / When / Then
        exchange("EUR", "EUR", "10").getOrNull()!! shouldBeEqualComparingTo BigDecimal("10")
        exchange("EUR", "USD", "0").getOrNull()!! shouldBeEqualComparingTo BigDecimal.ZERO
    }

    @Test
    fun `from the base currency multiplies by the rate`() = runTest {
        // Given / When
        val result = exchange("USD", "EUR", "10").getOrNull()!!

        // Then
        result shouldBeEqualComparingTo BigDecimal("5.0")
    }

    @Test
    fun `to the base currency divides by the base rate`() = runTest {
        // Given / When
        val result = exchange("EUR", "USD", "10").getOrNull()!!

        // Then
        result shouldBeEqualComparingTo BigDecimal("20")
    }

    @Test
    fun `between two other currencies goes through the base currency`() = runTest {
        // Given: 10 EUR = 20 USD = 40 BGN
        // When
        val result = exchange("EUR", "BGN", "10").getOrNull()!!

        // Then
        result.setScale(2, RoundingMode.HALF_UP) shouldBeEqualComparingTo BigDecimal("40.00")
    }

    @Test
    fun `a missing currency or rate gives no result`() = runTest {
        // Given / When / Then
        exchange(null, "EUR", "10") shouldBe None
        exchange("", "EUR", "10") shouldBe None
        exchange("USD", "JPY", "10") shouldBe None
    }
}
