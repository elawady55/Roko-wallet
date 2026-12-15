package com.ivy.common.logic

import androidx.compose.ui.graphics.Color
import com.ivy.base.model.LoanRecordType
import com.ivy.common.logic.model.CreateBudgetData
import com.ivy.common.logic.model.CreateLoanData
import com.ivy.common.logic.model.CreateLoanRecordData
import com.ivy.data.model.Account
import com.ivy.data.model.Budget
import com.ivy.data.model.Category
import com.ivy.data.model.Loan
import com.ivy.data.model.LoanRecord
import com.ivy.data.model.LoanType
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.BudgetRepository
import com.ivy.data.repository.CategoryRepository
import com.ivy.data.repository.LoanRepository
import com.ivy.domain.logic.WalletAccountLogic
import com.ivy.ui.model.CreateAccountData
import com.ivy.ui.model.CreateCategoryData
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.time.Instant
import java.time.LocalDateTime
import java.util.UUID

class CreatorsTest {
    @Test
    fun `creating an account saves it after the last one and sets its starting balance`() = runTest {
        // Given
        val saved = mutableListOf<Account>()
        val repository = mockk<AccountRepository> {
            coEvery { findMaxOrderNum() } returns 4.0
            coEvery { save(capture(saved)) } just runs
        }
        val accountLogic = mockk<WalletAccountLogic> {
            coEvery { adjustBalance(any(), any(), any(), any(), any()) } just runs
        }
        var refreshed = false

        // When
        AccountCreator(accountLogic, repository).createAccount(
            data = CreateAccountData(
                name = "Wallet",
                currency = "EUR",
                color = Color.Red,
                icon = null,
                balance = 250.0,
            ),
            onRefreshUI = { refreshed = true },
        )

        // Then
        val account = saved.single()
        account.name.value shouldBe "Wallet"
        account.asset.code shouldBe "EUR"
        account.orderNum shouldBe 5.0
        coVerify { accountLogic.adjustBalance(account = account, actualBalance = 0.0, newBalance = 250.0) }
        refreshed shouldBe true
    }

    @Test
    fun `an account with a blank name is not created`() = runTest {
        // Given
        val repository = mockk<AccountRepository> { coEvery { findMaxOrderNum() } returns 0.0 }

        // When
        AccountCreator(mockk(), repository).createAccount(
            data = CreateAccountData(name = " ", currency = "EUR", color = Color.Red, icon = null, balance = 0.0),
            onRefreshUI = {},
        )

        // Then
        coVerify(exactly = 0) { repository.save(any()) }
    }

    @Test
    fun `categories are trimmed, ordered last, and blank names are ignored`() = runTest {
        // Given
        val saved = mutableListOf<Category>()
        val repository = mockk<CategoryRepository> {
            coEvery { findMaxOrderNum() } returns 1.0
            coEvery { save(capture(saved)) } just runs
        }
        val creator = CategoryCreator(repository)

        // When
        creator.createCategory(CreateCategoryData(name = "  Food ", color = Color.Red, icon = null), onRefreshUI = {})
        creator.createCategory(CreateCategoryData(name = " ", color = Color.Red, icon = null), onRefreshUI = {})

        // Then
        saved.single().name.value shouldBe "Food"
        saved.single().orderNum shouldBe 2.0
    }

    @Test
    fun `loans need a name and a positive amount`() = runTest {
        // Given
        val saved = mutableListOf<Loan>()
        val repository = mockk<LoanRepository> {
            coEvery { findMaxOrderNum() } returns 0.0
            coEvery { save(capture(saved)) } just runs
        }
        val creator = LoanCreator(repository)
        fun data(name: String, amount: Double) = CreateLoanData(
            name = name,
            amount = amount,
            type = LoanType.BORROW,
            color = Color.Red,
            icon = null,
            note = " ",
            dateTime = LocalDateTime.of(2024, 1, 1, 10, 0),
        )

        // When
        val blank = creator.create(data(" ", 10.0), onRefreshUI = {})
        val zero = creator.create(data("Car", 0.0), onRefreshUI = {})
        val id = creator.create(data(" Car ", 10.0), onRefreshUI = {})

        // Then
        blank shouldBe null
        zero shouldBe null
        val loan = saved.single()
        id shouldBe loan.id.value
        loan.name.value shouldBe "Car"
        loan.note shouldBe null
        loan.orderNum shouldBe 1.0
    }

    @Test
    fun `loan records need a positive amount`() = runTest {
        // Given
        val saved = mutableListOf<LoanRecord>()
        val repository = mockk<LoanRepository> { coEvery { saveRecord(capture(saved)) } just runs }
        val creator = LoanRecordCreator(repository)
        val loanId = UUID.randomUUID()
        fun data(amount: Double) = CreateLoanRecordData(
            note = "Paid back",
            amount = amount,
            dateTime = Instant.parse("2024-01-01T10:00:00Z"),
            loanRecordType = LoanRecordType.DECREASE,
        )

        // When
        val invalid = creator.create(loanId, data(0.0), onRefreshUI = {})
        val id = creator.create(loanId, data(25.0), onRefreshUI = {})

        // Then
        invalid shouldBe null
        val record = saved.single()
        id shouldBe record.id.value
        record.loanId.value shouldBe loanId
        record.type shouldBe LoanRecordType.DECREASE
        record.note?.value shouldBe "Paid back"
    }

    @Test
    fun `budgets are saved after the last one`() = runTest {
        // Given
        val saved = mutableListOf<Budget>()
        val repository = mockk<BudgetRepository> {
            coEvery { findMaxOrderNum() } returns 2.0
            coEvery { save(capture(saved)) } just runs
        }

        // When
        BudgetCreator(repository).createBudget(
            CreateBudgetData(
                name = NotBlankTrimmedString.unsafe("Groceries"),
                amount = PositiveDouble.unsafe(300.0),
                categoryIds = emptyList(),
                accountIds = emptyList(),
            ),
            onRefreshUI = {},
        )

        // Then
        saved.single().orderNum shouldBe 3.0
        saved.single().amount.value shouldBe 300.0
    }
}
