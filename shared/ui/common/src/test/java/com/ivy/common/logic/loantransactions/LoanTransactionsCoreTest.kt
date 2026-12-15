package com.ivy.common.logic.loantransactions

import com.ivy.base.model.LoanRecordType
import com.ivy.base.time.TimeProvider
import com.ivy.data.model.Category
import com.ivy.data.model.CategoryId
import com.ivy.data.model.Expense
import com.ivy.data.model.Income
import com.ivy.data.model.LoanType
import com.ivy.data.model.Transaction
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.CategoryRepository
import com.ivy.data.repository.CurrencyRepository
import com.ivy.data.repository.TransactionRepository
import com.ivy.data.repository.mapper.TransactionMapper
import com.ivy.domain.logic.currency.ExchangeRatesLogic
import com.ivy.ui.previewAccount
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.time.Instant
import java.util.UUID

class LoanTransactionsCoreTest {
    private val now = Instant.parse("2024-06-15T12:00:00Z")
    private val usd = previewAccount(name = "Cash", color = 0, currency = "USD")
    private val eur = previewAccount(name = "Euro", color = 0, currency = "EUR")
    private val loanCategory = Category(
        id = CategoryId(UUID.randomUUID()),
        name = NotBlankTrimmedString.unsafe("My loans"),
        color = ColorInt(0),
        icon = null,
        orderNum = 0.0,
    )

    private val categoryRepository = mockk<CategoryRepository>()
    private val accountRepository = mockk<AccountRepository> {
        coEvery { findById(usd.id) } returns usd
        coEvery { findById(eur.id) } returns eur
    }
    private val currencyRepository = mockk<CurrencyRepository> {
        coEvery { getBaseCurrency() } returns AssetCode.unsafe("USD")
    }
    private val exchangeRatesLogic = mockk<ExchangeRatesLogic>()
    private val transactionRepository = mockk<TransactionRepository>()
    private val saved = mutableListOf<Transaction>()

    private val core = LoanTransactionsCore(
        categoryRepository = categoryRepository,
        loanRepository = mockk(),
        currencyRepository = currencyRepository,
        accountRepository = accountRepository,
        exchangeRatesLogic = exchangeRatesLogic,
        transactionRepo = transactionRepository,
        transactionMapper = TransactionMapper(accountRepository),
        timeProvider = mockk<TimeProvider> { every { utcNow() } returns now },
    )

    init {
        coEvery { transactionRepository.save(capture(saved)) } just runs
        coEvery { transactionRepository.deleteById(any()) } just runs
    }

    @Test
    fun `borrowing creates an income in the existing loan category`() = runTest {
        // Given
        coEvery { categoryRepository.findAll() } returns listOf(loanCategory)
        val loanId = UUID.randomUUID()

        // When
        core.updateAssociatedTransaction(
            createTransaction = true,
            loanId = loanId,
            amount = 100.0,
            loanType = LoanType.BORROW,
            selectedAccountId = usd.id.value,
            title = "Loan from Bob",
            loanRecordType = LoanRecordType.INCREASE,
        )

        // Then
        val income = saved.single().shouldBeInstanceOf<Income>()
        income.value.amount.value shouldBe 100.0
        income.category shouldBe loanCategory.id
        income.metadata.loanId shouldBe loanId
        income.metadata.loanRecordId shouldBe null
        income.time shouldBe now
    }

    @Test
    fun `paying back a borrowed loan is an expense and creates the Loans category when missing`() = runTest {
        // Given
        coEvery { categoryRepository.findAll() } returns emptyList()
        val created = mutableListOf<Category>()
        coEvery { categoryRepository.save(capture(created)) } just runs
        val recordId = UUID.randomUUID()

        // When
        core.updateAssociatedTransaction(
            createTransaction = true,
            loanRecordId = recordId,
            loanId = UUID.randomUUID(),
            amount = 20.0,
            loanType = LoanType.BORROW,
            selectedAccountId = usd.id.value,
            isLoanRecord = true,
            loanRecordType = LoanRecordType.DECREASE,
        )

        // Then
        created.single().name.value shouldBe "Loans"
        val expense = saved.single().shouldBeInstanceOf<Expense>()
        expense.category shouldBe created.single().id
        expense.metadata.loanRecordId shouldBe recordId
    }

    @Test
    fun `lending is an expense and no account means no transaction`() = runTest {
        // Given
        coEvery { categoryRepository.findAll() } returns listOf(loanCategory)

        // When
        core.updateAssociatedTransaction(
            createTransaction = true,
            loanId = UUID.randomUUID(),
            amount = 5.0,
            loanType = LoanType.LEND,
            selectedAccountId = usd.id.value,
            loanRecordType = LoanRecordType.INCREASE,
        )
        core.updateAssociatedTransaction(
            createTransaction = true,
            loanId = UUID.randomUUID(),
            amount = 5.0,
            loanType = LoanType.LEND,
            selectedAccountId = null,
            loanRecordType = LoanRecordType.INCREASE,
        )

        // Then
        saved.single().shouldBeInstanceOf<Expense>()
    }

    @Test
    fun `turning the transaction off deletes it`() = runTest {
        // Given
        coEvery { categoryRepository.findAll() } returns listOf(loanCategory)
        core.updateAssociatedTransaction(
            createTransaction = true,
            loanId = UUID.randomUUID(),
            amount = 5.0,
            loanType = LoanType.LEND,
            selectedAccountId = usd.id.value,
            loanRecordType = LoanRecordType.INCREASE,
        )
        val existing = saved.single()

        // When
        core.updateAssociatedTransaction(
            createTransaction = false,
            loanId = UUID.randomUUID(),
            amount = 5.0,
            loanType = LoanType.LEND,
            selectedAccountId = usd.id.value,
            transaction = existing,
            loanRecordType = LoanRecordType.INCREASE,
        )

        // Then
        coVerify { transactionRepository.deleteById(existing.id) }
    }

    @Test
    fun `converted amount follows the record's currency and amount`() = runTest {
        // Given
        val accounts = listOf(usd, eur)
        coEvery { exchangeRatesLogic.convertAmount("USD", 10.0, "EUR", "USD") } returns 20.0

        // When
        val sameCurrency = core.computeConvertedAmount(
            oldLoanRecordAccountId = usd.id.value,
            oldLonRecordConvertedAmount = null,
            oldLoanRecordAmount = 10.0,
            newLoanRecordAccountID = usd.id.value,
            newLoanRecordAmount = 10.0,
            loanAccountId = usd.id.value,
            accounts = accounts,
        )
        val converted = core.computeConvertedAmount(
            oldLoanRecordAccountId = usd.id.value,
            oldLonRecordConvertedAmount = null,
            oldLoanRecordAmount = 10.0,
            newLoanRecordAccountID = eur.id.value,
            newLoanRecordAmount = 10.0,
            loanAccountId = usd.id.value,
            accounts = accounts,
        )
        val scaled = core.computeConvertedAmount(
            oldLoanRecordAccountId = eur.id.value,
            oldLonRecordConvertedAmount = 20.0,
            oldLoanRecordAmount = 10.0,
            newLoanRecordAccountID = eur.id.value,
            newLoanRecordAmount = 15.0,
            loanAccountId = usd.id.value,
            accounts = accounts,
        )

        // Then
        sameCurrency shouldBe null
        converted shouldBe 20.0
        scaled shouldBe 30.0
    }
}
