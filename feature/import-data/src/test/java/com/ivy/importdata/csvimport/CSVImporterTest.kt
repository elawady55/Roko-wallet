package com.ivy.importdata.csvimport

import com.ivy.base.time.TimeProvider
import com.ivy.base.time.impl.StandardTimeConverter
import com.ivy.data.model.Account
import com.ivy.data.model.AccountId
import com.ivy.data.model.Category
import com.ivy.data.model.Expense
import com.ivy.data.model.Income
import com.ivy.data.model.Transaction
import com.ivy.data.model.Transfer
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.CategoryRepository
import com.ivy.data.repository.CurrencyRepository
import com.ivy.data.repository.TransactionRepository
import com.ivy.data.repository.mapper.TransactionMapper
import com.ivy.importdata.csvimport.model.RowMapping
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

class CSVImporterTest {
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
            val id = args[0].let { it as? java.util.UUID ?: (it as AccountId).value }
            accounts.find { it.id.value == id }
        }
    }
    private val categoryRepository = mockk<CategoryRepository> {
        coEvery { findAll() } answers { categories.toList() }
        coEvery { findMaxOrderNum() } answers { categories.maxOfOrNull { it.orderNum } ?: 0.0 }
        coEvery { save(any()) } answers { categories.add(firstArg()) }
    }
    private val transactionRepository = mockk<TransactionRepository> {
        coEvery { save(capture(saved)) } just runs
    }

    private val importer = CSVImporter(
        categoryRepository = categoryRepository,
        transactionRepository = transactionRepository,
        transactionMapper = TransactionMapper(accountRepository),
        accountRepository = accountRepository,
        currencyRepository = mockk<CurrencyRepository> {
            coEvery { getBaseCurrency() } returns AssetCode.unsafe("USD")
        },
        timeConverter = StandardTimeConverter(timeProvider),
        timeProvider = timeProvider,
    )

    private val mapping = RowMapping(
        date = 0,
        dateOnlyFormat = "yyyy-MM-dd",
        account = 1,
        type = 2,
        amount = 3,
        transferAmount = 3,
        category = 4,
        title = 5,
        toAccount = 6,
        toAmount = 7,
    )

    @Test
    fun `rows become transactions and missing accounts and categories are created`() = runTest {
        // Given
        val csv = """
            Date,Account,Type,Amount,Category,Title,To,ToAmount
            2024-01-10,Cash,Expense,"1,250.50",Food,Groceries,,
            2024-01-11,Bank,Income,3000,Salary,Pay,,
            2024-01-12,Bank,Transfer,100,,,Cash,100
            not-a-row,Cash,Unknown,5,,,,
        """.trimIndent()

        // When
        val result = importer.import(csv = csv, rowMapping = mapping, onProgress = {})

        // Then
        result.rowsFound shouldBe 4
        result.transactionsImported shouldBe 3
        result.accountsImported shouldBe 2
        result.categoriesImported shouldBe 2
        result.failedRows shouldHaveSize 1
        accounts.map { it.name.value } shouldBe listOf("Cash", "Bank")
        accounts.map { it.asset.code } shouldBe listOf("USD", "USD")

        saved shouldHaveSize 3
        val expense = saved[0].shouldBeInstanceOf<Expense>()
        expense.value.amount.value shouldBe 1250.5
        expense.title?.value shouldBe "Groceries"
        expense.time shouldBe Instant.parse("2024-01-10T12:00:00Z")
        saved[1].shouldBeInstanceOf<Income>().value.amount.value shouldBe 3000.0
        val transfer = saved[2].shouldBeInstanceOf<Transfer>()
        transfer.toAccount shouldBe accounts.first { it.name.value == "Cash" }.id
    }
}
