package com.ivy.wallet.domain.action.viewmodel.home

import com.ivy.data.datastore.AppPrefKeys
import com.ivy.data.datastore.AppPreferences
import javax.inject.Inject

class ShouldHideBalanceAct @Inject constructor(
    private val appPreferences: AppPreferences
) {
    suspend operator fun invoke(): Boolean =
        appPreferences.get(AppPrefKeys.HIDE_CURRENT_BALANCE, false)
}
