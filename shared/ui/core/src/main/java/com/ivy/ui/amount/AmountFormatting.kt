package com.ivy.ui.amount

import com.ivy.ui.currency.IvyCurrency
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import kotlin.math.abs
import kotlin.math.truncate

private const val AmountThousand = 1_000
private const val Amount100k = 100_000
private const val AmountMillion = 1_000_000
private const val CryptoFractionDigits = 9
private const val SignificantDecimal = 0.009

// region Display

/** Formats with exactly [digits] decimal places, e.g. `1.5.format(2) == "1.50"`. */
fun Double.format(digits: Int): String = "%.${digits}f".format(this)

/** Formats an amount of [currencyCode]: two decimals for fiat, up to nine (trimmed) for crypto. */
fun Double.format(currencyCode: String): String = format(IvyCurrency.fromCode(currencyCode))

fun Double.format(currency: IvyCurrency?): String {
    if (currency?.isCrypto != true) return DecimalFormat("#,##0.00").format(this)

    val result = formatCrypto()
    return when {
        result.isEmpty() -> "0"
        result.last() == localDecimalSeparator().first() -> result.dropLast(1).ifEmpty { "0" }
        else -> result
    }
}

/** Up to nine decimal places with trailing zeros removed (the decimal separator may remain). */
fun Double.formatCrypto(): String {
    val withZeros = DecimalFormat("###,###,##0.${"0".repeat(CryptoFractionDigits)}").format(this)
    return withZeros.trimEnd('0')
}

/** Whether [amount] is big enough to be shown shortened ("150k"). */
fun shouldShortAmount(amount: Double): Boolean = abs(amount) >= Amount100k

/** "1.25m", "150k"; amounts under a thousand are returned unformatted. */
fun shortenAmount(amount: Double): String = when {
    abs(amount) >= AmountMillion -> shortened(amount / AmountMillion, "m")
    abs(amount) >= AmountThousand -> shortened(amount / AmountThousand, "k")
    else -> amount.toString()
}

private fun shortened(number: Double, suffix: String): String =
    if (abs(number - number.toInt()) >= SignificantDecimal) {
        "${number.format(2)}$suffix"
    } else {
        "${number.toInt()}$suffix"
    }

fun formatInt(number: Int): String = DecimalFormat("#,###,###,###").format(number)

// endregion

// region Input

fun localDecimalSeparator(): String = DecimalFormatSymbols.getInstance().decimalSeparator.toString()

fun localGroupingSeparator(): String = DecimalFormatSymbols.getInstance().groupingSeparator.toString()

/** Turns user input in the device locale ("1,234.5" or "1.234,5") into a plain number string. */
fun String.normalizeExpression(): String =
    replace(localGroupingSeparator(), "").replace(localDecimalSeparator(), ".")

fun String.amountToDoubleOrNull(): Double? = normalizeExpression().toDoubleOrNull()

/**
 * Appends [newSymbol] to the entered [amount] and regroups the integer part.
 * Returns null when the result is not a number or has more than [decimalCountMax] decimals
 * (crypto [currency] codes have no decimal limit).
 */
fun formatInputAmount(
    currency: String,
    amount: String,
    newSymbol: String,
    decimalCountMax: Int = 2,
): String? {
    val entered = amount + newSymbol
    val decimalPart = entered.split(localDecimalSeparator()).getOrNull(1)
    val decimalCountOkay = IvyCurrency.fromCode(currency)?.isCrypto == true ||
        (decimalPart?.length ?: 0) <= decimalCountMax
    val value = entered.amountToDoubleOrNull()
    if (value == null || !decimalCountOkay) return null

    val decimals = decimalPart?.let { "${localDecimalSeparator()}$it" } ?: ""
    return formatInt(truncate(value).toInt()) + decimals
}

// endregion
