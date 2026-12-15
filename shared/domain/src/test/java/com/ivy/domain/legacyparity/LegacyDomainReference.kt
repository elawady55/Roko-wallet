// Verbatim copies of the pre-migration code; kept in its original style on purpose.
@file:Suppress(
    "DataClassTypedIDs",
    "NoImplicitFunctionReturnType",
    "MaximumLineLength",
    "MaxLineLength",
    "MultiLineIfElse",
    "ReturnCount",
    "MagicNumber",
)

package com.ivy.domain.legacyparity

import arrow.core.Option
import arrow.core.toOption
import com.ivy.base.model.TransactionType
import com.ivy.data.model.Account
import com.ivy.data.model.Expense
import com.ivy.data.model.Income
import com.ivy.data.model.IntervalType
import com.ivy.data.model.Transaction
import com.ivy.data.model.Transfer
import com.ivy.domain.pure.exchange.ExchangeData
import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.temporal.ChronoUnit
import java.util.UUID

/**
 * Reference copies of the pre-migration code at commit 4bb95490, used only by the parity tests:
 * - `WalletValueFunctionsLegacy` + `LegacyExchangeTrns` + `LegacyTrnFunctions.trnCurrency`
 *   (`temp/legacy-code/.../domain/pure/...`), on the old `com.ivy.base.legacy.Transaction` and
 *   `com.ivy.legacy.datamodel.Account` models, reduced to the fields they read;
 * - `ExchangeRatesLogic` (`domain/deprecated/logic/currency`);
 * - `PlannedPaymentsLogic.amountForMonthInBaseCurrency`;
 * - `filterUpcomingLegacy` / `filterOverdueLegacy` / `todayStartOfDayUtc` (`data/model/FromToTimeRange.kt`);
 * - the date loop of `PlannedPaymentsGenerator.generateRecurring` and `IntervalType.incrementDate`.
 * The logic is unchanged; only the inputs are passed in instead of read from DAOs.
 */
@Suppress("MagicNumber")
object LegacyDomainReference {
    data class LegacyAccount(val id: UUID, val currency: String?)

    data class LegacyTransaction(
        val accountId: UUID,
        val type: TransactionType,
        val amount: BigDecimal,
        val toAccountId: UUID?,
        val toAmount: BigDecimal,
        val dateTime: Instant?,
        val dueDate: Instant?,
    )

    /** What the old `Transaction.toLegacy(...)` produced from a domain transaction. */
    fun Transaction.toLegacy(): LegacyTransaction = when (this) {
        is Income -> legacy(account.value, TransactionType.INCOME, value.amount.value, null, value.amount.value)
        is Expense -> legacy(account.value, TransactionType.EXPENSE, value.amount.value, null, value.amount.value)
        is Transfer -> legacy(
            fromAccount.value,
            TransactionType.TRANSFER,
            fromValue.amount.value,
            toAccount.value,
            toValue.amount.value,
        )
    }

    private fun Transaction.legacy(
        accountId: UUID,
        type: TransactionType,
        amount: Double,
        toAccountId: UUID?,
        toAmount: Double,
    ) = LegacyTransaction(
        accountId = accountId,
        type = type,
        amount = amount.toBigDecimal(),
        toAccountId = toAccountId,
        toAmount = toAmount.toBigDecimal(),
        dateTime = time.takeIf { settled },
        dueDate = time.takeUnless { settled },
    )

    fun Account.toLegacy() = LegacyAccount(id = id.value, currency = asset.code)

    // region WalletValueFunctionsLegacy
    private fun trnCurrency(
        trn: LegacyTransaction,
        accounts: List<LegacyAccount>,
        baseCurrency: String
    ): Option<String> {
        val account = accounts.find { it.id == trn.accountId } ?: return baseCurrency.toOption()
        return (account.currency ?: baseCurrency).toOption()
    }

    private suspend fun exchangeInBaseCurrency(
        trn: LegacyTransaction,
        baseCurrency: String,
        accounts: List<LegacyAccount>,
        exchange: suspend (ExchangeData, BigDecimal) -> Option<BigDecimal>,
    ): BigDecimal = exchange(
        ExchangeData(baseCurrency = baseCurrency, fromCurrency = trnCurrency(trn, accounts, baseCurrency)),
        trn.amount
    ).getOrNull() ?: BigDecimal.ZERO

    suspend fun walletIncome(trn: LegacyTransaction, accounts: List<LegacyAccount>, base: String, exchange: Exchange) =
        if (trn.type == TransactionType.INCOME) exchangeInBaseCurrency(
            trn,
            base,
            accounts,
            exchange
        ) else BigDecimal.ZERO

    suspend fun walletExpense(trn: LegacyTransaction, accounts: List<LegacyAccount>, base: String, exchange: Exchange) =
        if (trn.type == TransactionType.EXPENSE) exchangeInBaseCurrency(
            trn,
            base,
            accounts,
            exchange
        ) else BigDecimal.ZERO

    suspend fun walletTransferIncome(
        trn: LegacyTransaction,
        accounts: List<LegacyAccount>,
        base: String,
        exchange: Exchange,
    ): BigDecimal {
        val condition = accounts.any { it.id == trn.toAccountId }
        return if (trn.type == TransactionType.TRANSFER && condition) {
            exchangeInBaseCurrency(
                trn.copy(amount = trn.toAmount, accountId = trn.toAccountId ?: trn.accountId),
                base,
                accounts,
                exchange
            )
        } else {
            BigDecimal.ZERO
        }
    }

