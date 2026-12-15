package com.ivy.domain.action

import com.ivy.base.time.TimeProvider
import com.ivy.data.model.Account
import com.ivy.data.model.ExchangeRate
import com.ivy.data.model.Transaction
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.PositiveDouble
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.ExchangeRatesRepository
import com.ivy.data.repository.TransactionRepository
import com.ivy.domain.TestData
import com.ivy.domain.action.account.AccTrnsAct
import com.ivy.domain.action.account.CalcAccBalanceAct
import com.ivy.domain.action.account.CalcAccIncomeExpenseAct
import com.ivy.domain.action.exchange.ExchangeAct
import com.ivy.domain.action.settings.CalcBufferDiffAct
import com.ivy.domain.action.wallet.CalcIncomeExpenseAct
import com.ivy.domain.action.wallet.CalcWalletBalanceAct
import com.ivy.domain.pure.data.ClosedTimeRange
import io.kotest.matchers.comparables.shouldBeEqualComparingTo
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import java.math.BigDecimal

class BalanceActsTest {
    private val usd = TestData.account(currency = "USD")
    private val eur = TestData.account(currency = "EUR")
    private val excluded = TestData.account(currency = "USD", includeInBalance = false)

    private val transactionRepository = mockk<TransactionRepository>()
    private val accountRepository = mockk<AccountRepository>()
    private val exchangeRatesRepository = mockk<ExchangeRatesRepository>()
    private val timeProvider = mockk<TimeProvider> { every { utcNow() } returns TestData.Now }

    private val accTrnsAct = AccTrnsAct(transactionRepository)
    private val exchangeAct = ExchangeAct(exchangeRatesRepository)
    private val calcAccBalanceAct = CalcAccBalanceAct(accTrnsAct, timeProvider)

    private val range = ClosedTimeRange(from = TestData.Now.minusSeconds(3600), to = TestData.Now)

    private fun givenTransactions(account: Account, from: List<Transaction>, to: List<Transaction> = emptyList()) {
        coEvery { transactionRepository.findAllByAccountAndBetween(account.id, any(), any()) } returns from
        coEvery { transactionRepository.findAllToAccountAndBetween(account.id, any(), any()) } returns to
    }

    @Before
    fun setUp() {
        coEvery { exchangeRatesRepository.findRate(any(), any()) } answers {
            if (firstArg<String>() == "USD" && secondArg<String>() == "EUR") {
                ExchangeRate(
                    baseCurrency = AssetCode.unsafe("USD"),
                    currency = AssetCode.unsafe("EUR"),
                    rate = PositiveDouble.unsafe(0.5),
                    manualOverride = false,
                )
            } else {
                null
            }
        }
    }

    @Test
    fun `account balance includes transfers into the account`() = runTest {
        // Given
        givenTransactions(
            usd,
            from = listOf(TestData.income(100.0, usd), TestData.expense(30.0, usd), TestData.transfer(20.0, usd, eur)),
            to = listOf(TestData.transfer(40.0, eur, usd, toAmount = 80.0)),
        )

        // When
        val result = calcAccBalanceAct(CalcAccBalanceAct.Input(account = usd))

        // Then: 100 - 30 - 20 + 80
        result.balance shouldBeEqualComparingTo BigDecimal("130.0")
    }

    @Test
    fun `account income and expense add transfers only when asked`() = runTest {
        // Given
        givenTransactions(
            usd,
            from = listOf(TestData.income(100.0, usd), TestData.expense(30.0, usd), TestData.transfer(20.0, usd, eur)),
            to = listOf(TestData.transfer(40.0, eur, usd, toAmount = 80.0)),
        )
        val act = CalcAccIncomeExpenseAct(accTrnsAct, timeProvider)

        // When
        val without = act(CalcAccIncomeExpenseAct.Input(account = usd, range = range)).incomeExpensePair
        val with = act(
            CalcAccIncomeExpenseAct.Input(account = usd, range = range, includeTransfersInCalc = true)
        ).incomeExpensePair

        // Then
        without.income shouldBeEqualComparingTo BigDecimal("100.0")
        without.expense shouldBeEqualComparingTo BigDecimal("30.0")
        with.income shouldBeEqualComparingTo BigDecimal("180.0")
        with.expense shouldBeEqualComparingTo BigDecimal("50.0")
    }

    @Test
    fun `wallet balance sums included accounts in the base currency`() = runTest {
        // Given
        coEvery { accountRepository.findAll() } returns listOf(usd, eur, excluded)
        givenTransactions(usd, from = listOf(TestData.income(100.0, usd)))
        givenTransactions(eur, from = listOf(TestData.income(10.0, eur)))
        givenTransactions(excluded, from = listOf(TestData.income(1000.0, excluded)))
        val act = CalcWalletBalanceAct(accountRepository, calcAccBalanceAct, exchangeAct)

        // When
        val balance = act(CalcWalletBalanceAct.Input(baseCurrency = "USD"))
        val withExcluded = act(CalcWalletBalanceAct.Input(baseCurrency = "USD", withExcluded = true))

        // Then: 100 USD + 10 EUR (= 20 USD)
        balance shouldBeEqualComparingTo BigDecimal("120.0")
        withExcluded shouldBeEqualComparingTo BigDecimal("1120.0")
    }

    @Test
    fun `wallet income and expense skip excluded accounts and exchange the rest`() = runTest {
        // Given
        givenTransactions(usd, from = listOf(TestData.income(100.0, usd), TestData.expense(5.0, usd)))
        givenTransactions(eur, from = listOf(TestData.expense(10.0, eur)))
        givenTransactions(excluded, from = listOf(TestData.income(1000.0, excluded)))
        val act = CalcIncomeExpenseAct(accTrnsAct, exchangeAct)

        // When
        val result =
            act(CalcIncomeExpenseAct.Input(baseCurrency = "USD", accounts = listOf(usd, eur, excluded), range = range))

        // Then: expense 5 USD + 10 EUR (= 20 USD)
        result.income shouldBeEqualComparingTo BigDecimal("100.0")
        result.expense shouldBeEqualComparingTo BigDecimal("25.0")
    }

    @Test
    fun `buffer difference is balance minus buffer`() {
        // Given / When
        val result =
            CalcBufferDiffAct()(CalcBufferDiffAct.Input(balance = BigDecimal("100"), buffer = BigDecimal("30")))

        // Then
        result shouldBeEqualComparingTo BigDecimal("70")
    }
}
