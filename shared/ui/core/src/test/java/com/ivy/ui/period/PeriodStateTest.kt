package com.ivy.ui.period

import com.ivy.base.time.TimeProvider
import com.ivy.data.datastore.AppPrefKeys
import com.ivy.data.datastore.AppPreferences
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset

class PeriodStateTest {
    private fun timeProvider(today: LocalDate) = object : TimeProvider {
        override fun getZoneId(): ZoneId = ZoneOffset.UTC
        override fun utcNow(): Instant = today.atTime(12, 0).toInstant(ZoneOffset.UTC)
        override fun localNow(): LocalDateTime = today.atTime(12, 0)
        override fun localDateNow(): LocalDate = today
        override fun localTimeNow(): LocalTime = LocalTime.NOON
    }

    @Test
    fun `the selected period is initialized once unless forced`() {
        // Given
        val state = PeriodState(timeProvider(LocalDate.of(2024, 11, 9)))

        // When
        val first = state.initSelectedPeriod(startDayOfMonth = 1)
        state.updateSelectedPeriod(TimePeriod(month = Month(3), year = 2024))
        val second = state.initSelectedPeriod(startDayOfMonth = 1)
        val forced = state.initSelectedPeriod(startDayOfMonth = 10, forceReinitialize = true)

        // Then
        first shouldBe TimePeriod(month = Month(11), year = 2024)
        second shouldBe TimePeriod(month = Month(3), year = 2024)
        forced shouldBe TimePeriod(month = Month(10), year = 2024)
    }

    @Test
    fun `the start day of the month is loaded from preferences`() = runTest {
        // Given
        val state = PeriodState(timeProvider(LocalDate.of(2024, 11, 9)))
        val preferences = mockk<AppPreferences> {
            coEvery { get(AppPrefKeys.START_DAY_OF_MONTH, 1) } returns 15
        }

        // When
        val day = state.loadStartDayOfMonth(preferences)

        // Then
        day shouldBe 15
        state.startDayOfMonth shouldBe 15
    }

    @Test
    fun `moving a month crosses year boundaries and selects the new period`() {
        // Given
        val timeProvider = timeProvider(LocalDate.of(2024, 6, 15))
        val state = PeriodState(timeProvider)

        // When
        val next = Month(12).incrementMonthPeriod(state, increment = 1, year = 2024, timeProvider = timeProvider)
        val previous = Month(1).incrementMonthPeriod(state, increment = -1, year = 2024, timeProvider = timeProvider)

        // Then
        next shouldBe TimePeriod(month = Month(1), year = 2025)
        previous shouldBe TimePeriod(month = Month(12), year = 2023)
        state.selectedPeriod shouldBe previous
    }

    @Test
    fun `there are twelve months and invalid ones are rejected`() {
        // Given / When / Then
        Month.monthsList().map { it.monthValue } shouldBe (1..12).toList()
        Month.fromMonthValue(5) shouldBe Month(5)
        runCatching { Month.fromMonthValue(13) }.isFailure shouldBe true
    }
}
