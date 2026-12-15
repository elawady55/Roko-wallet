package com.ivy.piechart.action

import com.ivy.base.model.TransactionType
import com.ivy.base.resource.ResourceProvider
import com.ivy.data.model.Category
import com.ivy.data.model.CategoryId
import com.ivy.data.model.ExchangeRate
import com.ivy.data.model.Expense
import com.ivy.data.model.PositiveValue
import com.ivy.data.model.Transaction
import com.ivy.data.model.TransactionId
import com.ivy.data.model.TransactionMetadata
import com.ivy.data.model.Transfer
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.CategoryRepository
import com.ivy.data.repository.ExchangeRatesRepository
import com.ivy.domain.action.category.CategoryIncomeWithAccountFiltersAct
import com.ivy.domain.action.exchange.ExchangeAct
import com.ivy.domain.action.transaction.CalcTrnsIncomeExpenseAct
import com.ivy.domain.action.transaction.TrnsWithRangeAndAccFiltersAct
import com.ivy.domain.model.FromToTimeRange
import com.ivy.ui.previewAccount
import io.kotest.matchers.doubles.plusOrMinus
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.time.Instant
import java.util.UUID

class PieChartActTest {
    private val usd = previewAccount(name = "Cash", color = 0, currency = "USD")
    private val eur = previewAccount(name = "Euro", color = 0, currency = "EUR")
    private val food = category("Food")
    private val rent = category("Rent")
    private val now = Instant.parse("2024-06-15T12:00:00Z")
    private val metadata = TransactionMetadata(recurringRuleId = null, paidForDateTime = null, loanRecordId = null)

    private fun category(name: String) = Category(
        id = CategoryId(UUID.randomUUID()),
        name = NotBlankTrimmedString.unsafe(name),
        color = ColorInt(0),
        icon = null,
        orderNum = 0.0,
    )

    private fun value(amount: Double, currency: String) =
        PositiveValue(PositiveDouble.unsafe(amount), AssetCode.unsafe(currency))

    private fun expense(amount: Double, account: com.ivy.data.model.Account, category: Category?) = Expense(
        id = TransactionId(UUID.randomUUID()), title = null, description = null, category = category?.id,
        time = now, settled = true, metadata = metadata, tags = emptyList(),
        value = value(amount, account.asset.code), account = account.id,
    )

    private fun act(transactions: List<Transaction>): PieChartAct {
        val ratesRepository = mockk<ExchangeRatesRepository> {
            // 1 USD = 0.5 EUR
            coEvery { findRate(any(), any()) } returns null
            coEvery { findRate("USD", "EUR") } returns ExchangeRate(
                baseCurrency = AssetCode.unsafe("USD"),
                currency = AssetCode.unsafe("EUR"),
                rate = PositiveDouble.unsafe(0.5),
                manualOverride = false,
            )
        }
        val calcTrnsIncomeExpenseAct = CalcTrnsIncomeExpenseAct(ExchangeAct(ratesRepository))
        return PieChartAct(
            resourceProvider = mockk<ResourceProvider> { every { getString(any()) } returns "Account transfers" },
            accountRepository = mockk<AccountRepository> { coEvery { findAll() } returns listOf(usd, eur) },
            trnsWithRangeAndAccFiltersAct = mockk<TrnsWithRangeAndAccFiltersAct> {
                coEvery { this@mockk.invoke(any()) } returns transactions
            },
            calcTrnsIncomeExpenseAct = calcTrnsIncomeExpenseAct,
            categoryRepository = mockk<CategoryRepository> { coEvery { findAll() } returns listOf(food, rent) },
            categoryIncomeWithAccountFiltersAct = CategoryIncomeWithAccountFiltersAct(calcTrnsIncomeExpenseAct),
        )
    }

    private fun input(treatTransfers: Boolean = false) = PieChartAct.Input(
        baseCurrency = "USD",
        range = FromToTimeRange(from = null, to = null),
        type = TransactionType.EXPENSE,
        accountIdFilterList = emptyList(),
        treatTransferAsIncExp = treatTransfers,
    )

    @Test
    fun `expenses are grouped by category in the base currency, largest first`() = runTest {
        // Given
        val trns = listOf(
            expense(10.0, usd, food),
            expense(20.0, eur, food), // = 40 USD
            expense(30.0, usd, rent),
            expense(5.0, usd, null),
        )

        // When
        val result = act(trns)(input())

        // Then
        result.totalAmount shouldBe (85.0 plusOrMinus 1e-9)
        result.categoryAmounts.map { it.category?.name?.value to it.amount } shouldBe listOf(
            "Food" to 50.0,
            "Rent" to 30.0,
            null to 5.0,
        )
        result.categoryAmounts.last().isCategoryUnspecified shouldBe true
    }

    @Test
    fun `transfers become their own category when treated as expenses`() = runTest {
        // Given
        val transfer = Transfer(
            id = TransactionId(UUID.randomUUID()), title = null, description = null, category = null,
            time = now, settled = true, metadata = metadata, tags = emptyList(),
            fromAccount = usd.id, fromValue = value(30.0, "USD"),
            toAccount = eur.id, toValue = value(10.0, "EUR"),
        )
        val trns = listOf(expense(10.0, usd, food), transfer)

        // When
        val result = act(trns)(input(treatTransfers = true))

        // Then
        result.totalAmount shouldBe (40.0 plusOrMinus 1e-9)
        result.categoryAmounts.map { it.category?.name?.value to it.amount } shouldBe listOf(
            "Account transfers" to 30.0,
            "Food" to 10.0,
        )
    }
}
