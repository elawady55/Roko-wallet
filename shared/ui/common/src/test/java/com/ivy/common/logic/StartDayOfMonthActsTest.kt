package com.ivy.common.logic

import arrow.core.Either
import com.ivy.data.datastore.AppPrefKeys
import com.ivy.data.datastore.AppPreferences
import com.ivy.ui.period.PeriodState
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.verify
import kotlinx.coroutines.test.runTest
import org.junit.Test

class StartDayOfMonthActsTest {
    private val preferences = mockk<AppPreferences> {
        coEvery { set(AppPrefKeys.START_DAY_OF_MONTH, any()) } just runs
    }
    private val periodState = mockk<PeriodState>(relaxed = true)
    private val update = UpdateStartDayOfMonthAct(preferences, periodState)

    @Test
    fun `a valid start day is saved and the period is reset`() = runTest {
        // Given / When
        val result = update(15)

        // Then
        result shouldBe Either.Right(15)
        coVerify { preferences.set(AppPrefKeys.START_DAY_OF_MONTH, 15) }
        verify {
            periodState.setStartDayOfMonth(15)
            periodState.initSelectedPeriod(startDayOfMonth = 15, forceReinitialize = true)
        }
    }

    @Test
    fun `days outside 1 to 31 are rejected and nothing is saved`() = runTest {
        // Given / When / Then
        update(0).shouldBeInstanceOf<Either.Left<String>>()
        update(32).shouldBeInstanceOf<Either.Left<String>>()
        coVerify(exactly = 0) { preferences.set(AppPrefKeys.START_DAY_OF_MONTH, any()) }
    }

    @Test
    fun `reading the start day loads it from preferences`() = runTest {
        // Given
        coEvery { periodState.loadStartDayOfMonth(preferences) } returns 10

        // When / Then
        StartDayOfMonthAct(preferences, periodState)() shouldBe 10
    }
}
