package com.ivy.data.repository

import com.ivy.base.model.Theme
import com.ivy.base.threading.DispatchersProvider
import com.ivy.data.db.dao.read.SettingsDao
import com.ivy.data.db.dao.write.WriteSettingsDao
import com.ivy.data.db.entity.SettingsEntity
import com.ivy.data.model.Settings
import com.ivy.data.model.primitive.AssetCode
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepository @Inject constructor(
    private val settingsDao: SettingsDao,
    private val writeSettingsDao: WriteSettingsDao,
    private val currencyRepository: CurrencyRepository,
    private val dispatchersProvider: DispatchersProvider,
) {
    /** Returns the stored settings, or defaults when nothing is stored yet. */
    suspend fun getSettings(): Settings = withContext(dispatchersProvider.io) {
        val entity = settingsDao.findFirstOrNull()
        Settings(
            theme = entity?.theme ?: Theme.AUTO,
            baseCurrency = entity?.currency?.let(AssetCode::from)?.getOrNull()
                ?: currencyRepository.getBaseCurrency(),
            bufferAmount = entity?.bufferAmount ?: 0.0,
            name = entity?.name ?: "",
        )
    }

    /** Saves [settings] into the existing settings row (or creates it). */
    suspend fun save(settings: Settings) {
        withContext(dispatchersProvider.io) {
            val current = settingsDao.findFirstOrNull()
            val updated = current?.copy(
                theme = settings.theme,
                currency = settings.baseCurrency.code,
                bufferAmount = settings.bufferAmount,
                name = settings.name,
            ) ?: SettingsEntity(
                theme = settings.theme,
                currency = settings.baseCurrency.code,
                bufferAmount = settings.bufferAmount,
                name = settings.name,
            )
            writeSettingsDao.save(updated)
        }
    }

    /** Creates the settings row only when none exists yet. */
    suspend fun initialize(settings: Settings) {
        withContext(dispatchersProvider.io) {
            if (settingsDao.findFirstOrNull() == null) save(settings)
        }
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
