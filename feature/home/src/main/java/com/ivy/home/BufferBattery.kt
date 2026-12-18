package com.ivy.home

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.ui.R
import com.ivy.ui.amount.format
import com.ivy.ui.component.SpendingMeter
import kotlin.math.abs

/** How close the [balance] is to the savings [buffer]; shows what can still be spent. */
@Composable
fun BufferBattery(
    buffer: Double,
    balance: Double,
    currency: String,
    modifier: Modifier = Modifier,
    backgroundNotFilled: Color = MaterialTheme.colorScheme.background,
    onClick: (() -> Unit)? = null,
) {
    val bufferExceeded = balance < buffer
    val leftToSpend = balance - buffer
    val bufferExceededPercent = if (balance != 0.0) (balance - leftToSpend) / balance else 1.0
    SpendingMeter(
        modifier = modifier,
        percentUsed = bufferExceededPercent,
        exceeded = bufferExceeded,
        label = if (bufferExceeded) {
            stringResource(R.string.buffer_exceeded_by)
        } else {
            stringResource(R.string.left_to_spend)
        },
        amount = abs(leftToSpend).format(currency),
        currency = currency,
        trackColor = backgroundNotFilled,
        onClick = onClick,
    )
}

@Preview
@Composable
private fun BufferBatteryPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        BufferBattery(buffer = 500.0, balance = 1200.0, currency = "USD")
    }
}
