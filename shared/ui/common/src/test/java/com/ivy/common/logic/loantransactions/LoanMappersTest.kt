package com.ivy.common.logic.loantransactions

import com.ivy.base.model.LoanRecordType
import com.ivy.data.model.Expense
import com.ivy.data.model.Income
import com.ivy.data.model.Loan
import com.ivy.data.model.LoanId
import com.ivy.data.model.LoanRecord
import com.ivy.data.model.LoanRecordId
import com.ivy.data.model.LoanType
import com.ivy.data.model.PositiveValue
import com.ivy.data.model.TransactionId
import com.ivy.data.model.TransactionMetadata
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import com.ivy.ui.previewAccount
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.slot
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.time.Instant
import java.util.UUID

class LoanMappersTest {
    private val account = previewAccount(name = "Cash", color = 0)
    private val loan = Loan(
        id = LoanId(UUID.randomUUID()),
        name = NotBlankTrimmedString.unsafe("Car"),
        amount = PositiveDouble.unsafe(1000.0),
        type = LoanType.LEND,
        color = ColorInt(0),
        icon = null,
        account = null,
        note = null,
        dateTime = null,
        orderNum = 0.0,
    )
    private val record = LoanRecord(
        id = LoanRecordId(UUID.randomUUID()),
        loanId = loan.id,
        amount = PositiveDouble.unsafe(100.0),
        note = null,
        dateTime = Instant.parse("2024-01-01T00:00:00Z"),
        interest = false,
        account = null,
        convertedAmount = null,
        type = LoanRecordType.DECREASE,
    )
    private val paidAt = Instant.parse("2024-06-15T12:00:00Z")

    private fun metadata(loanRecordId: UUID? = null) = TransactionMetadata(
        recurringRuleId = null,
        paidForDateTime = null,
        loanId = loan.id.value,
        loanRecordId = loanRecordId,
    )

    @Test
    fun `editing a loan's income transaction makes it a borrowed loan with that amount and title`() = runTest {
        // Given
        val core = mockk<LoanTransactionsCore> {
            coEvery { fetchLoan(loan.id.value) } returns loan
            coEvery { saveLoan(any()) } just runs
        }
        val transaction = Income(
            id = TransactionId(UUID.randomUUID()),
            title = NotBlankTrimmedString.unsafe("Car loan"),
            description = null,
            category = null,
            time = paidAt,
            settled = true,
            metadata = metadata(),
            tags = emptyList(),
            value = PositiveValue(PositiveDouble.unsafe(1500.0), AssetCode.unsafe("USD")),
            account = account.id,
        )
        val saved = slot<Loan>()
        coEvery { core.saveLoan(capture(saved)) } just runs

        // When
        LTLoanMapper(core).updateAssociatedLoan(transaction, accountsChanged = false)

        // Then
        saved.captured.type shouldBe LoanType.BORROW
        saved.captured.amount.value shouldBe 1500.0
        saved.captured.name.value shouldBe "Car loan"
        saved.captured.account shouldBe account.id
    }

    @Test
    fun `editing a record's transaction updates the record's amount, note, date and account`() = runTest {
        // Given
        val saved = slot<LoanRecord>()
        val core = mockk<LoanTransactionsCore> {
            coEvery { fetchLoanRecord(record.id.value) } returns record
            coEvery { fetchLoan(loan.id.value) } returns loan
            coEvery { fetchAccounts() } returns listOf(account)
            coEvery {
                computeConvertedAmount(any(), any(), any(), any(), any(), any(), any(), any())
            } returns null
            coEvery { saveLoanRecords(capture(saved)) } just runs
        }
        val transaction = Expense(
            id = TransactionId(UUID.randomUUID()),
            title = NotBlankTrimmedString.unsafe("Second payment"),
            description = null,
            category = null,
            time = paidAt,
            settled = true,
            metadata = metadata(loanRecordId = record.id.value),
            tags = emptyList(),
            value = PositiveValue(PositiveDouble.unsafe(120.0), AssetCode.unsafe("USD")),
            account = account.id,
        )

        // When
        LTLoanRecordMapper(core).updateAssociatedLoanRecord(transaction)

        // Then
        saved.captured.amount.value shouldBe 120.0
        saved.captured.note?.value shouldBe "Second payment"
        saved.captured.dateTime shouldBe paidAt
        saved.captured.account shouldBe account.id
        coVerify { core.saveLoanRecords(any<LoanRecord>()) }
    }

    @Test
    fun `transactions without a loan are ignored`() = runTest {
        // Given
        val core = mockk<LoanTransactionsCore>()

        // When
        LTLoanMapper(core).updateAssociatedLoan(null)
        LTLoanRecordMapper(core).updateAssociatedLoanRecord(null)

        // Then
        coVerify(exactly = 0) { core.fetchLoan(any()) }
    }
}
