package com.ivy.ui.period

import androidx.compose.runtime.Immutable
import com.ivy.base.time.INSTANT_MAX_SAFE
import com.ivy.base.time.INSTANT_MIN_SAFE
import com.ivy.base.time.TimeProvider
import com.ivy.ui.time.TimeFormatter
import java.time.Instant

/** A time range where either end may be open (null). */
@Suppress("DataClassFunctions")
@Immutable
data class FromToTimeRange(
    val from: Instant?,
    val to: Instant?,
) {
    fun from(): Instant = from ?: INSTANT_MIN_SAFE

    fun to(): Instant = to ?: INSTANT_MAX_SAFE

    /** Now if the range includes it, otherwise the range start. */
    fun upcomingFrom(timeProvider: TimeProvider): Instant {
        val now = timeProvider.utcNow()
        return if (includes(now)) now else from()
    }

    /** Now if the range includes it, otherwise the range end. */
    fun overdueTo(timeProvider: TimeProvider): Instant {
        val now = timeProvider.utcNow()
        return if (includes(now)) now else to()
    }

    fun includes(dateTime: Instant): Boolean =
        dateTime.isAfter(from()) && dateTime.isBefore(to())

    fun toDisplay(timeFormatter: TimeFormatter): String = with(timeFormatter) {
        val style = TimeFormatter.Style.DateOnly(includeWeekDay = false)
        when {
            from != null && to != null -> "${from.formatLocal(style)} - ${to.formatLocal(style)}"
            from != null -> "From ${from.formatLocal(style)}"
            to != null -> "To ${to.formatLocal(style)}"
            else -> "Range"
        }
    }
}
