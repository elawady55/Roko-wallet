package com.ivy.data.repository

import com.ivy.base.model.Theme
import com.ivy.data.datastore.StoredSettings
import com.ivy.data.db.dao.fake.FakeSettingsStore
import com.ivy.data.model.Settings
import com.ivy.data.model.primitive.AssetCode
import io.kotest.matchers.shouldBe
import kotlinx.coroutines.test.runTest
import org.junit.Test

class SettingsRepositoryTest {
    private val stored = StoredSettings(
        theme = Theme.DARK,
        currency = "EUR",
        bufferAmount = 10.0,
        name = "Ivy",
    )

    private fun newRepository(store: FakeSettingsStore) = SettingsRepository(
        settingsStore = store,
        currencyRepository = CurrencyRepository(settingsStore = store),
    )

    @Test
    fun `getSettings maps the stored settings`() = runTest {
        // given
        val repository = newRepository(FakeSettingsStore(stored))

        // when
        val settings = repository.getSettings()

        // then
        settings shouldBe Settings(
            theme = Theme.DARK,
            baseCurrency = AssetCode.unsafe("EUR"),
            bufferAmount = 10.0,
            name = "Ivy",
        )
    }

    @Test
    fun `initialize does not overwrite stored settings`() = runTest {
        // given
        val store = FakeSettingsStore(stored)
        val repository = newRepository(store)

        // when
        repository.initialize(
            Settings(
                theme = Theme.LIGHT,
                baseCurrency = AssetCode.unsafe("USD"),
                bufferAmount = 0.0,
                name = "",
            )
        )

        // then
        store.read() shouldBe stored
    }

    @Test
    fun `initialize saves settings when none are stored`() = runTest {
        // given
        val store = FakeSettingsStore()
        val repository = newRepository(store)

        // when
        repository.initialize(
            Settings(
                theme = Theme.LIGHT,
                baseCurrency = AssetCode.unsafe("USD"),
                bufferAmount = 1000.0,
                name = "",
            )
        )

        // then
        store.read() shouldBe StoredSettings(
            theme = Theme.LIGHT,
            currency = "USD",
            bufferAmount = 1000.0,
            name = "",
        )
    }

    @Test
    fun `stored theme is null when nothing is stored`() = runTest {
        // given
        val repository = newRepository(FakeSettingsStore())

        // when
        val theme = repository.getStoredTheme()

        // then
        theme shouldBe null
    }

    @Test
    fun `setting the base currency keeps the other settings`() = runTest {
        // given
        val store = FakeSettingsStore(stored)

        // when
        CurrencyRepository(settingsStore = store).setBaseBaseCurrency(AssetCode.unsafe("BGN"))

        // then
        store.read() shouldBe stored.copy(currency = "BGN")
    }
}