    suspend fun walletTransferExpenses(
        trn: LegacyTransaction,
        accounts: List<LegacyAccount>,
        base: String,
        exchange: Exchange,
    ): BigDecimal {
        val condition = accounts.any { it.id == trn.accountId }
        return if (trn.type == TransactionType.TRANSFER && condition) {
            exchangeInBaseCurrency(trn, base, accounts, exchange)
        } else {
            BigDecimal.ZERO
        }
    }
    // endregion

    // region ExchangeRatesLogic
    class ExchangeRatesLogic(private val rate: (base: String, currency: String) -> Double?) {
        private fun exchangeRate(baseCurrency: String, currency: String): Double {
            val rate = rate(baseCurrency, currency) ?: return 1.0
            if (rate <= 0) return 1.0
            return rate
        }

        fun amountBaseCurrency(amount: Double, amountCurrency: String, baseCurrency: String): Double =
            if (amountCurrency != baseCurrency) {
                amount / exchangeRate(baseCurrency = baseCurrency, currency = amountCurrency)
            } else {
                amount
            }

        fun amountBaseCurrency(trn: LegacyTransaction, baseCurrency: String, accounts: List<LegacyAccount>): Double =
            amountBaseCurrency(trn.amount.toDouble(), trn.accountId, baseCurrency, accounts)

        fun amountBaseCurrency(amount: Double, accountId: UUID, baseCurrency: String, accounts: List<LegacyAccount>): Double {
            val trnCurrency = accounts.find { it.id == accountId }?.currency ?: return amount
            return amountBaseCurrency(amount = amount, amountCurrency = trnCurrency, baseCurrency = baseCurrency)
        }

        fun toAmountBaseCurrency(trn: LegacyTransaction, baseCurrency: String, accounts: List<LegacyAccount>): Double {
            val amount = trn.toAmount
            val toCurrency = accounts.find { it.id == trn.toAccountId }?.currency ?: return amount.toDouble()
            return amountBaseCurrency(
                amount = amount.toDouble(),
                amountCurrency = toCurrency,
                baseCurrency = baseCurrency
            )
        }

        fun convertAmount(baseCurrency: String, amount: Double, fromCurrency: String, toCurrency: String): Double {
            if (fromCurrency == toCurrency) return amount
            val amountBaseCurrency = amount / exchangeRate(baseCurrency = baseCurrency, currency = fromCurrency)
            return amountBaseCurrency * exchangeRate(baseCurrency = baseCurrency, currency = toCurrency)
        }
    }
    // endregion

    // region PlannedPaymentsLogic.amountForMonthInBaseCurrency
    private const val AVG_DAYS_IN_MONTH = 30.436875

    fun amountForMonth(amountBaseCurrency: Double, oneTime: Boolean, intervalN: Int?, intervalType: IntervalType?): Double {
        if (oneTime) return amountBaseCurrency
        val n = intervalN ?: return amountBaseCurrency
        if (n <= 0) return amountBaseCurrency
        return when (intervalType) {
            IntervalType.DAY -> (amountBaseCurrency / (1 / AVG_DAYS_IN_MONTH)) / n
            IntervalType.WEEK -> (amountBaseCurrency / (7 / AVG_DAYS_IN_MONTH)) / n
            IntervalType.MONTH -> amountBaseCurrency / n
            IntervalType.YEAR -> amountBaseCurrency / (12 * n)
            null -> amountBaseCurrency
        }
    }
    // endregion

    // region filterUpcomingLegacy / filterOverdueLegacy
    private fun todayStartOfDayUtc(localNow: LocalDateTime, zone: ZoneId): Instant =
        localNow.withHour(0).withMinute(0).withSecond(0).atZone(zone).toInstant()

    fun filterUpcoming(trns: List<LegacyTransaction>, localNow: LocalDateTime, zone: ZoneId): List<LegacyTransaction> {
        val start = todayStartOfDayUtc(localNow, zone)
        return trns.filter { it.dueDate != null && it.dueDate.isAfter(start) }
    }

    fun filterOverdue(trns: List<LegacyTransaction>, localNow: LocalDateTime, zone: ZoneId): List<LegacyTransaction> {
        val start = todayStartOfDayUtc(localNow, zone)
        return trns.filter { it.dueDate != null && it.dueDate.isBefore(start) }
    }
    // endregion

    // region PlannedPaymentsGenerator date loop (with the old drift)
    private fun IntervalType.incrementDate(date: Instant, intervalN: Long): Instant = when (this) {
        IntervalType.DAY -> date.plus(intervalN, ChronoUnit.DAYS)
        IntervalType.WEEK -> date.plus(intervalN * 7, ChronoUnit.DAYS)
        IntervalType.MONTH -> date.atZone(ZoneOffset.UTC).plusMonths(intervalN).toInstant()
        IntervalType.YEAR -> date.atZone(ZoneOffset.UTC).plusYears(intervalN).toInstant()
    }

    fun generatedDates(startDate: Instant, intervalN: Int, intervalType: IntervalType, existing: Int): List<Instant> {
        val endDate = startDate.plusSeconds(94_608_000)
        var trnsToSkip = existing
        var generated = 0
        var date = startDate
        val result = mutableListOf<Instant>()
        while (date.isBefore(endDate)) {
            if (generated >= 72) break
            if (trnsToSkip > 0) {
                trnsToSkip--
            } else {
                result += date
                generated++
            }
            date = intervalType.incrementDate(date = date, intervalN = intervalN.toLong())
        }
        return result
    }
    // endregion
}

typealias Exchange = suspend (ExchangeData, BigDecimal) -> Option<BigDecimal>
