package com.ivy.domain.action

import arrow.core.Some
import com.ivy.data.model.Category
import com.ivy.data.model.CategoryId
import com.ivy.data.model.ExchangeRate
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import com.ivy.data.repository.ExchangeRatesRepository
import com.ivy.domain.TestData
import com.ivy.domain.action.category.CategoryIncomeWithAccountFiltersAct
import com.ivy.domain.action.exchange.ExchangeAct
import com.ivy.domain.action.transaction.CalcTrnsIncomeExpenseAct
import com.ivy.domain.pure.transaction.CategoryValueFunctions
import io.kotest.matchers.comparables.shouldBeEqualComparingTo
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import java.math.BigDecimal
import java.util.UUID

class CategoryIncomeActsTest {
    private val usd = TestData.account(currency = "USD")
    private val eur = TestData.account(currency = "EUR")
    private val food = Category(
        id = CategoryId(UUID.randomUUID()),
        name = NotBlankTrimmedString.unsafe("Food"),
        color = ColorInt(0),
        icon = null,
        orderNum = 0.0,
    )
    private val ratesRepository = mockk<ExchangeRatesRepository>()
    private val calcTrnsIncomeExpenseAct = CalcTrnsIncomeExpenseAct(ExchangeAct(ratesRepository))

    @Before
    fun setUp() {
        // 1 USD = 0.5 EUR
        coEvery { ratesRepository.findRate(any(), any()) } returns null
        coEvery { ratesRepository.findRate("USD", "EUR") } returns ExchangeRate(
            baseCurrency = AssetCode.unsafe("USD"),
            currency = AssetCode.unsafe("EUR"),
            rate = PositiveDouble.unsafe(0.5),
            manualOverride = false,
        )
    }

    @Test
    fun `income, expense and transfers are totalled in the base currency`() = runTest {
        // Given
        val trns = listOf(
            TestData.income(10.0, eur),
            TestData.expense(5.0, usd),
            TestData.transfer(amount = 30.0, from = usd, to = eur, toAmount = 10.0),
        )

        // When
        val result = calcTrnsIncomeExpenseAct(
            CalcTrnsIncomeExpenseAct.Input(transactions = trns, baseCurrency = "USD", accounts = listOf(usd, eur))
        )

        // Then
        result.income shouldBeEqualComparingTo BigDecimal("20")
        result.expense shouldBeEqualComparingTo BigDecimal("5.0")
        result.transferIncome shouldBeEqualComparingTo BigDecimal("20")
        result.transferExpense shouldBeEqualComparingTo BigDecimal("30.0")
    }

    @Test
    fun `category totals only count the category's transactions in the filtered accounts`() = runTest {
        // Given
        val other = TestData.account(currency = "USD")
        val trns = listOf(
            TestData.expense(5.0, usd, category = food.id),
            TestData.expense(7.0, other, category = food.id),
            TestData.expense(100.0, usd),
            TestData.income(2.0, usd, category = food.id),
        )
        val act = CategoryIncomeWithAccountFiltersAct(calcTrnsIncomeExpenseAct)

        // When
        val filtered = act(
            CategoryIncomeWithAccountFiltersAct.Input(
                transactions = trns,
                accountFilterList = listOf(usd),
                category = food,
                baseCurrency = "USD",
            )
        )

        // Then
        filtered.expense shouldBeEqualComparingTo BigDecimal("5.0")
        filtered.income shouldBeEqualComparingTo BigDecimal("2.0")
    }

    @Test
    fun `category value functions count and exchange only matching transactions`() = runTest {
        // Given
        val arg = CategoryValueFunctions.Argument(
            categoryId = food.id.value,
            accounts = listOf(usd, eur),
            exchangeToBaseCurrency = { from, amount ->
                Some(if (from.getOrNull() == "EUR") amount * BigDecimal(2) else amount)
            },
        )
        val expense = TestData.expense(10.0, eur, category = food.id)
        val income = TestData.income(3.0, usd, category = food.id)
        val unrelated = TestData.income(3.0, usd)

        // When / Then
        CategoryValueFunctions.balance(expense, arg) shouldBeEqualComparingTo BigDecimal("-20.0")
        CategoryValueFunctions.balance(income, arg) shouldBeEqualComparingTo BigDecimal("3.0")
        CategoryValueFunctions.balance(unrelated, arg) shouldBeEqualComparingTo BigDecimal.ZERO
        CategoryValueFunctions.expenseCount(expense, arg) shouldBeEqualComparingTo BigDecimal.ONE
        CategoryValueFunctions.incomeCount(expense, arg) shouldBeEqualComparingTo BigDecimal.ZERO
    }
}
