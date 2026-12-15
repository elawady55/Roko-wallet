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

package com.ivy.ui.legacyparity

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneOffset
import kotlin.math.abs
import kotlin.math.truncate

/**
 * Reference copies of the pre-migration code at commit 4bb95490
 * (`temp/legacy-code/.../utils/AmountFormatting.kt`, `domain/data/IvyCurrency.kt`,
 * `data/model/TimePeriod.kt`, `data/model/Month.kt`, `utils/DateExt.kt`).
 * The logic is copied as it was. Adaptations: "today" is a parameter instead of the system clock
 * (so old and new can be compared on the same day), time zone is UTC, and the old Android
 * `Currency` lookup is reduced to the crypto set (fiat lookups failed on the JVM either way).
 * Used only by the parity tests.
 */
@Suppress("MagicNumber", "ReturnCount")
object LegacyUiCoreReference {
    // region IvyCurrency
    val CRYPTO = setOf(
        "BTC", "ETH", "USDT", "BNB", "ADA", "XRP", "DOGE", "USDC", "DOT", "UNI", "BUSD", "BCH",
        "SOL", "LTC", "LINK", "SHIB", "LUNA", "AVAX", "MATIC", "CRO", "WBTC", "ALGO", "XLM", "MANA",
        "AXS", "DAI", "ICP", "ATOM", "FIL", "ETC", "DASH", "TRX", "TON",
    )

    private fun isCrypto(code: String): Boolean = code.isNotBlank() && code in CRYPTO

    fun getDecimalPlaces(code: String): Int = if (isCrypto(code)) 18 else 2
    // endregion

    // region AmountFormatting
    private fun localDecimalSeparator(): String = DecimalFormatSymbols.getInstance().decimalSeparator.toString()

    private fun localGroupingSeparator(): String = DecimalFormatSymbols.getInstance().groupingSeparator.toString()

    private fun String.normalizeAmount(): String =
        replace(localGroupingSeparator(), "").replace(localDecimalSeparator(), ".")

    fun amountToDoubleOrNull(value: String): Double? = value.normalizeAmount().toDoubleOrNull()

    fun normalizeExpression(value: String): String = value.normalizeAmount()

    fun formatDigits(amount: Double, digits: Int) = "%.${digits}f".format(amount)

    fun formatCurrency(amount: Double, currencyCode: String): String {
        return if (isCrypto(currencyCode)) {
            val result = formatCrypto(amount)
            when {
                result.lastOrNull() == localDecimalSeparator().firstOrNull() -> {
                    val newResult = result.dropLast(1)
                    if (newResult.isEmpty()) "0" else newResult
                }

                result.isEmpty() -> "0"
                else -> result
            }
        } else {
            DecimalFormat("#,##0.00").format(amount)
        }
    }

    fun formatCrypto(amount: Double): String {
        val pattern = "###,###,##0.${"0".repeat(9)}"
        val numberStringWithZeros = DecimalFormat(pattern).format(amount)
        var lastTrailingZeroIndex: Int? = null
        for (i in numberStringWithZeros.lastIndex.downTo(0)) {
            if (numberStringWithZeros[i] == '0') lastTrailingZeroIndex = i else break
        }
        return if (lastTrailingZeroIndex != null) {
            numberStringWithZeros.substring(0, lastTrailingZeroIndex)
        } else {
            numberStringWithZeros
        }
    }

    fun shortenAmount(amount: Double): String = when {
        abs(amount) >= 1_000_000 -> formatShortenedNumber(amount / 1_000_000, "m")
        abs(amount) >= 1_000 -> formatShortenedNumber(amount / 1_000, "k")
        else -> amount.toString()
    }

    private fun formatShortenedNumber(number: Double, extension: String): String =
        if (abs(number - number.toInt()) >= 0.009) {
            "${formatDigits(
                number,
                2
            )}$extension"
        } else {
            "${number.toInt()}$extension"
        }

    fun shouldShortAmount(amount: Double): Boolean = abs(amount) >= 100_000

    fun formatInt(number: Int): String = DecimalFormat("#,###,###,###").format(number)

    fun formatInputAmount(currency: String, amount: String, newSymbol: String, decimalCountMax: Int = 2): String? {
        val newlyEnteredNumberString = amount + newSymbol
        val decimalPartString = newlyEnteredNumberString.split(localDecimalSeparator()).getOrNull(1)
        val decimalCount = decimalPartString?.length ?: 0
        val amountDouble = amountToDoubleOrNull(newlyEnteredNumberString)
        val decimalCountOkay = isCrypto(currency) || decimalCount <= decimalCountMax
        if (amountDouble != null && decimalCountOkay) {
            val intPart = truncate(amountDouble).toInt()
            val decimalPartFormatted = if (decimalPartString != null) {
                "${localDecimalSeparator()}$decimalPartString"
            } else {
                ""
            }
            return formatInt(intPart) + decimalPartFormatted
        }
        return null
    }
    // endregion

    // region Period (TimePeriod / Month / DateExt), with UTC as the time zone and `today` injected

    /** Returns (monthValue, year) like the old `TimePeriod.currentMonth`. */
    fun currentMonth(startDayOfMonth: Int, todayUtc: LocalDate): Pair<Int, Int> {
        val periodDate = if (todayUtc.dayOfMonth >= startDayOfMonth) todayUtc else todayUtc.minusMonths(1)
        return periodDate.monthValue to periodDate.year
    }

    /** Old `TimePeriod(month, year).toRange(...)` for a month period, converting local times as UTC. */
    fun monthRange(monthValue: Int, year: Int?, startDateOfMonth: Int, todayUtc: LocalDate): Pair<Instant, Instant> {
        val monthDate = todayUtc.withMonth(monthValue)
        val date = if (year != null) monthDate.withYear(year) else monthDate
        return if (startDateOfMonth != 1) {
            val from = date.withDayOfMonthSafe(startDateOfMonth).atStartOfDay().toUtc()
            val to = date.plusMonths(1).withDayOfMonthSafe(startDateOfMonth).minusDays(1)
                .atTime(23, 59, 59).toUtc()
            from to to
        } else {
            date.withDayOfMonth(1).atStartOfDay().toUtc() to
                date.withDayOfMonth(date.lengthOfMonth()).atTime(LocalTime.MAX).toUtc()
        }
    }

    private fun LocalDateTime.toUtc(): Instant = toInstant(ZoneOffset.UTC)

    private fun LocalDate.withDayOfMonthSafe(targetDayOfMonth: Int): LocalDate {
        val maxDayOfMonth = lengthOfMonth()
        return withDayOfMonth(if (targetDayOfMonth > maxDayOfMonth) maxDayOfMonth else targetDayOfMonth)
    }

    /** Old `Month.incrementMonthPeriod` result as (monthValue, year). */
    fun incrementMonth(monthValue: Int, increment: Long, year: Int, todayUtc: LocalDate): Pair<Int, Int> {
        val incremented = todayUtc.withMonth(monthValue).withYear(year).plusMonths(increment)
        return incremented.monthValue to incremented.year
    }
    // endregion

    // region WalletUtil (unchanged file, kept to pin it)
    fun balancePrefix(income: Double, expenses: Double): String? = when {
        expenses != 0.0 && income != 0.0 -> null
        expenses < 0.0 && income == 0.0 -> "-"
        income > 0.0 && expenses == 0.0 -> "+"
        else -> null
    }

    fun compactBalancePrefix(income: Double, expenses: Double): String {
        val balance = income - expenses
        return when {
            balance > 0 -> "+"
            balance < 0 -> "-"
            else -> ""
        }
    }
    // endregion
}
