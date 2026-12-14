package com.ivy.ui.currency

import android.icu.util.Currency
import androidx.compose.runtime.Immutable
import java.util.Locale

/** A fiat currency (ISO 4217, from ICU) or one of the supported crypto assets. */
@Immutable
data class IvyCurrency(
    val code: String,
    val name: String,
    val isCrypto: Boolean
) {
    constructor(fiatCurrency: Currency) : this(
        code = fiatCurrency.currencyCode,
        name = fiatCurrency.displayName,
        isCrypto = false
    )

    companion object {
        private const val CRYPTO_DECIMAL = 18
        private const val FIAT_DECIMAL = 2

        private val CRYPTO: Set<IvyCurrency> = listOf(
            "BTC" to "Bitcoin",
            "ETH" to "Ethereum",
            "USDT" to "Tether USD",
            "BNB" to "Binance Coin",
            "ADA" to "Cardano",
            "XRP" to "Ripple",
            "DOGE" to "Dogecoin",
            "USDC" to "USD Coin",
            "DOT" to "Polkadot",
            "UNI" to "Uniswap",
            "BUSD" to "Binance USD",
            "BCH" to "Bitcoin Cash",
            "SOL" to "Solana",
            "LTC" to "Litecoin",
            "LINK" to "ChainLink Token",
            "SHIB" to "Shiba Inu coin",
            "LUNA" to "Terra",
            "AVAX" to "Avalanche",
            "MATIC" to "Polygon",
            "CRO" to "Cronos",
            "WBTC" to "Wrapped Bitcoin",
            "ALGO" to "Algorand",
            "XLM" to "Stellar",
            "MANA" to "Decentraland",
            "AXS" to "Axie Infinity",
            "DAI" to "Dai",
            "ICP" to "Internet Computer",
            "ATOM" to "Cosmos",
            "FIL" to "Filecoin",
            "ETC" to "Ethereum Classic",
            "DASH" to "Dash",
            "TRX" to "Tron",
            "TON" to "Tonchain",
        ).map { (code, name) -> IvyCurrency(code = code, name = name, isCrypto = true) }.toSet()

        fun getAvailable(): List<IvyCurrency> =
            Currency.getAvailableCurrencies().map { IvyCurrency(it) } + CRYPTO

        fun fromCode(code: String): IvyCurrency? {
            if (code.isBlank()) return null
            return CRYPTO.find { it.code == code }
                ?: runCatching { IvyCurrency(Currency.getInstance(code)) }.getOrNull()
        }

        fun getDefault(): IvyCurrency = IvyCurrency(defaultFiatCurrency())

        fun getDecimalPlaces(assetCode: String): Int =
            if (fromCode(assetCode)?.isCrypto == true) CRYPTO_DECIMAL else FIAT_DECIMAL

        /** The device locale's currency, falling back to USD. */
        fun defaultFiatCurrency(): Currency =
            runCatching { Currency.getInstance(Locale.getDefault()) }.getOrNull()
                ?: Currency.getInstance("USD")
    }
}
