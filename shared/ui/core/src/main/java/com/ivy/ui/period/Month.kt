package com.ivy.ui.period

import androidx.compose.runtime.Immutable
import com.ivy.base.time.TimeProvider
import com.ivy.base.time.utcDateNow
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

private const val MonthsInYear = 12

/** A calendar month, [monthValue] 1 (January) to 12. */
@Suppress("DataClassFunctions")
@Immutable
data class Month(
    val monthValue: Int,
) {
    /** The localized month name, e.g. "January". */
    val name: String
        get() {
            val locale = Locale.getDefault()
            return java.time.Month.of(monthValue)
                .getDisplayName(TextStyle.FULL_STANDALONE, locale)
                .replaceFirstChar { it.titlecase(locale) }
        }

    fun toDate(timeProvider: TimeProvider): LocalDate =
        timeProvider.utcDateNow().withMonth(monthValue)

    /** The month [increment] months away from this month in [year], also selected in [periodState]. */
    fun incrementMonthPeriod(
        periodState: PeriodState,
        increment: Long,
        year: Int,
        timeProvider: TimeProvider,
    ): TimePeriod {
        val date = toDate(timeProvider).withYear(year).plusMonths(increment)
        val period = TimePeriod(month = Month(date.monthValue), year = date.year)
        periodState.updateSelectedPeriod(period)
        return period
    }

    fun toTimePeriod(): TimePeriod = TimePeriod(month = this)

    companion object {
        fun monthsList(): List<Month> = (1..MonthsInYear).map(::Month)

        fun fromMonthValue(code: Int): Month {
            require(code in 1..MonthsInYear) { "Invalid month: $code" }
            return Month(code)
        }
    }
}
