package com.ivy.transaction

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.design.system.IvyTheme
import com.ivy.legacy.utils.format
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.ui.R
import com.ivy.wallet.domain.data.IvyCurrency

/** Material3 card with the exchange rate used for a transfer between currencies; tap to edit, refresh to reset. */
@Composable
fun CustomExchangeRateCard(
    fromCurrencyCode: String,
    toCurrencyCode: String,
    exchangeRate: Double,
    modifier: Modifier = Modifier,
    title: String = stringResource(R.string.exchange_rate),
    onRefresh: () -> Unit = {},
    onClick: () -> Unit,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
    ) {
        Row(
            modifier = Modifier.padding(start = 16.dp, end = 4.dp, top = 16.dp, bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(painter = painterResource(id = R.drawable.ic_currency), contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(4.dp))
                RateLine(from = fromCurrencyCode, to = toCurrencyCode)
                Spacer(Modifier.height(4.dp))
                RateLine(from = "1", to = exchangeRate.format(IvyCurrency.getDecimalPlaces(toCurrencyCode)))
            }
            IconButton(onClick = onRefresh) {
                Icon(painter = painterResource(id = R.drawable.ic_refresh), contentDescription = "refresh")
            }
        }
    }
}

@Composable
private fun RateLine(from: String, to: String) {
    val color: Color = IvyTheme.extraColors.warning
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(text = from, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.ExtraBold, color = color)
        Icon(painter = painterResource(id = R.drawable.ic_arrow_right), tint = color, contentDescription = null)
        Text(text = to, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.ExtraBold, color = color)
    }
}

@Preview
@Composable
private fun Preview_OneTime() {
    IvyWalletComponentPreview {
        CustomExchangeRateCard(
            fromCurrencyCode = "INR",
            toCurrencyCode = "EUR",
            exchangeRate = (86.2)
        ) {
        }
    }
}
