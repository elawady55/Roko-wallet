package com.ivy.importdata.csv.domain

import com.ivy.base.time.TimeProvider
import com.ivy.base.time.impl.StandardTimeConverter
import com.ivy.data.model.Account
import com.ivy.data.model.AccountId
import com.ivy.data.model.Category
import com.ivy.data.model.Expense
import com.ivy.data.model.Income
import com.ivy.data.model.Transaction
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.CategoryRepository
import com.ivy.data.repository.CurrencyRepository
import com.ivy.data.repository.TransactionRepository
import com.ivy.data.repository.mapper.TransactionMapper
import com.ivy.importdata.csv.CSVRow
import com.ivy.importdata.csv.ColumnMapping
import com.ivy.importdata.csv.DateMetadata
import com.ivy.importdata.csv.ImportantFields
import com.ivy.importdata.csv.MappingStatus
import com.ivy.importdata.csv.OptionalFields
import com.ivy.importdata.csv.TransferFields
import com.ivy.importdata.csv.TrnTypeMetadata
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import io.mockk.coEvery
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.util.UUID

class CSVImporterV2Test {
    private val now = Instant.parse("2024-06-15T12:00:00Z")
    private val timeProvider = object : TimeProvider {
        override fun getZoneId(): ZoneId = ZoneOffset.UTC
        override fun utcNow(): Instant = now
        override fun localNow(): LocalDateTime = LocalDateTime.ofInstant(now, ZoneOffset.UTC)
        override fun localDateNow(): LocalDate = localNow().toLocalDate()
        override fun localTimeNow(): LocalTime = localNow().toLocalTime()
    }

    private val accounts = mutableListOf<Account>()
    private val categories = mutableListOf<Category>()
    private val saved = mutableListOf<Transaction>()

    private val accountRepository = mockk<AccountRepository> {
        coEvery { findAll() } answers { accounts.toList() }
        coEvery { findMaxOrderNum() } answers { accounts.maxOfOrNull { it.orderNum } ?: 0.0 }
        coEvery { save(any()) } answers { accounts.add(firstArg()) }
        coEvery { findById(any()) } answers {
            val id = args[0].let { it as? UUID ?: (it as AccountId).value }
            accounts.find { it.id.value == id }
        }
    }

    private val importer = CSVImporterV2(
        transactionRepository = mockk<TransactionRepository> { coEvery { save(capture(saved)) } just runs },
        transactionMapper = TransactionMapper(accountRepository),
        categoryRepository = mockk<CategoryRepository> {
            coEvery { findAll() } answers { categories.toList() }
            coEvery { findMaxOrderNum() } answers { categories.maxOfOrNull { it.orderNum } ?: 0.0 }
            coEvery { save(any()) } answers { categories.add(firstArg()) }
        },
        currencyRepository = mockk<CurrencyRepository> {
            coEvery { getBaseCurrency() } returns AssetCode.unsafe("USD")
        },
        accountRepository = accountRepository,
        timeConverter = StandardTimeConverter(timeProvider),
    )

    private val ok = MappingStatus(sampleValues = emptyList(), success = true)
    private fun <M> column(index: Int, metadata: M) = ColumnMapping(
        ivyColumn = "",
        helpInfo = "",
        name = "",
        index = index,
        metadata = metadata,
        required = false,
    )

    @Test
    fun `rows are imported, new accounts and categories created, bad rows reported`() = runTest {
        // Given: Date, Type, Amount, Account, Currency, Category, Title
        val rows = listOf(
            CSVRow(listOf("Date", "Type", "Amount", "Account", "Currency", "Category", "Title")),
            CSVRow(listOf("10/01/2024", "Expense", "12.50", "Cash", "USD", "Food", "Lunch")),
            CSVRow(listOf("11/01/2024", "Income", "1,000", "Bank", "EUR", "Salary", "Pay")),
            CSVRow(listOf("12/01/2024", "???", "5", "Cash", "USD", "", "")),
        )
        val important = ImportantFields(
            amount = column(2, 1), amountStatus = ok,
            type = column(1, TrnTypeMetadata(income = "Income", expense = "Expense", transfer = null)),
            typeStatus = ok,
            date = column(0, DateMetadata.DateFirst), dateStatus = ok,
            account = column(3, Unit), accountStatus = ok,
            accountCurrency = column(4, Unit), accountCurrencyStatus = ok,
        )
        val transfer = TransferFields(
            toAccount = column(-1, Unit),
            toAccountStatus = ok,
            toAccountCurrency = column(-1, Unit),
            toAccountCurrencyStatus = ok,
            toAmount = column(-1, 1),
            toAmountStatus = ok,
        )
        val optional = OptionalFields(
            category = column(5, Unit),
            categoryStatus = ok,
            title = column(6, Unit),
            titleStatus = ok,
            description = column(-1, Unit),
            descriptionStatus = ok,
        )

        // When
        val result = importer.import(rows, important, transfer, optional, onProgress = {})

        // Then
        result.rowsFound shouldBe 3
        result.transactionsImported shouldBe 2
        result.accountsImported shouldBe 2
        result.categoriesImported shouldBe 2
        result.failedRows shouldHaveSize 1
        accounts.map { it.name.value to it.asset.code } shouldBe listOf("Cash" to "USD", "Bank" to "EUR")
        val expense = saved[0].shouldBeInstanceOf<Expense>()
        expense.value.amount.value shouldBe 12.5
        expense.title?.value shouldBe "Lunch"
        saved[1].shouldBeInstanceOf<Income>().value.amount.value shouldBe 1000.0
    }
}
