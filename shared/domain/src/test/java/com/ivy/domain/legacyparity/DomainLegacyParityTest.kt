package com.ivy.domain.legacyparity

import com.ivy.base.model.TransactionType
import com.ivy.base.time.TimeProvider
import com.ivy.data.model.ExchangeRate
import com.ivy.data.model.IntervalType
import com.ivy.data.model.PlannedPaymentRule
import com.ivy.data.model.PlannedPaymentRuleId
import com.ivy.data.model.Transaction
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.NonNegativeDouble
import com.ivy.data.model.primitive.PositiveDouble
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.CurrencyRepository
import com.ivy.data.repository.ExchangeRatesRepository
import com.ivy.data.repository.PlannedPaymentRuleRepository
import com.ivy.data.repository.TransactionRepository
import com.ivy.data.repository.mapper.TransactionMapper
import com.ivy.domain.TestData
import com.ivy.domain.legacyparity.LegacyDomainReference.toLegacy
import com.ivy.domain.logic.PlannedPaymentsGenerator
import com.ivy.domain.logic.PlannedPaymentsLogic
import com.ivy.domain.logic.currency.ExchangeRatesLogic
import com.ivy.domain.model.filterOverdue
import com.ivy.domain.model.filterUpcoming
import com.ivy.domain.pure.exchange.exchange
import com.ivy.domain.pure.transaction.WalletValueFunctions
import io.kotest.matchers.comparables.shouldBeEqualComparingTo
import io.kotest.matchers.doubles.plusOrMinus
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.PropTestConfig
import io.kotest.property.arbitrary.bind
import io.kotest.property.arbitrary.boolean
import io.kotest.property.arbitrary.double
import io.kotest.property.arbitrary.element
import io.kotest.property.arbitrary.enum
import io.kotest.property.arbitrary.instant
import io.kotest.property.arbitrary.int
import io.kotest.property.arbitrary.list
import io.kotest.property.arbitrary.localDateTime
import io.kotest.property.arbitrary.long
import io.kotest.property.arbitrary.orNull
import io.kotest.property.checkAll
import io.mockk.coEvery
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.math.BigDecimal
import java.math.RoundingMode
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.temporal.ChronoUnit
import java.util.UUID

/**
 * Runs the pre-migration code (see [LegacyDomainReference]) and the new code on the same random inputs.
 * Where they differ on purpose (the fixes from task 010), the tests say so and check the new behavior.
 */
@OptIn(io.kotest.common.ExperimentalKotest::class)
class DomainLegacyParityTest {
    private val config = PropTestConfig(iterations = 400)

    // Base currency USD. Rates from USD; JPY has no rate.
    private val rates = mapOf("EUR" to 0.5, "BGN" to 1.9558, "GBP" to 0.79)
    private val rateOf: (String, String) -> Double? = { base, currency -> if (base == "USD") rates[currency] else null }

    private val accounts = listOf("USD", "EUR", "BGN", "JPY").map { TestData.account(currency = it) }
    private val outside = TestData.account(currency = "GBP")
    private val allAccounts = accounts + outside

    private val exchangeEffect: Exchange = { data, amount ->
        exchange(data, amount) { base, currency ->
            rateOf(base, currency)?.let {
                ExchangeRate(AssetCode.unsafe(base), AssetCode.unsafe(currency), PositiveDouble.unsafe(it), false)
            }
        }
    }

    private val positiveAmounts = Arb.double(0.01, 1_000_000.0, includeNonFiniteEdgeCases = false)
        .let { arb ->
            io.kotest.property.arbitrary.arbitrary {
                BigDecimal(
                    arb.bind()
                ).setScale(2, RoundingMode.HALF_UP).toDouble().coerceAtLeast(0.01)
            }
        }

    private val times = Arb.instant(Instant.parse("2020-01-01T00:00:00Z"), Instant.parse("2030-01-01T00:00:00Z"))
        .let { arb -> io.kotest.property.arbitrary.arbitrary { arb.bind().truncatedTo(ChronoUnit.SECONDS) } }

    private val transactions: Arb<Transaction> = Arb.bind(
        Arb.enum<TransactionType>(),
        Arb.element(allAccounts),
        Arb.element(allAccounts),
        positiveAmounts,
        positiveAmounts,
        times,
        Arb.boolean(),
    ) { type, from, to, amount, toAmount, time, settled ->
        when (type) {
            TransactionType.INCOME -> TestData.income(amount, from, time = time, settled = settled)
            TransactionType.EXPENSE -> TestData.expense(amount, from, time = time, settled = settled)
            TransactionType.TRANSFER ->
                TestData.transfer(amount, from, to, toAmount = toAmount, time = time, settled = settled)
        }
    }

    private infix fun BigDecimal.shouldMatch(expected: BigDecimal) {
        setScale(6, RoundingMode.HALF_UP) shouldBeEqualComparingTo expected.setScale(6, RoundingMode.HALF_UP)
    }

