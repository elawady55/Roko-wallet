package com.ivy.ui.period

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import com.ivy.base.time.TimeConverter
import com.ivy.base.time.TimeProvider
import com.ivy.base.time.utcDateNow
import com.ivy.domain.model.FromToTimeRange
import com.ivy.ui.time.TimeFormatter
import java.time.LocalDate
import java.time.LocalTime

private const val MonthNameAbbreviationLength = 3

/**
 * The period a screen shows: a [month] (of [year], or the current year), a custom [fromToRange],
 * or the last N days/weeks/… ([lastNRange]). Exactly one of them is expected to be set.
 */
@Suppress("DataClassFunctions")
@Immutable
data class TimePeriod(
    val month: Month? = null,
    val year: Int? = null,
    val fromToRange: FromToTimeRange? = null,
    val lastNRange: LastNTimeRange? = null,
) {
    fun isValid(): Boolean = month != null || fromToRange != null || lastNRange != null

    fun toRange(
        startDateOfMonth: Int,
        timeConverter: TimeConverter,
        timeProvider: TimeProvider,
    ): FromToTimeRange = when {
        month != null -> {
            val monthDate = month.toDate(timeProvider)
            monthRange(
                date = if (year != null) monthDate.withYear(year) else monthDate,
                startDayOfMonth = startDateOfMonth,
                timeConverter = timeConverter,
            )
        }

        fromToRange != null -> fromToRange

        lastNRange != null -> FromToTimeRange(
            from = lastNRange.fromDate(timeProvider),
            to = timeProvider.utcNow()
        )

        else -> monthRange(timeProvider.utcDateNow(), startDayOfMonth = 1, timeConverter)
    }

    @Composable
    fun toDisplayShort(
        startDateOfMonth: Int,
        timeConverter: TimeConverter,
        timeProvider: TimeProvider,
        timeFormatter: TimeFormatter,
    ): String = when {
        month != null -> if (startDateOfMonth == 1) {
            monthName(month, timeProvider)
        } else {
            val range = toRange(startDateOfMonth, timeConverter, timeProvider)
            val style = TimeFormatter.Style.DateOnly(includeWeekDay = false)
            with(timeFormatter) {
                "${range.from?.formatLocal(style)} - ${range.to?.formatLocal(style)}"
            }
        }

        fromToRange != null -> fromToRange.toDisplay(timeFormatter)
        lastNRange != null -> "Last ${lastNRange.forDisplay()}"
        else -> "Custom"
    }

    @Composable
    fun toDisplayLong(
        startDateOfMonth: Int,
        timeProvider: TimeProvider,
        timeConverter: TimeConverter,
        timeFormatter: TimeFormatter
    ): String = when {
        month != null && startDateOfMonth == 1 -> monthName(month, timeProvider)
        month != null -> toRange(startDateOfMonth, timeConverter, timeProvider).toDisplay(timeFormatter)
        fromToRange != null -> fromToRange.toDisplay(timeFormatter)
        lastNRange != null -> "the last ${lastNRange.forDisplay()}"
        else -> toRange(startDateOfMonth, timeConverter, timeProvider).toDisplay(timeFormatter)
    }

    /** "March" in the current year, "Mar, 2024" otherwise. */
    private fun monthName(month: Month, timeProvider: TimeProvider): String =
        if (year != null && timeProvider.localNow().year != year) {
            "${month.name.take(MonthNameAbbreviationLength)}, $year"
        } else {
            month.name
        }

    companion object {
        /**
         * The monthly period that contains today, for months that start on [startDayOfMonth].
         * E.g. with the 10th: Nov 9 is in the Oct 10 – Nov 9 period, Nov 10 in Nov 10 – Dec 9.
         */
        fun currentMonth(startDayOfMonth: Int, timeProvider: TimeProvider): TimePeriod {
            val today = timeProvider.utcDateNow()
            val periodDate = if (today.dayOfMonth >= startDayOfMonth) today else today.minusMonths(1)
            return TimePeriod(month = Month(periodDate.monthValue), year = periodDate.year)
        }
    }
}

/**
 * The month of [date], starting on [startDayOfMonth]: the 1st to the last day, or e.g.
 * Oct 14 00:00 – Nov 13 23:59:59 for the 14th (clamped to short months).
 */
private fun monthRange(
    date: LocalDate,
    startDayOfMonth: Int,
    timeConverter: TimeConverter,
): FromToTimeRange = with(timeConverter) {
    if (startDayOfMonth == 1) {
        FromToTimeRange(
            from = date.withDayOfMonth(1).atStartOfDay().toUTC(),
            to = date.withDayOfMonth(date.lengthOfMonth()).atTime(LocalTime.MAX).toUTC(),
        )
    } else {
        FromToTimeRange(
            from = date.withDayOfMonthSafe(startDayOfMonth).atStartOfDay().toUTC(),
            to = date.plusMonths(1)
                .withDayOfMonthSafe(startDayOfMonth)
                .minusDays(1)
                .atTime(EndOfDay)
                .toUTC(),
        )
    }
}

private val EndOfDay: LocalTime = LocalTime.of(23, 59, 59)

private fun LocalDate.withDayOfMonthSafe(day: Int): LocalDate =
    withDayOfMonth(day.coerceAtMost(lengthOfMonth()))
