package com.ivy.common

import io.kotest.matchers.doubles.plusOrMinus
import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.shouldBe
import org.junit.After
import org.junit.Before
import org.junit.Test
import java.util.Locale

class CalculateTest {
    private lateinit var defaultLocale: Locale

    @Before
    fun setUp() {
        defaultLocale = Locale.getDefault()
        Locale.setDefault(Locale.US)
    }

    @After
    fun tearDown() {
        Locale.setDefault(defaultLocale)
    }

    @Test
    fun `follows operator precedence with the calculator symbols`() {
        // Given / When / Then
        calculate("1+2×3") shouldBe 7.0
        calculate("10÷4") shouldBe 2.5
        calculate("7−2") shouldBe 5.0
    }

    @Test
    fun `handles decimals, grouping and parentheses`() {
        // Given / When / Then
        calculate("1.5×2") shouldBe 3.0
        calculate("1,000+0.25") shouldBe 1000.25
        calculate("2×(3+4)") shouldBe 14.0
        calculate("0.1+0.2")!! shouldBe (0.3 plusOrMinus 1e-9)
    }

    @Test
    fun `a leading minus is a negative number`() {
        // Given / When / Then
        calculate("−5+3") shouldBe -2.0
        calculate("-5×2") shouldBe -10.0
    }

    @Test
    fun `an incomplete expression gives null`() {
        // Given / When / Then
        calculate("1+").shouldBeNull()
        calculate("×").shouldBeNull()
        calculate("").shouldBeNull()
    }
}
