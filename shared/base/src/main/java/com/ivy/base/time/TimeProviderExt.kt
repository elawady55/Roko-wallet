package com.ivy.base.time

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneOffset

/** The current date and time in UTC, according to this [TimeProvider]. */
fun TimeProvider.utcDateTimeNow(): LocalDateTime =
    utcNow().atZone(ZoneOffset.UTC).toLocalDateTime()

/** The current date in UTC, which can differ from [TimeProvider.localDateNow]. */
fun TimeProvider.utcDateNow(): LocalDate = utcDateTimeNow().toLocalDate()
