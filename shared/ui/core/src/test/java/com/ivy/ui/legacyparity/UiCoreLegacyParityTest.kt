package com.ivy.ui.legacyparity

import com.ivy.base.time.TimeProvider
import com.ivy.base.time.impl.StandardTimeConverter
import com.ivy.ui.amount.amountToDoubleOrNull
import com.ivy.ui.amount.balancePrefix
import com.ivy.ui.amount.compactBalancePrefix
import com.ivy.ui.amount.format
import com.ivy.ui.amount.formatCrypto
import com.ivy.ui.amount.formatInputAmount
import com.ivy.ui.amount.formatInt
import com.ivy.ui.amount.normalizeExpression
import com.ivy.ui.amount.shortenAmount
import com.ivy.ui.amount.shouldShortAmount
import com.ivy.ui.currency.IvyCurrency
import com.ivy.ui.period.Month
import com.ivy.ui.period.PeriodState
import com.ivy.ui.period.TimePeriod
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.PropTestConfig
import io.kotest.property.arbitrary.choice
import io.kotest.property.arbitrary.constant
import io.kotest.property.arbitrary.double
import io.kotest.property.arbitrary.element
import io.kotest.property.arbitrary.int
import io.kotest.property.arbitrary.localDate
import io.kotest.property.arbitrary.long
import io.kotest.property.arbitrary.map
import io.kotest.property.arbitrary.orNull
import io.kotest.property.arbitrary.string
import io.kotest.property.checkAll
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Test
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.util.Locale

/** Runs the pre-migration code (see [LegacyUiCoreReference]) and the new code on the same random inputs. */
@OptIn(io.kotest.common.ExperimentalKotest::class)
class UiCoreLegacyParityTest {
    private val originalLocale = Locale.getDefault()
    private val locales = listOf(Locale.US, Locale.GERMANY, Locale.FRANCE, Locale("en", "IN"))
    private val config = PropTestConfig(iterations = 500)

    @After
    fun tearDown() {
        Locale.setDefault(originalLocale)
    }

    private val amounts = Arb.choice(
        Arb.double(-1e12, 1e12, includeNonFiniteEdgeCases = false),
        Arb.double(-1.0, 1.0, includeNonFiniteEdgeCases = false),
        Arb.long(-10_000_000L, 10_000_000L).map { it / 100.0 },
    )
    private val currencies = Arb.element("USD", "EUR", "JPY", "BGN", "", "BTC", "ETH", "USDT", "TON", "XXX")

    private suspend fun forEachLocale(block: suspend () -> Unit) {
        for (locale in locales) {
            Locale.setDefault(locale)
            block()
        }
    }

    @Test
    fun `display formatting matches the old code`() = runTest {
        forEachLocale {
            checkAll(config, amounts, currencies, Arb.int(0, 4)) { amount, currency, digits ->
                amount.format(currency) shouldBe LegacyUiCoreReference.formatCurrency(amount, currency)
                amount.format(digits) shouldBe LegacyUiCoreReference.formatDigits(amount, digits)
                amount.formatCrypto() shouldBe LegacyUiCoreReference.formatCrypto(amount)
                shortenAmount(amount) shouldBe LegacyUiCoreReference.shortenAmount(amount)
                shouldShortAmount(amount) shouldBe LegacyUiCoreReference.shouldShortAmount(amount)
            }
        }
    }

    @Test
    fun `decimal places and crypto detection match the old code`() = runTest {
        // The old list of crypto currencies is kept as is.
        for (code in LegacyUiCoreReference.CRYPTO + listOf("USD", "EUR", "", "XXX")) {
            IvyCurrency.getDecimalPlaces(code) shouldBe LegacyUiCoreReference.getDecimalPlaces(code)
            (IvyCurrency.fromCode(code)?.isCrypto == true) shouldBe (code in LegacyUiCoreReference.CRYPTO)
        }
    }

    @Test
    fun `amount input handling matches the old code`() = runTest {
        val digits = Arb.string(0, 9).map { s -> s.filter { it.isDigit() } }
        val symbols = Arb.element("0", "1", "5", "9", ".", ",", "00", "-", " ")
        forEachLocale {
            checkAll(config, digits, digits.orNull(), symbols, currencies) { intPart, decimals, symbol, currency ->
                val sep = java.text.DecimalFormatSymbols.getInstance().decimalSeparator
                val entered = if (decimals == null) intPart else "$intPart$sep$decimals"
                formatInputAmount(currency, entered, symbol) shouldBe
                    LegacyUiCoreReference.formatInputAmount(currency, entered, symbol)
                entered.amountToDoubleOrNull() shouldBe LegacyUiCoreReference.amountToDoubleOrNull(entered)
                entered.normalizeExpression() shouldBe LegacyUiCoreReference.normalizeExpression(entered)
            }
            checkAll(config, Arb.int()) { number ->
                formatInt(number) shouldBe LegacyUiCoreReference.formatInt(number)
            }
        }
    }

    @Test
    fun `balance prefixes match the old code`() = runTest {
        checkAll(config, amounts, amounts) { income, expenses ->
            balancePrefix(income, expenses) shouldBe LegacyUiCoreReference.balancePrefix(income, expenses)
            compactBalancePrefix(income, expenses) shouldBe
                LegacyUiCoreReference.compactBalancePrefix(income, expenses)
        }
    }

    private fun utcProvider(today: LocalDate) = object : TimeProvider {
        override fun getZoneId(): ZoneId = ZoneOffset.UTC
        override fun utcNow(): Instant = today.atTime(12, 0).toInstant(ZoneOffset.UTC)
        override fun localNow(): LocalDateTime = today.atTime(12, 0)
        override fun localDateNow(): LocalDate = today
        override fun localTimeNow(): LocalTime = LocalTime.NOON
    }

    private val days = Arb.localDate(LocalDate.of(2000, 1, 1), LocalDate.of(2040, 12, 31))

    @Test
    fun `the current month period matches the old code`() = runTest {
        checkAll(config, days, Arb.int(1, 31)) { today, startDay ->
            val period = TimePeriod.currentMonth(startDayOfMonth = startDay, timeProvider = utcProvider(today))
            val (month, year) = LegacyUiCoreReference.currentMonth(startDay, today)
            period shouldBe TimePeriod(month = Month(month), year = year)
        }
    }

    @Test
    fun `month ranges match the old code for every start day`() = runTest {
        checkAll(
            config,
            days,
            Arb.int(1, 12),
            Arb.choice(Arb.int(1990, 2050).map<Int, Int?> { it }, Arb.constant(null)),
            Arb.int(1, 31),
        ) { today, month, year, startDay ->
            val timeProvider = utcProvider(today)
            val range = TimePeriod(month = Month(month), year = year)
                .toRange(startDay, StandardTimeConverter(timeProvider), timeProvider)
            val (from, to) = LegacyUiCoreReference.monthRange(month, year, startDay, today)
            range.from shouldBe from
            range.to shouldBe to
        }
    }

    @Test
    fun `moving between months matches the old code`() = runTest {
        checkAll(config, days, Arb.int(1, 12), Arb.long(-30, 30), Arb.int(1990, 2050)) { today, month, step, year ->
            val timeProvider = utcProvider(today)
            val result = Month(month).incrementMonthPeriod(PeriodState(timeProvider), step, year, timeProvider)
            val (newMonth, newYear) = LegacyUiCoreReference.incrementMonth(month, step, year, today)
            result shouldBe TimePeriod(month = Month(newMonth), year = newYear)
        }
    }
}
