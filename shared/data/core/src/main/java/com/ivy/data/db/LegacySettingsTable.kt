package com.ivy.data.db

import android.database.sqlite.SQLiteException
import com.ivy.base.model.Theme
import com.ivy.data.datastore.StoredSettings
import javax.inject.Inject

/**
 * The Room `settings` table that held the settings before DataStore.
 * Databases migrated to version 131 still have it until [com.ivy.data.datastore.DataStoreSettingsStore] copies it.
 */
class LegacySettingsTable @Inject constructor(
    private val db: IvyRoomDatabase,
) {
    /** Returns the first settings row, or null when the table is empty or gone. Blocking. */
    fun read(): StoredSettings? = try {
        db.openHelper.writableDatabase
            .query("SELECT theme, currency, bufferAmount, name FROM settings LIMIT 1")
            .use { cursor ->
                if (!cursor.moveToFirst()) return@use null
                StoredSettings(
                    theme = cursor.getString(cursor.getColumnIndexOrThrow("theme"))?.let(Theme::fromName) ?: Theme.AUTO,
                    currency = cursor.getString(cursor.getColumnIndexOrThrow("currency")),
                    bufferAmount = cursor.getDouble(cursor.getColumnIndexOrThrow("bufferAmount")),
                    name = cursor.getString(cursor.getColumnIndexOrThrow("name")) ?: "",
                )
            }
    } catch (_: SQLiteException) {
        null
    }

    /** Blocking. */
    fun drop() {
        db.openHelper.writableDatabase.execSQL("DROP TABLE IF EXISTS settings")
    }
}
