package com.ivy.ui.period

import com.ivy.base.time.TimeProvider
import com.ivy.base.time.impl.StandardTimeConverter
import io.kotest.matchers.shouldBe
import org.junit.Test
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset

class TimePeriodTest {
    private fun timeProvider(today: LocalDate) = object : TimeProvider {
        override fun getZoneId(): ZoneId = ZoneOffset.UTC
        override fun utcNow(): Instant = today.atTime(12, 0).toInstant(ZoneOffset.UTC)
        override fun localNow(): LocalDateTime = today.atTime(12, 0)
        override fun localDateNow(): LocalDate = today
        override fun localTimeNow(): LocalTime = LocalTime.NOON
    }

    private fun utc(dateTime: LocalDateTime): Instant = dateTime.toInstant(ZoneOffset.UTC)

    @Test
    fun `current month before the start day is the previous period`() {
        // Given
        val timeProvider = timeProvider(LocalDate.of(2024, 11, 9))

        // When
        val period = TimePeriod.currentMonth(startDayOfMonth = 10, timeProvider = timeProvider)

        // Then
        period shouldBe TimePeriod(month = Month(10), year = 2024)
    }

    @Test
    fun `current month on the start day is the new period`() {
        // Given
        val timeProvider = timeProvider(LocalDate.of(2024, 11, 10))

        // When
        val period = TimePeriod.currentMonth(startDayOfMonth = 10, timeProvider = timeProvider)

        // Then
        period shouldBe TimePeriod(month = Month(11), year = 2024)
    }

    @Test
    fun `month starting on the 1st spans the whole calendar month`() {
        // Given
        val timeProvider = timeProvider(LocalDate.of(2024, 2, 15))
        val converter = StandardTimeConverter(timeProvider)

        // When
        val range = TimePeriod(month = Month(2), year = 2024)
            .toRange(startDateOfMonth = 1, timeConverter = converter, timeProvider = timeProvider)

        // Then
        range.from shouldBe utc(LocalDate.of(2024, 2, 1).atStartOfDay())
        range.to shouldBe utc(LocalDate.of(2024, 2, 29).atTime(LocalTime.MAX))
    }

    @Test
    fun `month with a custom start day ends the day before the next start`() {
        // Given
        val timeProvider = timeProvider(LocalDate.of(2024, 10, 20))
        val converter = StandardTimeConverter(timeProvider)

        // When
        val range = TimePeriod(month = Month(10), year = 2024)
            .toRange(startDateOfMonth = 14, timeConverter = converter, timeProvider = timeProvider)

        // Then
        range.from shouldBe utc(LocalDate.of(2024, 10, 14).atStartOfDay())
        range.to shouldBe utc(LocalDate.of(2024, 11, 13).atTime(23, 59, 59))
    }
}
