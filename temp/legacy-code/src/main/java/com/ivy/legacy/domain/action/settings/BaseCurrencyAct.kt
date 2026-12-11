package com.ivy.wallet.domain.action.settings

import com.ivy.data.db.dao.read.SettingsDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class BaseCurrencyAct @Inject constructor(
    private val settingsDao: SettingsDao
) {
    suspend operator fun invoke(): String = withContext(Dispatchers.IO) {
        settingsDao.findFirst().currency
    }
}