    @Test
    fun `wallet income, expense and transfer values match the old legacy functions`() = runTest {
        val arg = WalletValueFunctions.Argument(accounts = accounts, baseCurrency = "USD", exchange = exchangeEffect)
        val legacyAccounts = accounts.map { it.toLegacy() }
        checkAll(config, transactions) { trn ->
            val old = trn.toLegacy()
            WalletValueFunctions.income(trn, arg) shouldMatch
                LegacyDomainReference.walletIncome(old, legacyAccounts, "USD", exchangeEffect)
            WalletValueFunctions.expense(trn, arg) shouldMatch
                LegacyDomainReference.walletExpense(old, legacyAccounts, "USD", exchangeEffect)
            // Fixed in task 010: the new code matches the legacy transfer income again.
            WalletValueFunctions.transferIncome(trn, arg) shouldMatch
                LegacyDomainReference.walletTransferIncome(old, legacyAccounts, "USD", exchangeEffect)
            WalletValueFunctions.transferExpenses(trn, arg) shouldMatch
                LegacyDomainReference.walletTransferExpenses(old, legacyAccounts, "USD", exchangeEffect)
        }
    }

    @Test
    fun `exchange rates logic matches the old code`() = runTest {
        val ratesRepository = mockk<ExchangeRatesRepository> {
            coEvery { findRate(any(), any()) } answers {
                rateOf(firstArg(), secondArg())?.let {
                    ExchangeRate(
                        AssetCode.unsafe(firstArg()),
                        AssetCode.unsafe(secondArg()),
                        PositiveDouble.unsafe(it),
                        false,
                    )
                }
            }
        }
        val accountRepository = mockk<AccountRepository> { coEvery { findAll() } returns allAccounts }
        val currencyRepository =
            mockk<CurrencyRepository> { coEvery { getBaseCurrency() } returns AssetCode.unsafe("USD") }
        val new = ExchangeRatesLogic(ratesRepository, accountRepository, currencyRepository)
        val old = LegacyDomainReference.ExchangeRatesLogic(rateOf)
        val legacyAccounts = allAccounts.map { it.toLegacy() }
        val currencies = Arb.element("USD", "EUR", "BGN", "JPY", "GBP")

        checkAll(config, transactions, currencies, currencies, positiveAmounts) { trn, from, to, amount ->
            new.amountBaseCurrency(trn, "USD", allAccounts) shouldBe
                (old.amountBaseCurrency(trn.toLegacy(), "USD", legacyAccounts) plusOrMinus 1e-9)
            new.toAmountBaseCurrency(trn, "USD", allAccounts) shouldBe
                (old.toAmountBaseCurrency(trn.toLegacy(), "USD", legacyAccounts) plusOrMinus 1e-9)
            new.convertAmount("USD", amount, from, to) shouldBe
                (old.convertAmount("USD", amount, from, to) plusOrMinus 1e-9)
            new.amountBaseCurrency(amount, from, "USD") shouldBe
                (old.amountBaseCurrency(amount, from, "USD") plusOrMinus 1e-9)
        }
        checkAll(config, Arb.list(transactions, 0..20)) { trns ->
            val expected = trns.sumOf { old.amountBaseCurrency(it.toLegacy(), "USD", legacyAccounts) }
            new.sumInBaseCurrency(trns) shouldBe (expected plusOrMinus 1e-6)
        }
    }

    @Test
    fun `monthly amounts of planned payments match the old code`() = runTest {
        val usd = accounts.first()
        val ruleRepository = mockk<PlannedPaymentRuleRepository>()
        val accountRepository = mockk<AccountRepository> { coEvery { findAll() } returns accounts }
        val currencyRepository =
            mockk<CurrencyRepository> { coEvery { getBaseCurrency() } returns AssetCode.unsafe("USD") }
        val logic = PlannedPaymentsLogic(
            plannedPaymentRuleRepository = ruleRepository,
            currencyRepository = currencyRepository,
            exchangeRatesLogic = ExchangeRatesLogic(mockk(relaxed = true), accountRepository, currencyRepository),
            accountRepository = accountRepository,
            transactionRepository = mockk(),
        )
        checkAll(
            config,
            positiveAmounts,
            Arb.int(-2, 12).orNull(),
            Arb.enum<IntervalType>().orNull()
        ) { amount, n, type ->
            val rule = PlannedPaymentRule(
                id = PlannedPaymentRuleId(UUID.randomUUID()),
                startDate = TestData.Now,
                intervalN = n,
                intervalType = type,
                oneTime = false,
                type = TransactionType.EXPENSE,
                account = usd.id,
                amount = NonNegativeDouble.unsafe(amount),
                category = null,
                title = null,
                description = null,
            )
            coEvery { ruleRepository.findAllByOneTime(false) } returns listOf(rule)
            logic.recurringExpenses() shouldBe
                (
                    LegacyDomainReference.amountForMonth(amount, oneTime = false, intervalN = n, intervalType = type)
                        plusOrMinus 1e-6
                    )
        }
    }

