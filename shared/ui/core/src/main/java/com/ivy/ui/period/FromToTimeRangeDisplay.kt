package com.ivy.ui.period

import com.ivy.domain.model.FromToTimeRange
import com.ivy.ui.time.TimeFormatter

/** "Mar 05 2025 - Apr 04 2025", "From …", "To …" or "Range" when both ends are open. */
fun FromToTimeRange.toDisplay(timeFormatter: TimeFormatter): String = with(timeFormatter) {
    val style = TimeFormatter.Style.DateOnly(includeWeekDay = false)
    val from = from
    val to = to
    when {
        from != null && to != null -> "${from.formatLocal(style)} - ${to.formatLocal(style)}"
        from != null -> "From ${from.formatLocal(style)}"
        to != null -> "To ${to.formatLocal(style)}"
        else -> "Range"
    }
}
