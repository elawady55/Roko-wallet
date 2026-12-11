package com.ivy.legacy.state

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import com.ivy.legacy.data.model.MainTab
import javax.inject.Inject
import javax.inject.Singleton

/** The selected tab of the main screen (Home or Accounts). */
@Singleton
class MainTabState @Inject constructor() {
    var mainTab by mutableStateOf(MainTab.HOME)
        private set

    fun selectMainTab(tab: MainTab) {
        mainTab = tab
    }
}

val LocalMainTabState = staticCompositionLocalOf { MainTabState() }
