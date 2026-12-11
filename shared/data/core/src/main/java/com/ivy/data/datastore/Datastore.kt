package com.ivy.data.datastore

import androidx.datastore.core.DataMigration
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.SharedPreferencesMigration
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

typealias IvyDataStore = DataStore<Preferences>

/** The SharedPreferences file that held the app preferences before [AppPreferences]. */
internal const val LegacySharedPrefsName = "ivy_wallet_prefs"

/** Copies every value of the old SharedPreferences file, keeping its key names. */
internal fun legacySharedPrefsMigration(context: Context): DataMigration<Preferences> =
    SharedPreferencesMigration(context, LegacySharedPrefsName)

val Context.dataStore: IvyDataStore by preferencesDataStore(
    name = "ivy_wallet_datastore_v1",
    produceMigrations = { context -> listOf(legacySharedPrefsMigration(context)) }
)

@Composable
fun datastore(): IvyDataStore {
    return LocalContext.current.dataStore
}
