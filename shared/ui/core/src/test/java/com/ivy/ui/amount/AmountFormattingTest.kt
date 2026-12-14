package com.ivy.ui.amount

import io.kotest.matchers.shouldBe
import org.junit.After
import org.junit.Before
import org.junit.Test
import java.util.Locale

class AmountFormattingTest {
    private lateinit var originalLocale: Locale

    @Before
    fun setUp() {
        originalLocale = Locale.getDefault()
        Locale.setDefault(Locale.US)
    }

    @After
    fun tearDown() {
        Locale.setDefault(originalLocale)
    }

    @Test
    fun `fiat amounts get two decimals and grouping`() {
        // Given / When
        val result = 1234.5.format("USD")

        // Then
        result shouldBe "1,234.50"
    }

    @Test
    fun `crypto amounts drop trailing zeros`() {
        // Given / When / Then
        0.00012.format("BTC") shouldBe "0.00012"
        2.0.format("BTC") shouldBe "2"
    }

    @Test
    fun `big amounts are shortened`() {
        // Given / When / Then
        shouldShortAmount(150_000.0) shouldBe true
        shouldShortAmount(99_999.0) shouldBe false
        shortenAmount(150_000.0) shouldBe "150k"
        shortenAmount(1_250_000.0) shouldBe "1.25m"
    }

    @Test
    fun `input amount is regrouped and limited to two decimals for fiat`() {
        // Given / When / Then
        formatInputAmount(currency = "USD", amount = "1234", newSymbol = "5") shouldBe "12,345"
        formatInputAmount(currency = "USD", amount = "1.25", newSymbol = "1") shouldBe null
        "1,234.5".amountToDoubleOrNull() shouldBe 1234.5
    }
}
