package com.ivy.domain.model

import com.ivy.data.model.IntervalType
import java.time.Instant
import java.time.ZoneOffset
import java.time.temporal.ChronoUnit

private const val DaysInWeek = 7L

/** Moves [date] by [intervalN] intervals (negative moves back); months and years in UTC. */
fun IntervalType.incrementDate(date: Instant, intervalN: Long): Instant = when (this) {
    IntervalType.DAY -> date.plus(intervalN, ChronoUnit.DAYS)
    IntervalType.WEEK -> date.plus(intervalN * DaysInWeek, ChronoUnit.DAYS)
    IntervalType.MONTH -> date.atZone(ZoneOffset.UTC).plusMonths(intervalN).toInstant()
    IntervalType.YEAR -> date.atZone(ZoneOffset.UTC).plusYears(intervalN).toInstant()
}
