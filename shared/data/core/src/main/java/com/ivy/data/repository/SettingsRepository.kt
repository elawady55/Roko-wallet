package com.ivy.data.repository

import com.ivy.base.model.Theme
import com.ivy.data.datastore.SettingsStore
import com.ivy.data.datastore.StoredSettings
import com.ivy.data.model.Settings
import com.ivy.data.model.primitive.AssetCode
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepository @Inject constructor(
    private val settingsStore: SettingsStore,
    private val currencyRepository: CurrencyRepository,
) {
    /** Returns the stored settings, or defaults when nothing is stored yet. */
    suspend fun getSettings(): Settings {
        val stored = settingsStore.read()
        return Settings(
            theme = stored?.theme ?: Theme.AUTO,
            baseCurrency = stored?.currency?.let(AssetCode::from)?.getOrNull()
                ?: currencyRepository.getBaseCurrency(),
            bufferAmount = stored?.bufferAmount ?: 0.0,
            name = stored?.name ?: "",
        )
    }

    /** Returns the stored theme, or null when no settings are stored yet. */
    suspend fun getStoredTheme(): Theme? = settingsStore.read()?.theme

    suspend fun save(settings: Settings) {
        settingsStore.write(
            StoredSettings(
                theme = settings.theme,
                currency = settings.baseCurrency.code,
                bufferAmount = settings.bufferAmount,
                name = settings.name,
            )
        )
    }

    /** Saves [settings] only when none are stored yet. */
    suspend fun initialize(settings: Settings) {
        if (settingsStore.read() == null) save(settings)
    }

    suspend fun switchToNextTheme(): Theme {
        val settings = getSettings()
        val next = when (settings.theme) {
            Theme.LIGHT -> Theme.DARK
            Theme.DARK -> Theme.AUTO
            Theme.AUTO -> Theme.LIGHT
        }
        save(settings.copy(theme = next))
        return next
    }
}
