package com.ivy.ui.period

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.ivy.data.model.IntervalType
import com.ivy.ui.R

/** "day"/"days", "week"/"weeks", … for [intervalN] of this interval. */
@Composable
fun IntervalType.forDisplay(intervalN: Int): String {
    val plural = intervalN > 1 || intervalN == 0
    return stringResource(
        when (this) {
            IntervalType.DAY -> if (plural) R.string.days else R.string.day
            IntervalType.WEEK -> if (plural) R.string.weeks else R.string.week
            IntervalType.MONTH -> if (plural) R.string.months else R.string.month
            IntervalType.YEAR -> if (plural) R.string.years else R.string.year
        }
    )
}