    @Test
    fun `upcoming and overdue planned transactions match the old legacy filters`() = runTest {
        val zones = Arb.element(
            listOf("UTC", "Europe/Sofia", "America/New_York", "Asia/Tokyo", "Pacific/Kiritimati", "Pacific/Pago_Pago")
                .map(ZoneId::of)
        )
        val nows = Arb.localDateTime(LocalDateTime.of(2020, 1, 1, 0, 0), LocalDateTime.of(2029, 12, 31, 23, 59))
            .let { arb -> io.kotest.property.arbitrary.arbitrary { arb.bind().withNano(0) } }
        // Due dates within two days of "now", where the midnight split matters.
        val offsets = Arb.list(Arb.long(-2 * 86_400L, 2 * 86_400L), 1..15)
        checkAll(config, zones, nows, transactions, offsets) { zone, localNow, template, secondsFromNow ->
            val nowUtc = localNow.atZone(zone).toInstant()
            val trns = secondsFromNow.map { seconds ->
                val time = nowUtc.plusSeconds(seconds)
                when (template) {
                    is com.ivy.data.model.Income -> template.copy(time = time, settled = false)
                    is com.ivy.data.model.Expense -> template.copy(time = time, settled = false)
                    is com.ivy.data.model.Transfer -> template.copy(time = time, settled = seconds % 2 == 0L)
                }
            }
            val timeProvider = object : TimeProvider {
                override fun getZoneId(): ZoneId = zone
                override fun utcNow(): Instant = localNow.atZone(zone).toInstant()
                override fun localNow(): LocalDateTime = localNow
                override fun localDateNow(): LocalDate = localNow.toLocalDate()
                override fun localTimeNow(): LocalTime = localNow.toLocalTime()
            }
            val legacy = trns.map { it.toLegacy() }
            // Fixed in task 010: the new filters split at the user's local midnight, like the legacy ones.
            trns.filterUpcoming(timeProvider).map { it.toLegacy() } shouldBe
                LegacyDomainReference.filterUpcoming(legacy, localNow, zone)
            trns.filterOverdue(timeProvider).map { it.toLegacy() } shouldBe
                LegacyDomainReference.filterOverdue(legacy, localNow, zone)
        }
    }

    @Test
    fun `generated planned payment dates match the old code except the month-end drift`() = runTest {
        val usd = accounts.first()
        val accountRepository = mockk<AccountRepository> { coEvery { findById(any()) } returns usd }
        checkAll(config, times, Arb.int(1, 3), Arb.enum<IntervalType>(), Arb.int(0, 3)) { start, n, type, existing ->
            val saved = mutableListOf<Transaction>()
            val transactionRepository = mockk<TransactionRepository> {
                coEvery { deletedByRecurringRuleIdAndNoDateTime(any()) } just runs
                coEvery { save(capture(saved)) } just runs
                coEvery { findAllByRecurringRuleId(any()) } returns List(existing) { TestData.expense(1.0, usd) }
            }
            val rule = PlannedPaymentRule(
                id = PlannedPaymentRuleId(UUID.randomUUID()),
                startDate = start,
                intervalN = n,
                intervalType = type,
                oneTime = false,
                type = TransactionType.EXPENSE,
                account = usd.id,
                amount = NonNegativeDouble.unsafe(10.0),
                category = null,
                title = null,
                description = null,
            )
            PlannedPaymentsGenerator(TransactionMapper(accountRepository), transactionRepository).generate(rule)
            val newDates = saved.map { it.time }
            val oldDates = LegacyDomainReference.generatedDates(start, n, type, existing)

            val startDay = start.atZone(ZoneOffset.UTC).dayOfMonth
            val canDrift = (type == IntervalType.MONTH && startDay > 28) ||
                (type == IntervalType.YEAR && startDay == 29)
            if (!canDrift) {
                newDates shouldBe oldDates
            } else {
                // Fixed in task 010: each date is start + k intervals, so it keeps the start day when the
                // month has it. (The old drift could fit one extra date into the 3-year window.)
                val end = start.plusSeconds(94_608_000)
                val start0 = start.atZone(ZoneOffset.UTC)
                val expected = generateSequence(0L) { it + 1 }
                    .map { k ->
                        if (type == IntervalType.MONTH) {
                            start0.plusMonths(k * n).toInstant()
                        } else {
                            start0.plusYears(k * n).toInstant()
                        }
                    }
                    .takeWhile { it.isBefore(end) }
                    .drop(existing)
                    .take(72)
                    .toList()
                newDates shouldBe expected
                newDates.forEach { date ->
                    val day = date.atZone(ZoneOffset.UTC).toLocalDate()
                    day.dayOfMonth shouldBe minOf(startDay, day.lengthOfMonth())
                }
            }
        }
    }
}
