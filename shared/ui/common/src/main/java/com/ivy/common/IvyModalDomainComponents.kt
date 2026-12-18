package com.ivy.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ivy.navigation.IvyWalletComponentPreview

/** Big amount shown in a sheet with its [label]; tapping it opens the amount keypad via [showAmountModal]. */
@Composable
fun ModalAmountSection(
    label: String,
    currency: String,
    amount: Double,
    modifier: Modifier = Modifier,
    header: (@Composable () -> Unit)? = null,
    amountPaddingTop: Dp = 48.dp,
    amountPaddingBottom: Dp = 48.dp,
    showAmountModal: () -> Unit,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalDivider(thickness = 2.dp, color = MaterialTheme.colorScheme.surfaceVariant)
        header?.invoke()
        Spacer(Modifier.height(amountPaddingTop))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.outline,
        )
        Spacer(Modifier.height(4.dp))
        Surface(
            modifier = Modifier.testTag("amount_balance"),
            onClick = showAmountModal,
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.background,
        ) {
            BalanceRow(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                currency = currency,
                balance = amount,
                spacerCurrency = 8.dp,
                balanceFontSize = 40.sp,
                currencyFontSize = 30.sp,
                currencyUpfront = false
            )
        }
        Spacer(Modifier.height(amountPaddingBottom))
    }
}

@Preview
@Composable
private fun ModalAmountSectionPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        ModalAmountSection(label = "ENTER BALANCE", currency = "USD", amount = 1250.0, showAmountModal = {})
    }
}
