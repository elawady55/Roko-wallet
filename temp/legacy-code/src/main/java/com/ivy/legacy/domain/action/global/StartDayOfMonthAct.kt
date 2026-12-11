package com.ivy.wallet.domain.action.global

import com.ivy.data.datastore.AppPreferences
import com.ivy.legacy.state.PeriodState
import javax.inject.Inject

class StartDayOfMonthAct @Inject constructor(
    private val appPreferences: AppPreferences,
    private val periodState: PeriodState
) {
    suspend operator fun invoke(): Int = periodState.loadStartDayOfMonth(appPreferences)
}
