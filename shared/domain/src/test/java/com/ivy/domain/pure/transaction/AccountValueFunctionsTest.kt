package com.ivy.domain.pure.transaction

import com.ivy.domain.TestData
import io.kotest.matchers.comparables.shouldBeEqualComparingTo
import org.junit.Test
import java.math.BigDecimal

class AccountValueFunctionsTest {
    private val account = TestData.account()
    private val other = TestData.account()

    @Test
    fun `balance adds incomes and subtracts expenses`() {
        // Given
        val income = TestData.income(10.0, account)
        val expense = TestData.expense(4.0, account)

        // When / Then
        AccountValueFunctions.balance(income, account.id.value) shouldBeEqualComparingTo BigDecimal("10.0")
        AccountValueFunctions.balance(expense, account.id.value) shouldBeEqualComparingTo BigDecimal("-4.0")
    }

    @Test
    fun `balance of a transfer depends on the direction`() {
        // Given
        val out = TestData.transfer(amount = 10.0, from = account, to = other, toAmount = 8.0)
        val incoming = TestData.transfer(amount = 10.0, from = other, to = account, toAmount = 8.0)
        val unrelated = TestData.transfer(amount = 10.0, from = other, to = other)
        val toSelf = TestData.transfer(amount = 10.0, from = account, to = account, toAmount = 12.0)

        // When / Then
        AccountValueFunctions.balance(out, account.id.value) shouldBeEqualComparingTo BigDecimal("-10.0")
        AccountValueFunctions.balance(incoming, account.id.value) shouldBeEqualComparingTo BigDecimal("8.0")
        AccountValueFunctions.balance(unrelated, account.id.value) shouldBeEqualComparingTo BigDecimal.ZERO
        AccountValueFunctions.balance(toSelf, account.id.value) shouldBeEqualComparingTo BigDecimal("2.0")
    }

    @Test
    fun `income and expense only count the account's own transactions`() {
        // Given
        val income = TestData.income(10.0, account)
        val otherIncome = TestData.income(10.0, other)
        val expense = TestData.expense(3.0, account)

        // When / Then
        AccountValueFunctions.income(income, account.id.value) shouldBeEqualComparingTo BigDecimal("10.0")
        AccountValueFunctions.income(otherIncome, account.id.value) shouldBeEqualComparingTo BigDecimal.ZERO
        AccountValueFunctions.income(expense, account.id.value) shouldBeEqualComparingTo BigDecimal.ZERO
        AccountValueFunctions.expense(expense, account.id.value) shouldBeEqualComparingTo BigDecimal("3.0")
    }

    @Test
    fun `transfer income uses the received amount and transfer expense the sent amount`() {
        // Given
        val transfer = TestData.transfer(amount = 10.0, from = account, to = other, toAmount = 8.0)

        // When / Then
        AccountValueFunctions.transferIncome(transfer, other.id.value) shouldBeEqualComparingTo BigDecimal("8.0")
        AccountValueFunctions.transferIncome(transfer, account.id.value) shouldBeEqualComparingTo BigDecimal.ZERO
        AccountValueFunctions.transferExpense(transfer, account.id.value) shouldBeEqualComparingTo BigDecimal("10.0")
        AccountValueFunctions.transferExpense(transfer, other.id.value) shouldBeEqualComparingTo BigDecimal.ZERO
    }
}
