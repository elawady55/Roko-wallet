package com.ivy.legacy.data.model

import com.ivy.base.time.TimeProvider
import com.ivy.base.time.utcDateNow
import com.ivy.ui.period.FromToTimeRange
import com.ivy.wallet.domain.pure.data.ClosedTimeRange
import java.time.ZoneOffset

fun Iterable<com.ivy.data.model.Transaction>.filterUpcoming(
    timeProvider: TimeProvider
): List<com.ivy.data.model.Transaction> {
    val todayStartOfDayUTC = timeProvider.utcDateNow().atStartOfDay().toInstant(ZoneOffset.UTC)

    return filter {
        // make sure that it's in the future
        !it.settled && it.time.isAfter(todayStartOfDayUTC)
    }
}

fun Iterable<com.ivy.data.model.Transaction>.filterOverdue(
    timeProvider: TimeProvider
): List<com.ivy.data.model.Transaction> {
    val todayStartOfDayUTC = timeProvider.utcDateNow().atStartOfDay().toInstant(ZoneOffset.UTC)

    return filter {
        // make sure that it's in the past
        !it.settled && it.time.isBefore(todayStartOfDayUTC)
    }
}

fun FromToTimeRange.toCloseTimeRange(): ClosedTimeRange = ClosedTimeRange(from = from(), to = to())

fun FromToTimeRange.toUTCCloseTimeRange(): ClosedTimeRange = ClosedTimeRange(from = from(), to = to())
