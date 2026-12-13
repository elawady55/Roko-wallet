package com.ivy.data.db.dao.fake

import com.ivy.data.datastore.SettingsStore
import com.ivy.data.datastore.StoredSettings
import org.jetbrains.annotations.VisibleForTesting

@VisibleForTesting
class FakeSettingsStore(
    private var settings: StoredSettings? = null,
) : SettingsStore {
    override suspend fun read(): StoredSettings? = settings

    override suspend fun write(settings: StoredSettings) {
        this.settings = settings
    }

    override suspend fun clear() {
        settings = null
    }
}
