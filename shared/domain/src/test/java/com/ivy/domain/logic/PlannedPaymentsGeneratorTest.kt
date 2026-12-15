package com.ivy.domain.logic

import com.ivy.base.model.TransactionType
import com.ivy.data.model.Expense
import com.ivy.data.model.IntervalType
import com.ivy.data.model.PlannedPaymentRule
import com.ivy.data.model.PlannedPaymentRuleId
import com.ivy.data.model.Transaction
import com.ivy.data.model.primitive.NonNegativeDouble
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.TransactionRepository
import com.ivy.data.repository.mapper.TransactionMapper
import com.ivy.domain.TestData
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import java.time.Instant
import java.util.UUID

class PlannedPaymentsGeneratorTest {
    private val account = TestData.account()
    private val accountRepository = mockk<AccountRepository>()
    private val transactionRepository = mockk<TransactionRepository>()
    private val saved = mutableListOf<Transaction>()
    private val generator = PlannedPaymentsGenerator(TransactionMapper(accountRepository), transactionRepository)
    private val start = Instant.parse("2024-01-31T10:00:00Z")

    private fun rule(oneTime: Boolean, intervalN: Int? = null, intervalType: IntervalType? = null) =
        PlannedPaymentRule(
            id = PlannedPaymentRuleId(UUID.randomUUID()),
            startDate = start,
            intervalN = intervalN,
            intervalType = intervalType,
            oneTime = oneTime,
            type = TransactionType.EXPENSE,
            account = account.id,
            amount = NonNegativeDouble.unsafe(25.0),
            category = null,
            title = NotBlankTrimmedString.unsafe("Rent"),
            description = null,
        )

    @Before
    fun setUp() {
        coEvery { accountRepository.findById(account.id) } returns account
        coEvery { transactionRepository.deletedByRecurringRuleIdAndNoDateTime(any()) } just runs
        coEvery { transactionRepository.save(capture(saved)) } just runs
    }

    @Test
    fun `a one-time rule without transactions creates one planned transaction`() = runTest {
        // Given
        val rule = rule(oneTime = true)
        coEvery { transactionRepository.findAllByRecurringRuleId(rule.id.value) } returns emptyList()

        // When
        generator.generate(rule)

        // Then
        coVerify { transactionRepository.deletedByRecurringRuleIdAndNoDateTime(rule.id.value) }
        saved shouldHaveSize 1
        val trn = saved.single().shouldBeInstanceOf<Expense>()
        trn.time shouldBe start
        trn.settled shouldBe false
        trn.value.amount.value shouldBe 25.0
        trn.title?.value shouldBe "Rent"
        trn.metadata.recurringRuleId shouldBe rule.id.value
    }

    @Test
    fun `a one-time rule that already has a transaction creates nothing`() = runTest {
        // Given
        val rule = rule(oneTime = true)
        coEvery { transactionRepository.findAllByRecurringRuleId(rule.id.value) } returns
            listOf(TestData.expense(25.0, account))

        // When
        generator.generate(rule)

        // Then
        saved shouldHaveSize 0
    }

    @Test
    fun `a monthly rule creates three years of payments after the ones that already exist`() = runTest {
        // Given: 2 transactions already exist
        val rule = rule(oneTime = false, intervalN = 1, intervalType = IntervalType.MONTH)
        coEvery { transactionRepository.findAllByRecurringRuleId(rule.id.value) } returns
            listOf(TestData.expense(25.0, account), TestData.expense(25.0, account))

        // When
        generator.generate(rule)

        // Then: 36 monthly dates fit in the 3 years, the first 2 already exist.
        // Each date is counted from the start, so the 31st does not drift after a short month.
        saved shouldHaveSize 34
        saved.map { it.time }.take(3) shouldBe listOf(
            Instant.parse("2024-03-31T10:00:00Z"),
            Instant.parse("2024-04-30T10:00:00Z"),
            Instant.parse("2024-05-31T10:00:00Z"),
        )
        saved.last().time shouldBe Instant.parse("2026-12-31T10:00:00Z")
    }

    @Test
    fun `a daily rule stops at 72 generated payments`() = runTest {
        // Given
        val rule = rule(oneTime = false, intervalN = 1, intervalType = IntervalType.DAY)
        coEvery { transactionRepository.findAllByRecurringRuleId(rule.id.value) } returns emptyList()

        // When
        generator.generate(rule)

        // Then
        saved shouldHaveSize 72
        saved.last().time shouldBe start.plusSeconds(71L * 24 * 3600)
    }
}
