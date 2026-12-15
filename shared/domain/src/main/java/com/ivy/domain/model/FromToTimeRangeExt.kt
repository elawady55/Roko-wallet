package com.ivy.domain.model

import com.ivy.base.time.TimeProvider
import com.ivy.domain.pure.data.ClosedTimeRange
import java.time.Instant

fun Iterable<com.ivy.data.model.Transaction>.filterUpcoming(
    timeProvider: TimeProvider
): List<com.ivy.data.model.Transaction> {
    val todayStartOfDayUTC = startOfLocalToday(timeProvider)

    return filter {
        // make sure that it's in the future
        !it.settled && it.time.isAfter(todayStartOfDayUTC)
    }
}

fun Iterable<com.ivy.data.model.Transaction>.filterOverdue(
    timeProvider: TimeProvider
): List<com.ivy.data.model.Transaction> {
    val todayStartOfDayUTC = startOfLocalToday(timeProvider)

    return filter {
        // make sure that it's in the past
        !it.settled && it.time.isBefore(todayStartOfDayUTC)
    }
}

fun FromToTimeRange.toCloseTimeRange(): ClosedTimeRange = ClosedTimeRange(from = from(), to = to())

fun FromToTimeRange.toUTCCloseTimeRange(): ClosedTimeRange = ClosedTimeRange(from = from(), to = to())

/** The start of the user's current day (local time zone), as an instant. */
private fun startOfLocalToday(timeProvider: TimeProvider): Instant =
    timeProvider.localDateNow().atStartOfDay(timeProvider.getZoneId()).toInstant()
