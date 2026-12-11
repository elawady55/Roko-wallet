package com.ivy.wallet.domain.action.global

import arrow.core.Either
import arrow.core.left
import arrow.core.right
import com.ivy.data.datastore.AppPrefKeys
import com.ivy.data.datastore.AppPreferences
import com.ivy.legacy.state.PeriodState
import javax.inject.Inject

class UpdateStartDayOfMonthAct @Inject constructor(
    private val appPreferences: AppPreferences,
    private val periodState: PeriodState
) {
    suspend operator fun invoke(startDay: Int): Either<String, Int> {
        if (startDay !in 1..MAX_START_DAY) {
            return "Invalid start day $startDay. Start date must be between 1 and 31.".left()
        }
        appPreferences.set(AppPrefKeys.START_DAY_OF_MONTH, startDay)
        periodState.setStartDayOfMonth(startDay)
        periodState.initSelectedPeriod(startDayOfMonth = startDay, forceReinitialize = true)
        return startDay.right()
    }

    private companion object {
        const val MAX_START_DAY = 31
    }
}
