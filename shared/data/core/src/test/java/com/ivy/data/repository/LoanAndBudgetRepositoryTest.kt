package com.ivy.data.repository

import com.ivy.base.TestDispatchersProvider
import com.ivy.data.db.dao.read.BudgetDao
import com.ivy.data.db.dao.read.LoanDao
import com.ivy.data.db.dao.read.LoanRecordDao
import com.ivy.data.db.dao.write.WriteBudgetDao
import com.ivy.data.db.dao.write.WriteLoanDao
import com.ivy.data.db.dao.write.WriteLoanRecordDao
import com.ivy.data.db.entity.BudgetEntity
import com.ivy.data.db.entity.LoanEntity
import com.ivy.data.model.LoanType
import com.ivy.data.repository.mapper.BudgetMapper
import com.ivy.data.repository.mapper.LoanMapper
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerifyOrder
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.util.UUID

class LoanAndBudgetRepositoryTest {
    private val loanDao = mockk<LoanDao>()
    private val writeLoanDao = mockk<WriteLoanDao>()
    private val writeLoanRecordDao = mockk<WriteLoanRecordDao>()
    private val loanRepository = LoanRepository(
        mapper = LoanMapper(),
        loanDao = loanDao,
        writeLoanDao = writeLoanDao,
        loanRecordDao = mockk<LoanRecordDao>(),
        writeLoanRecordDao = writeLoanRecordDao,
        dispatchersProvider = TestDispatchersProvider,
    )
    private val budgetDao = mockk<BudgetDao>()
    private val budgetRepository = BudgetRepository(
        mapper = BudgetMapper(),
        budgetDao = budgetDao,
        writeBudgetDao = mockk<WriteBudgetDao>(),
        dispatchersProvider = TestDispatchersProvider,
    )

    private fun loan(name: String, amount: Double, orderNum: Double) = LoanEntity(
        name = name,
        amount = amount,
        type = LoanType.BORROW,
        color = 0,
        icon = null,
        orderNum = orderNum,
        accountId = null,
        note = null,
        dateTime = null,
        id = UUID.randomUUID(),
    )

    private fun budget(name: String, amount: Double, orderNum: Double) = BudgetEntity(
        name = name,
        amount = amount,
        categoryIdsSerialized = null,
        accountIdsSerialized = null,
        orderId = orderNum,
        id = UUID.randomUUID(),
    )

    @Test
    fun `loans are sorted by order and invalid rows are dropped`() = runTest {
        // Given
        coEvery { loanDao.findAll() } returns listOf(
            loan("Second", 10.0, orderNum = 2.0),
            loan(" ", 10.0, orderNum = 0.0),
            loan("Zero", 0.0, orderNum = 0.5),
            loan("First", 10.0, orderNum = 1.0),
        )

        // When
        val result = loanRepository.findAll()

        // Then
        result.map { it.name.value } shouldBe listOf("First", "Second")
    }

    @Test
    fun `the max order number is 0 when there are no rows`() = runTest {
        // Given
        coEvery { loanDao.findMaxOrderNum() } returns null
        coEvery { budgetDao.findMaxOrderNum() } returns null

        // When / Then
        loanRepository.findMaxOrderNum() shouldBe 0.0
        budgetRepository.findMaxOrderNum() shouldBe 0.0
    }

    @Test
    fun `deleting all loans deletes their records first`() = runTest {
        // Given
        coEvery { writeLoanRecordDao.deleteAll() } just runs
        coEvery { writeLoanDao.deleteAll() } just runs

        // When
        loanRepository.deleteAll()

        // Then
        coVerifyOrder {
            writeLoanRecordDao.deleteAll()
            writeLoanDao.deleteAll()
        }
    }

    @Test
    fun `budgets are sorted by order and invalid rows are dropped`() = runTest {
        // Given
        coEvery { budgetDao.findAll() } returns listOf(
            budget("Rent", 500.0, orderNum = 3.0),
            budget("Broken", -1.0, orderNum = 0.0),
            budget("Food", 200.0, orderNum = 1.0),
        )

        // When
        val result = budgetRepository.findAll()

        // Then
        result.map { it.name.value } shouldBe listOf("Food", "Rent")
    }
}
