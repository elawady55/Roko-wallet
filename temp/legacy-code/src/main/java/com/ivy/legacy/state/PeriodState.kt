package com.ivy.legacy.state

import androidx.compose.runtime.staticCompositionLocalOf
import com.ivy.base.time.TimeProvider
import com.ivy.base.time.impl.DeviceTimeProvider
import com.ivy.data.datastore.AppPrefKeys
import com.ivy.data.datastore.AppPreferences
import com.ivy.legacy.data.model.TimePeriod
import javax.inject.Inject
import javax.inject.Singleton

/**
 * The start day of the month (a user setting) and the period selected in Home, Transactions,
 * the pie chart and Balance, shared across those screens for the app's lifetime.
 */
@Singleton
class PeriodState @Inject constructor(
    private val timeProvider: TimeProvider
) {
    var startDayOfMonth: Int = 1
        private set

    var selectedPeriod: TimePeriod = TimePeriod.currentMonth(
        startDayOfMonth = startDayOfMonth,
        timeProvider = timeProvider
    )
        private set

    private var selectedPeriodInitialized = false

    /** Loads the saved start day of the month into memory and returns it. */
    suspend fun loadStartDayOfMonth(preferences: AppPreferences): Int {
        startDayOfMonth = preferences.get(AppPrefKeys.START_DAY_OF_MONTH, 1)
        return startDayOfMonth
    }

    fun setStartDayOfMonth(day: Int) {
        startDayOfMonth = day
    }

    fun initSelectedPeriod(
        startDayOfMonth: Int,
        forceReinitialize: Boolean = false
    ): TimePeriod {
        if (!selectedPeriodInitialized || forceReinitialize) {
            selectedPeriod = TimePeriod.currentMonth(
                startDayOfMonth = startDayOfMonth,
                timeProvider = timeProvider
            )
            selectedPeriodInitialized = true
        }
        return selectedPeriod
    }

    fun updateSelectedPeriod(period: TimePeriod) {
        selectedPeriod = period
    }
}

val LocalPeriodState = staticCompositionLocalOf { PeriodState(DeviceTimeProvider()) }
