package com.ivy.data.datastore

import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * App preferences stored in [IvyDataStore].
 *
 * They used to live in the "ivy_wallet_prefs" SharedPreferences file;
 * [legacySharedPrefsMigration] moves them over on first access, under the same key names.
 */
@Singleton
class AppPreferences @Inject constructor(
    private val dataStore: IvyDataStore
) {
    suspend fun <T> get(key: Preferences.Key<T>, default: T): T =
        dataStore.data.first()[key] ?: default

    suspend fun <T> get(key: Preferences.Key<T>): T? = dataStore.data.first()[key]

    fun <T> observe(key: Preferences.Key<T>, default: T): Flow<T> =
        dataStore.data.map { it[key] ?: default }

    suspend fun <T> set(key: Preferences.Key<T>, value: T) {
        dataStore.edit { it[key] = value }
    }

    suspend fun <T> remove(key: Preferences.Key<T>) {
        dataStore.edit { it.remove(key) }
    }

    /** Removes the app preferences (the keys that used to be in SharedPreferences). */
    suspend fun clear() {
        dataStore.edit { prefs ->
            prefs.asMap().keys
                .filter { AppPrefKeys.isAppPreference(it.name) }
                .forEach { prefs.remove(it) }
        }
    }
}

object AppPrefKeys {
    val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
    val LAST_SELECTED_ACCOUNT_ID = stringPreferencesKey("last_selected_account_id")
    val APP_LOCK_ENABLED = booleanPreferencesKey("lock_app")
    val START_DAY_OF_MONTH = intPreferencesKey("start_date_of_month")
    val SHOW_NOTIFICATIONS = booleanPreferencesKey("show_notifications")
    val HIDE_CURRENT_BALANCE = booleanPreferencesKey("hide_current_balance")
    val HIDE_INCOME = booleanPreferencesKey("hide_income")
    val TRANSFERS_AS_INCOME_EXPENSE = booleanPreferencesKey("transfers_as_inc_exp")
    val CATEGORY_SORT_ORDER = intPreferencesKey("categorySortOrder")
    val DATA_BACKUP_COMPLETED = booleanPreferencesKey("data_backup_completed")

    private const val CARD_DISMISSED_SUFFIX = "_cj_dismissed"

    fun customerJourneyCardDismissed(cardId: String): Preferences.Key<Boolean> =
        booleanPreferencesKey("$cardId$CARD_DISMISSED_SUFFIX")

    private val names = setOf(
        ONBOARDING_COMPLETED, LAST_SELECTED_ACCOUNT_ID, APP_LOCK_ENABLED, START_DAY_OF_MONTH,
        SHOW_NOTIFICATIONS, HIDE_CURRENT_BALANCE, HIDE_INCOME, TRANSFERS_AS_INCOME_EXPENSE,
        CATEGORY_SORT_ORDER, DATA_BACKUP_COMPLETED,
    ).map { it.name }.toSet()

    internal fun isAppPreference(name: String): Boolean =
        name in names || name.endsWith(CARD_DISMISSED_SUFFIX)
}
