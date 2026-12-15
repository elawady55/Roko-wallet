package com.ivy.domain.pure.transaction

import arrow.core.Some
import arrow.core.nonEmptyListOf
import com.ivy.domain.TestData
import io.kotest.matchers.comparables.shouldBeEqualComparingTo
import io.kotest.matchers.shouldBe
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.math.BigDecimal
import java.time.ZoneId

class TrnFunctionsTest {
    private val usd = TestData.account(currency = "USD")
    private val eur = TestData.account(currency = "EUR")

    @Test
    fun `transactions are split by type`() {
        // Given
        val income = TestData.income(1.0, usd)
        val expense = TestData.expense(1.0, usd)
        val transfer = TestData.transfer(1.0, usd, eur)
        val all = listOf(income, expense, transfer)

        // When / Then
        incomes(all) shouldBe listOf(income)
        expenses(all) shouldBe listOf(expense)
        transfers(all) shouldBe listOf(transfer)
    }

    @Test
    fun `due dates today or later are upcoming and earlier ones overdue`() {
        // Given
        val trn = TestData.expense(1.0, usd)
        val dueDate = trn.time.atZone(ZoneId.systemDefault()).toLocalDate()

        // When / Then
        isUpcoming(trn, dueDate) shouldBe true
        isUpcoming(trn, dueDate.minusDays(1)) shouldBe true
        isUpcoming(trn, dueDate.plusDays(1)) shouldBe false
        isOverdue(trn, dueDate.plusDays(1)) shouldBe true
        isOverdue(trn, dueDate) shouldBe false
    }

    @Test
    fun `transaction currency comes from its account, or the base currency`() {
        // Given
        val trn = TestData.expense(1.0, eur)

        // When / Then
        trnCurrency(trn, listOf(usd, eur), "USD") shouldBe Some("EUR")
        trnCurrency(trn, listOf(usd), "USD") shouldBe Some("USD")
    }

    @Test
    fun `folding sums every value function over all transactions`() = runTest {
        // Given
        val trns = listOf(TestData.income(10.0, usd), TestData.expense(4.0, usd), TestData.income(1.5, usd))

        // When
        val result = foldTransactionsSuspend(
            transactions = trns,
            valueFunctions = nonEmptyListOf(
                { t, id -> AccountValueFunctions.income(t, id) },
                { t, id -> AccountValueFunctions.expense(t, id) },
            ),
            arg = usd.id.value,
        )
        val balance = sumTrns(trns, { t, id: java.util.UUID -> AccountValueFunctions.balance(t, id) }, usd.id.value)

        // Then
        result[0] shouldBeEqualComparingTo BigDecimal("11.5")
        result[1] shouldBeEqualComparingTo BigDecimal("4.0")
        balance shouldBeEqualComparingTo BigDecimal("7.5")
    }
}
