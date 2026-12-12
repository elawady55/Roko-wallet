package com.ivy.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.ivy.base.model.Theme
import javax.inject.Inject
import javax.inject.Singleton

/** The theme the app is shown in. Loaded from settings at start and changed by the theme toggles. */
@Singleton
class AppThemeState @Inject constructor() {
    var theme: Theme by mutableStateOf(Theme.LIGHT)
        private set

    fun switchTheme(theme: Theme) {
        this.theme = theme
    }
}
