package com.ivy.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.kotest.matchers.shouldBe
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

@RunWith(AndroidJUnit4::class)
class LegacySharedPrefsMigrationTest {
    private lateinit var context: Context
    private lateinit var scope: CoroutineScope
    private lateinit var file: File

    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        scope = CoroutineScope(Dispatchers.IO + SupervisorJob())
        file = File(context.filesDir, "datastore/legacy_migration_test.preferences_pb")
        file.delete()
        context.getSharedPreferences(LEGACY_SHARED_PREFS_NAME, Context.MODE_PRIVATE)
            .edit().clear().commit()
    }

    @After
    fun tearDown() {
        scope.cancel()
        file.delete()
        context.deleteSharedPreferences(LEGACY_SHARED_PREFS_NAME)
    }

    @Test
    fun `old SharedPreferences values are readable after migration`() = runBlocking {
        // given
        context.getSharedPreferences(LEGACY_SHARED_PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putBoolean("lock_app", true)
            .putInt("start_date_of_month", 10)
            .putString("last_selected_account_id", "acc-id")
            .putBoolean("rate_us_cj_dismissed", true)
            .commit()
        val dataStore = PreferenceDataStoreFactory.create(
            migrations = listOf(legacySharedPrefsMigration(context)),
            scope = scope,
            produceFile = { file }
        )
        val preferences = AppPreferences(dataStore)

        // when
        val appLock = preferences.get(AppPrefKeys.APP_LOCK_ENABLED, false)
        val startDay = preferences.get(AppPrefKeys.START_DAY_OF_MONTH, 1)
        val lastAccount = preferences.get(AppPrefKeys.LAST_SELECTED_ACCOUNT_ID)
        val cardDismissed = preferences.get(
            AppPrefKeys.customerJourneyCardDismissed("rate_us"),
            false
        )

        // then
        appLock shouldBe true
        startDay shouldBe 10
        lastAccount shouldBe "acc-id"
        cardDismissed shouldBe true
    }
}
