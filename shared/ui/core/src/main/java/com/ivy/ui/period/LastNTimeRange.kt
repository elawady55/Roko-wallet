package com.ivy.ui.period

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import com.ivy.base.time.TimeProvider
import com.ivy.data.model.IntervalType
import com.ivy.domain.model.incrementDate
import java.time.Instant

/** "The last [periodN] [periodType]s", ending now. */
@Suppress("DataClassFunctions")
@Immutable
data class LastNTimeRange(
    val periodN: Int,
    val periodType: IntervalType,
) {
    fun fromDate(timeProvider: TimeProvider): Instant =
        periodType.incrementDate(date = timeProvider.utcNow(), intervalN = -periodN.toLong())

    @Composable
    fun forDisplay(): String = "$periodN ${periodType.forDisplay(periodN)}"
}
