package com.ivy.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.ivy.base.TestDispatchersProvider
import com.ivy.base.model.Theme
import com.ivy.data.db.IvyRoomDatabase
import com.ivy.data.db.LegacySettingsTable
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
import java.util.UUID

@RunWith(AndroidJUnit4::class)
class DataStoreSettingsStoreTest {
    private lateinit var db: IvyRoomDatabase
    private lateinit var dataStoreFile: File
    private lateinit var dataStoreScope: CoroutineScope
    private lateinit var dataStore: IvyDataStore

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, IvyRoomDatabase::class.java).build()
        dataStoreFile = File(context.cacheDir, "settings-test-${UUID.randomUUID()}.preferences_pb")
        dataStoreScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
        dataStore = PreferenceDataStoreFactory.create(scope = dataStoreScope) { dataStoreFile }
    }

    @After
    fun tearDown() {
        db.close()
        dataStoreScope.cancel()
        dataStoreFile.delete()
    }

    private fun newStore(): DataStoreSettingsStore = DataStoreSettingsStore(
        dataStore = dataStore,
        legacySettingsTable = LegacySettingsTable(db),
        dispatchers = TestDispatchersProvider,
    )

    /** The `settings` table as Room created it before version 131. */
    private fun createLegacyTable(vararg rows: String) {
        db.openHelper.writableDatabase.apply {
            execSQL(
                "CREATE TABLE settings (theme TEXT NOT NULL, currency TEXT NOT NULL, " +
                    "bufferAmount REAL NOT NULL, name TEXT NOT NULL, isSynced INTEGER NOT NULL, " +
                    "isDeleted INTEGER NOT NULL, id TEXT NOT NULL, PRIMARY KEY(id))"
            )
            rows.forEach { execSQL("INSERT INTO settings VALUES ($it)") }
        }
    }

    private fun legacyTableExists(): Boolean = db.openHelper.writableDatabase
        .query("SELECT name FROM sqlite_master WHERE type = 'table' AND name = 'settings'")
        .use { it.moveToFirst() }

    @Test
    fun copiesTheLegacySettingsRowAndDropsTheTable() = runBlocking<Unit> {
        // given
        createLegacyTable("'AMOLED_DARK', 'EUR', 250.5, 'Ivy', 0, 0, 'a'")

        // when
        val settings = newStore().read()

        // then
        settings shouldBe StoredSettings(
            theme = Theme.DARK,
            currency = "EUR",
            bufferAmount = 250.5,
            name = "Ivy",
        )
        legacyTableExists() shouldBe false
    }

    @Test
    fun returnsNullWhenThereIsNoLegacyTable() = runBlocking<Unit> {
        // when
        val settings = newStore().read()

        // then
        settings shouldBe null
    }

    @Test
    fun returnsNullWhenTheLegacyTableIsEmpty() = runBlocking<Unit> {
        // given
        createLegacyTable()

        // when
        val settings = newStore().read()

        // then
        settings shouldBe null
        legacyTableExists() shouldBe false
    }

    @Test
    fun keepsSettingsAcrossStoreInstances() = runBlocking<Unit> {
        // given
        val settings = StoredSettings(
            theme = Theme.LIGHT,
            currency = "BGN",
            bufferAmount = 0.0,
            name = "",
        )
        newStore().write(settings)

        // when
        val read = newStore().read()

        // then
        read shouldBe settings
    }

    @Test
    fun clearRemovesTheSettings() = runBlocking<Unit> {
        // given
        val store = newStore()
        store.write(StoredSettings(Theme.AUTO, "USD", 0.0, ""))

        // when
        store.clear()

        // then
        store.read() shouldBe null
    }
}
