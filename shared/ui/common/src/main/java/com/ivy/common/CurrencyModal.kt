package com.ivy.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import com.ivy.ui.component.rememberIvySheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ivy.navigation.IvyWalletPreview
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ivy.ui.R
import com.ivy.ui.currency.IvyCurrency

/** Material3 sheet for choosing a currency; [onSetCurrency] gets the code on Save. */
@Suppress("MagicNumber")
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CurrencyModal(
    title: String,
    initialCurrency: IvyCurrency?,
    visible: Boolean,
    dismiss: () -> Unit,
    modifier: Modifier = Modifier,
    onSetCurrency: (String) -> Unit,
) {
    if (!visible) return
    var currency by remember(initialCurrency) { mutableStateOf(initialCurrency ?: IvyCurrency.getDefault()) }
    ModalBottomSheet(
        modifier = modifier,
        onDismissRequest = dismiss,
        sheetState = rememberIvySheetState(),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                modifier = Modifier.weight(1f),
                text = title,
                style = MaterialTheme.typography.titleLarge,
            )
            Text(
                text = stringResource(R.string.supports_crypto),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.outline,
            )
        }
        Spacer(Modifier.height(16.dp))
        CurrencyPicker(
            modifier = Modifier
                .fillMaxHeight(0.75f)
                .imePadding(),
            initialSelectedCurrency = currency,
        ) {
            currency = it
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.End,
        ) {
            TextButton(onClick = dismiss) {
                Text(stringResource(android.R.string.cancel))
            }
            Spacer(Modifier.width(8.dp))
            Button(
                modifier = Modifier.testTag("set_currency_save"),
                onClick = {
                    onSetCurrency(currency.code)
                    dismiss()
                },
            ) {
                Text(stringResource(R.string.save))
            }
        }
    }
}

@Preview
@Composable
private fun CurrencyModalPreview() {
    IvyWalletPreview {
        CurrencyModal(
            title = "Set currency",
            initialCurrency = IvyCurrency.fromCode("USD"),
            visible = true,
            dismiss = {},
            onSetCurrency = {},
        )
    }
}
