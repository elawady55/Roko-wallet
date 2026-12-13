package com.ivy.data.datastore

import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.ivy.base.model.Theme
import com.ivy.base.threading.DispatchersProvider
import com.ivy.data.db.LegacySettingsTable
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/** The settings the user picked, as stored. */
data class StoredSettings(
    val theme: Theme,
    val currency: String,
    val bufferAmount: Double,
    val name: String,
)

interface SettingsStore {
    /** Returns null when no settings have been saved yet. */
    suspend fun read(): StoredSettings?

    suspend fun write(settings: StoredSettings)

    suspend fun clear()
}

/**
 * Keeps the settings in DataStore. They used to live in the Room `settings` table:
 * the first read copies that row here and drops the table.
 */
@Singleton
class DataStoreSettingsStore @Inject constructor(
    private val dataStore: IvyDataStore,
    private val legacySettingsTable: LegacySettingsTable,
    private val dispatchers: DispatchersProvider,
) : SettingsStore {
    private val legacyMutex = Mutex()

    @Volatile
    private var legacyTableMigrated = false

    override suspend fun read(): StoredSettings? {
        migrateLegacyTable()
        val prefs = dataStore.data.first()
        val currency = prefs[Keys.Currency] ?: return null
        return StoredSettings(
            theme = prefs[Keys.Theme]?.let(Theme::fromName) ?: Theme.AUTO,
            currency = currency,
            bufferAmount = prefs[Keys.BufferAmount] ?: 0.0,
            name = prefs[Keys.Name] ?: "",
        )
    }

    override suspend fun write(settings: StoredSettings) {
        migrateLegacyTable()
        dataStore.edit { it.put(settings) }
    }

    override suspend fun clear() {
        migrateLegacyTable()
        dataStore.edit {
            it.remove(Keys.Theme)
            it.remove(Keys.Currency)
            it.remove(Keys.BufferAmount)
            it.remove(Keys.Name)
        }
    }

    private suspend fun migrateLegacyTable() {
        if (legacyTableMigrated) return
        legacyMutex.withLock {
            if (legacyTableMigrated) return
            withContext(dispatchers.io) {
                if (dataStore.data.first()[Keys.LegacyTableMigrated] != true) {
                    val legacy = legacySettingsTable.read()
                    dataStore.edit {
                        if (legacy != null && it[Keys.Currency] == null) it.put(legacy)
                        it[Keys.LegacyTableMigrated] = true
                    }
                }
                legacySettingsTable.drop()
            }
            legacyTableMigrated = true
        }
    }

    private fun MutablePreferences.put(settings: StoredSettings) {
        this[Keys.Theme] = settings.theme.name
        this[Keys.Currency] = settings.currency
        this[Keys.BufferAmount] = settings.bufferAmount
        this[Keys.Name] = settings.name
    }

    private object Keys {
        val Theme: Preferences.Key<String> = stringPreferencesKey("settings_theme")
        val Currency: Preferences.Key<String> = stringPreferencesKey("settings_currency")
        val BufferAmount: Preferences.Key<Double> = doublePreferencesKey("settings_buffer_amount")
        val Name: Preferences.Key<String> = stringPreferencesKey("settings_name")
        val LegacyTableMigrated: Preferences.Key<Boolean> =
            booleanPreferencesKey("settings_legacy_table_migrated")
    }
}
