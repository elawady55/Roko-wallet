package com.ivy.domain.logic

import com.ivy.base.time.TimeProvider
import com.ivy.data.model.Expense
import com.ivy.data.model.Income
import com.ivy.data.model.Transaction
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.TransactionRepository
import com.ivy.data.repository.mapper.TransactionMapper
import com.ivy.domain.TestData
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import io.mockk.coEvery
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class WalletAccountLogicTest {
    private val account = TestData.account()
    private val accountRepository = mockk<AccountRepository>()
    private val transactionRepository = mockk<TransactionRepository>()
    private val timeProvider = mockk<TimeProvider> { every { utcNow() } returns TestData.Now }
    private val saved = mutableListOf<Transaction>()
    private val logic = WalletAccountLogic(
        transactionRepository = transactionRepository,
        transactionMapper = TransactionMapper(accountRepository),
        accountDataAct = mockk(),
        appPreferences = mockk(),
        currencyRepository = mockk(),
        timeProvider = timeProvider,
    )

    @Before
    fun setUp() {
        coEvery { accountRepository.findById(account.id) } returns account
        coEvery { transactionRepository.save(capture(saved)) } just runs
    }

    @Test
    fun `raising the balance adds an income for the difference`() = runTest {
        // Given / When
        logic.adjustBalance(account = account, actualBalance = 100.0, newBalance = 150.0)

        // Then
        val income = saved.single().shouldBeInstanceOf<Income>()
        income.value.amount.value shouldBe 50.0
        income.time shouldBe TestData.Now
        income.settled shouldBe true
        income.title?.value shouldBe "Adjust balance"
    }

    @Test
    fun `lowering the balance adds an expense for the difference`() = runTest {
        // Given / When
        logic.adjustBalance(account = account, actualBalance = 100.0, newBalance = 60.0)

        // Then
        saved.single().shouldBeInstanceOf<Expense>().value.amount.value shouldBe 40.0
    }

    @Test
    fun `fiat differences under a cent are ignored`() = runTest {
        // Given / When
        logic.adjustBalance(account = account, actualBalance = 100.0, newBalance = 100.005, isFiat = true)
        logic.adjustBalance(account = account, actualBalance = 100.0, newBalance = 100.0)

        // Then
        saved shouldHaveSize 0
    }
}
