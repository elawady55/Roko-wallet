package com.ivy.data.datastore

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import io.kotest.matchers.shouldBe
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Test

class AppPreferencesTest {
    private val dataStore = InMemoryPreferencesDataStore()
    private val preferences = AppPreferences(dataStore)

    @Test
    fun `missing value returns the default`() = runTest {
        // when
        val result = preferences.get(AppPrefKeys.HIDE_INCOME, false)

        // then
        result shouldBe false
    }

    @Test
    fun `saved value is read back`() = runTest {
        // given
        preferences.set(AppPrefKeys.START_DAY_OF_MONTH, 15)

        // when
        val result = preferences.get(AppPrefKeys.START_DAY_OF_MONTH, 1)

        // then
        result shouldBe 15
    }

    @Test
    fun `clear removes app preferences and keeps other keys`() = runTest {
        // given
        val otherKey = booleanPreferencesKey("disclaimer_accepted")
        dataStore.edit { it[otherKey] = true }
        preferences.set(AppPrefKeys.APP_LOCK_ENABLED, true)
        preferences.set(AppPrefKeys.customerJourneyCardDismissed("rate_us"), true)

        // when
        preferences.clear()

        // then
        val prefs = dataStore.data.first()
        prefs[AppPrefKeys.APP_LOCK_ENABLED] shouldBe null
        prefs[AppPrefKeys.customerJourneyCardDismissed("rate_us")] shouldBe null
        prefs[otherKey] shouldBe true
    }

    @Test
    fun `key names match the old SharedPreferences keys`() {
        // then
        AppPrefKeys.START_DAY_OF_MONTH.name shouldBe "start_date_of_month"
        AppPrefKeys.APP_LOCK_ENABLED.name shouldBe "lock_app"
        AppPrefKeys.TRANSFERS_AS_INCOME_EXPENSE.name shouldBe "transfers_as_inc_exp"
        AppPrefKeys.CATEGORY_SORT_ORDER.name shouldBe "categorySortOrder"
        AppPrefKeys.customerJourneyCardDismissed("rate_us").name shouldBe "rate_us_cj_dismissed"
    }
}
