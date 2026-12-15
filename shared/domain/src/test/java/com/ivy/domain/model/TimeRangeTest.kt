package com.ivy.domain.model

import com.ivy.base.time.INSTANT_MAX_SAFE
import com.ivy.base.time.INSTANT_MIN_SAFE
import com.ivy.base.time.TimeProvider
import com.ivy.data.model.IntervalType
import com.ivy.domain.TestData
import io.kotest.matchers.shouldBe
import org.junit.Test
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.temporal.ChronoUnit

class TimeRangeTest {
    private val now = TestData.Now
    private val timeProvider = object : TimeProvider {
        override fun getZoneId(): ZoneId = ZoneOffset.UTC
        override fun utcNow(): Instant = now
        override fun localNow(): LocalDateTime = LocalDateTime.ofInstant(now, ZoneOffset.UTC)
        override fun localDateNow(): LocalDate = localNow().toLocalDate()
        override fun localTimeNow(): LocalTime = localNow().toLocalTime()
    }

    @Test
    fun `open ends fall back to the safe min and max`() {
        // Given
        val range = FromToTimeRange(from = null, to = null)

        // When / Then
        range.from() shouldBe INSTANT_MIN_SAFE
        range.to() shouldBe INSTANT_MAX_SAFE
        range.toCloseTimeRange().from shouldBe INSTANT_MIN_SAFE
        range.toCloseTimeRange().to shouldBe INSTANT_MAX_SAFE
    }

    @Test
    fun `includes is exclusive at both ends`() {
        // Given
        val range = FromToTimeRange(from = now.minusSeconds(10), to = now.plusSeconds(10))

        // When / Then
        range.includes(now) shouldBe true
        range.includes(now.minusSeconds(10)) shouldBe false
        range.includes(now.plusSeconds(10)) shouldBe false
    }

    @Test
    fun `upcoming and overdue bounds use now only when it is inside the range`() {
        // Given
        val current = FromToTimeRange(from = now.minusSeconds(10), to = now.plusSeconds(10))
        val past = FromToTimeRange(from = now.minusSeconds(100), to = now.minusSeconds(50))

        // When / Then
        current.upcomingFrom(timeProvider) shouldBe now
        current.overdueTo(timeProvider) shouldBe now
        past.upcomingFrom(timeProvider) shouldBe past.from
        past.overdueTo(timeProvider) shouldBe past.to
    }

    @Test
    fun `unsettled transactions are upcoming after today and overdue before it`() {
        // Given
        val account = TestData.account()
        val tomorrow = TestData.expense(1.0, account, time = now.plus(1, ChronoUnit.DAYS), settled = false)
        val yesterday = TestData.expense(1.0, account, time = now.minus(1, ChronoUnit.DAYS), settled = false)
        val settled = TestData.expense(1.0, account, time = now.plus(1, ChronoUnit.DAYS), settled = true)
        val all = listOf(tomorrow, yesterday, settled)

        // When / Then
        all.filterUpcoming(timeProvider) shouldBe listOf(tomorrow)
        all.filterOverdue(timeProvider) shouldBe listOf(yesterday)
    }

    @Test
    fun `upcoming and overdue are split at the start of the user's local day`() {
        // Given: UTC+3, it is 01:30 on June 16 locally (22:30 UTC on June 15)
        val nowUtc = Instant.parse("2024-06-15T22:30:00Z")
        val zone = ZoneOffset.ofHours(3)
        val plusThree = object : TimeProvider {
            override fun getZoneId(): ZoneId = zone
            override fun utcNow(): Instant = nowUtc
            override fun localNow(): LocalDateTime = LocalDateTime.ofInstant(nowUtc, zone)
            override fun localDateNow(): LocalDate = localNow().toLocalDate()
            override fun localTimeNow(): LocalTime = localNow().toLocalTime()
        }
        val account = TestData.account()
        // 23:00 on June 15 locally: yesterday
        val yesterdayLocal = TestData.expense(
            1.0,
            account,
            time = Instant.parse("2024-06-15T20:00:00Z"),
            settled = false
        )
        // 01:00 on June 16 locally: today
        val todayLocal = TestData.expense(1.0, account, time = Instant.parse("2024-06-15T22:00:00Z"), settled = false)
        val all = listOf(yesterdayLocal, todayLocal)

        // When / Then
        all.filterOverdue(plusThree) shouldBe listOf(yesterdayLocal)
        all.filterUpcoming(plusThree) shouldBe listOf(todayLocal)
    }

    @Test
    fun `incrementDate moves by days, weeks, months and years`() {
        // Given
        val date = Instant.parse("2024-01-31T10:00:00Z")

        // When / Then
        IntervalType.DAY.incrementDate(date, 2) shouldBe Instant.parse("2024-02-02T10:00:00Z")
        IntervalType.WEEK.incrementDate(date, 1) shouldBe Instant.parse("2024-02-07T10:00:00Z")
        IntervalType.MONTH.incrementDate(date, 1) shouldBe Instant.parse("2024-02-29T10:00:00Z")
        IntervalType.YEAR.incrementDate(date, -1) shouldBe Instant.parse("2023-01-31T10:00:00Z")
    }
}
