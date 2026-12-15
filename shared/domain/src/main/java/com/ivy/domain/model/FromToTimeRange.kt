package com.ivy.domain.model

import androidx.compose.runtime.Immutable
import com.ivy.base.time.INSTANT_MAX_SAFE
import com.ivy.base.time.INSTANT_MIN_SAFE
import com.ivy.base.time.TimeProvider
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
}
