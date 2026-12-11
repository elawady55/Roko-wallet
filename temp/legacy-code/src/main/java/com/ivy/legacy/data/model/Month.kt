package com.ivy.legacy.data.model

import androidx.compose.runtime.Immutable
import com.ivy.base.time.TimeProvider
import com.ivy.base.time.utcDateNow
import com.ivy.legacy.state.PeriodState
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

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

    companion object {
        @Suppress("MagicNumber")
        fun monthsList(): MutableList<Month> = (1..12).map { Month(it) }.toMutableList()

        fun fromMonthValue(code: Int): Month =
            monthsList().first { it.monthValue == code }
    }

    fun toDate(timeProvider: TimeProvider): LocalDate =
        timeProvider.utcDateNow()
            .withMonth(monthValue)

    fun incrementMonthPeriod(
        periodState: PeriodState,
        increment: Long,
        year: Int,
        timeProvider: TimeProvider,
    ): TimePeriod {
        val incrementedMonth = toDate(timeProvider).withYear(year).plusMonths(increment)
        val incrementedPeriod = TimePeriod(
            month = fromMonthValue(incrementedMonth.monthValue),
            year = incrementedMonth.year
        )
        periodState.updateSelectedPeriod(incrementedPeriod)
        return incrementedPeriod
    }

    fun toTimePeriod(): TimePeriod = TimePeriod(
        month = this
    )
}
