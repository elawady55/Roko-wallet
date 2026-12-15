package com.ivy.ui.amount

import com.ivy.ui.currency.IvyCurrency
import io.kotest.matchers.shouldBe
import org.junit.Test

class WalletUtilTest {
    @Test
    fun `balance prefix shows a sign only when one side is zero`() {
        // Given / When / Then
        balancePrefix(income = 10.0, expenses = 5.0) shouldBe null
        balancePrefix(income = 10.0, expenses = 0.0) shouldBe "+"
        balancePrefix(income = 0.0, expenses = -5.0) shouldBe "-"
        balancePrefix(income = 0.0, expenses = 0.0) shouldBe null
    }

    @Test
    fun `compact prefix follows the sign of the balance`() {
        // Given / When / Then
        compactBalancePrefix(income = 10.0, expenses = 5.0) shouldBe "+"
        compactBalancePrefix(income = 1.0, expenses = 5.0) shouldBe "-"
        compactBalancePrefix(income = 5.0, expenses = 5.0) shouldBe ""
    }

    @Test
    fun `crypto currencies are known and have more decimal places`() {
        // Given / When / Then
        IvyCurrency.fromCode("BTC")?.isCrypto shouldBe true
        IvyCurrency.fromCode("") shouldBe null
        IvyCurrency.getDecimalPlaces("BTC") shouldBe 18
    }
}
