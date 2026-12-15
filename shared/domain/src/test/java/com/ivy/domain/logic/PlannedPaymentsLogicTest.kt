package com.ivy.domain.logic

import com.ivy.base.model.TransactionType
import com.ivy.data.model.IntervalType
import com.ivy.data.model.PlannedPaymentRule
import com.ivy.data.model.PlannedPaymentRuleId
import com.ivy.data.model.Transaction
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.NonNegativeDouble
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.CurrencyRepository
import com.ivy.data.repository.ExchangeRatesRepository
import com.ivy.data.repository.PlannedPaymentRuleRepository
import com.ivy.data.repository.TransactionRepository
import com.ivy.domain.TestData
import com.ivy.domain.logic.currency.ExchangeRatesLogic
import com.ivy.domain.model.FromToTimeRange
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.doubles.plusOrMinus
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import java.util.UUID

class PlannedPaymentsLogicTest {
    private val account = TestData.account(currency = "USD")
    private val ruleRepository = mockk<PlannedPaymentRuleRepository>()
    private val currencyRepository = mockk<CurrencyRepository>()
    private val accountRepository = mockk<AccountRepository>()
    private val transactionRepository = mockk<TransactionRepository>()
    private val ratesRepository = mockk<ExchangeRatesRepository>()
    private val logic = PlannedPaymentsLogic(
        plannedPaymentRuleRepository = ruleRepository,
        currencyRepository = currencyRepository,
        exchangeRatesLogic = ExchangeRatesLogic(ratesRepository, accountRepository, currencyRepository),
        accountRepository = accountRepository,
        transactionRepository = transactionRepository,
    )
    private val saved = mutableListOf<Transaction>()

    private fun rule(
        type: TransactionType,
        amount: Double,
        oneTime: Boolean = false,
        intervalN: Int? = 1,
        intervalType: IntervalType? = IntervalType.MONTH,
    ) = PlannedPaymentRule(
        id = PlannedPaymentRuleId(UUID.randomUUID()),
        startDate = TestData.Now,
        intervalN = intervalN,
        intervalType = intervalType,
        oneTime = oneTime,
        type = type,
        account = account.id,
        amount = NonNegativeDouble.unsafe(amount),
        category = null,
        title = null,
        description = null,
    )

    @Before
    fun setUp() {
        coEvery { currencyRepository.getBaseCurrency() } returns AssetCode.unsafe("USD")
        coEvery { accountRepository.findAll() } returns listOf(account)
        coEvery { ratesRepository.findRate(any(), any()) } returns null
        coEvery { transactionRepository.save(capture(saved)) } just runs
        coEvery { transactionRepository.deleteById(any()) } just runs
        coEvery { ruleRepository.deleteById(any()) } just runs
    }

    @Test
    fun `recurring amounts are converted to a monthly amount`() = runTest {
        // Given
        coEvery { ruleRepository.findAllByOneTime(false) } returns listOf(
            rule(TransactionType.EXPENSE, 120.0, intervalN = 1, intervalType = IntervalType.YEAR),
            rule(TransactionType.EXPENSE, 50.0, intervalN = 2, intervalType = IntervalType.MONTH),
            rule(TransactionType.EXPENSE, 10.0, intervalN = 1, intervalType = IntervalType.WEEK),
            rule(TransactionType.INCOME, 1.0, intervalN = 1, intervalType = IntervalType.DAY),
        )

        // When
        val expenses = logic.recurringExpenses()
        val income = logic.recurringIncome()

        // Then: 10 + 25 + 10 * 30.436875 / 7
        expenses shouldBe (10.0 + 25.0 + 10.0 * 30.436875 / 7 plusOrMinus 1e-9)
        income shouldBe (30.436875 plusOrMinus 1e-9)
    }

    @Test
    fun `one-time totals sum the matching rules`() = runTest {
        // Given
        coEvery { ruleRepository.findAllByOneTime(true) } returns listOf(
            rule(TransactionType.EXPENSE, 40.0, oneTime = true),
            rule(TransactionType.EXPENSE, 2.5, oneTime = true),
            rule(TransactionType.INCOME, 7.0, oneTime = true),
        )

        // When / Then
        logic.oneTimeExpenses() shouldBe 42.5
        logic.oneTimeIncome() shouldBe 7.0
    }

    @Test
    fun `planned amount for a range adds incomes and subtracts expenses`() = runTest {
        // Given
        val range = FromToTimeRange(from = null, to = null)
        coEvery { transactionRepository.findAllDueToBetween(any(), any()) } returns listOf(
            TestData.income(100.0, account, settled = false),
            TestData.expense(30.0, account, settled = false),
            TestData.transfer(5.0, account, account, settled = false),
        )

        // When / Then
        logic.plannedPaymentsAmountFor(range) shouldBe 70.0
    }

    @Test
    fun `paying settles the transaction and deletes a one-time rule`() = runTest {
        // Given
        val oneTimeRule = rule(TransactionType.EXPENSE, 10.0, oneTime = true)
        val planned = TestData.expense(10.0, account, settled = false).let {
            it.copy(metadata = it.metadata.copy(recurringRuleId = oneTimeRule.id.value))
        }
        coEvery { ruleRepository.findById(oneTimeRule.id) } returns oneTimeRule
        var updated: Transaction? = null

        // When
        logic.payOrGet(transaction = planned, onUpdateUI = { updated = it })

        // Then
        saved shouldHaveSize 1
        saved.single().settled shouldBe true
        saved.single().metadata.paidForDateTime shouldBe planned.time
        updated shouldBe saved.single()
        coVerify { ruleRepository.deleteById(oneTimeRule.id) }
    }

    @Test
    fun `skipping deletes the transaction instead of saving it`() = runTest {
        // Given
        val planned = TestData.expense(10.0, account, settled = false)

        // When
        logic.payOrGet(transaction = planned, skipTransaction = true, onUpdateUI = {})

        // Then
        saved shouldHaveSize 0
        coVerify { transactionRepository.deleteById(planned.id) }
    }

    @Test
    fun `paying a list settles only the unsettled transactions`() = runTest {
        // Given
        val unsettled = TestData.expense(10.0, account, settled = false)
        val settled = TestData.expense(5.0, account, settled = true)
        var updated: List<Transaction> = emptyList()

        // When
        logic.payOrGet(transactions = listOf(unsettled, settled), onUpdateUI = { updated = it })

        // Then
        saved shouldHaveSize 1
        saved.single().id shouldBe unsettled.id
        saved.single().settled shouldBe true
        updated shouldHaveSize 1
    }
}
