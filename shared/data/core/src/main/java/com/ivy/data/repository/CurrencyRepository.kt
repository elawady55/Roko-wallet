package com.ivy.data.repository

import android.icu.util.Currency
import com.ivy.base.model.Theme
import com.ivy.data.datastore.SettingsStore
import com.ivy.data.datastore.StoredSettings
import com.ivy.data.model.primitive.AssetCode
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CurrencyRepository @Inject constructor(
    private val settingsStore: SettingsStore,
) {
    companion object {
        const val FALLBACK_DEFAULT_CURRENCY = "USD"
    }

    suspend fun getBaseCurrency(): AssetCode {
        val currencyCode = settingsStore.read()?.currency
            ?: getDefaultFIATCurrency()?.currencyCode
        return currencyCode?.let(AssetCode::from)?.getOrNull()
            ?: AssetCode.unsafe(FALLBACK_DEFAULT_CURRENCY)
    }

    private fun getDefaultFIATCurrency(): Currency? {
        return Currency.getInstance(Locale.getDefault())
    }

    suspend fun setBaseBaseCurrency(newCurrency: AssetCode) {
        val current = settingsStore.read() ?: StoredSettings(
            theme = Theme.AUTO,
            currency = FALLBACK_DEFAULT_CURRENCY,
            bufferAmount = 0.0,
            name = "",
        )
        settingsStore.write(current.copy(currency = newCurrency.code))
    }
}
