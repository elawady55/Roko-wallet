package com.ivy.ui.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.ui.amount.format
import com.ivy.ui.amount.shortenAmount
import com.ivy.ui.amount.shouldShortAmount

/** An amount followed by its currency code, e.g. "**1,250.00** USD", in `titleLarge`. */
@Composable
fun AmountCurrency(
    amount: Double,
    currency: String,
    modifier: Modifier = Modifier,
    amountFontWeight: FontWeight = FontWeight.Bold,
    textColor: Color = MaterialTheme.colorScheme.onBackground,
    shortenBigNumbers: Boolean = false,
) {
    val style = MaterialTheme.typography.titleLarge
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Text(
            modifier = Modifier.testTag("amount_currency_b1"),
            text = if (shortenBigNumbers && shouldShortAmount(amount)) {
                shortenAmount(amount)
            } else {
                amount.format(currency)
            },
            style = style.copy(fontWeight = amountFontWeight),
            color = textColor,
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = currency,
            style = style.copy(fontWeight = FontWeight.Normal),
            color = textColor,
        )
    }
}

@Preview
@Composable
private fun AmountCurrencyPreview() {
    ComponentPreview { AmountCurrency(amount = 1250.5, currency = "USD") }
}
