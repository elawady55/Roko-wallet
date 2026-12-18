package com.ivy.home

import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ivy.navigation.IvyWalletPreview
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ivy.common.AmountModal
import com.ivy.common.ModalAmountSection
import com.ivy.ui.R
import com.ivy.ui.component.IvyBottomSheet
import com.ivy.ui.component.ModalSave

/** What the savings buffer sheet edits. */
data class BufferModalData(
    val balance: Double,
    val buffer: Double,
    val currency: String,
)

/** Bottom sheet that edits the savings buffer, previewing it on a [BufferBattery]. */
@Suppress("ParameterNaming")
@Composable
fun BoxWithConstraintsScope.BufferModal(
    modal: BufferModalData?,
    dismiss: () -> Unit,
    modifier: Modifier = Modifier,
    onBufferChanged: (Double) -> Unit,
) {
    var newBufferAmount by remember(modal) { mutableStateOf(modal?.buffer ?: 0.0) }
    var amountModalVisible by remember { mutableStateOf(false) }

    IvyBottomSheet(
        modifier = modifier,
        visible = modal != null,
        dismiss = dismiss,
        primaryAction = {
            ModalSave {
                onBufferChanged(newBufferAmount)
                dismiss()
            }
        }
    ) {
        Spacer(Modifier.height(16.dp))
        BufferBattery(
            modifier = Modifier.padding(horizontal = 16.dp),
            buffer = newBufferAmount,
            balance = modal?.balance ?: 0.0,
            currency = modal?.currency ?: "",
            backgroundNotFilled = MaterialTheme.colorScheme.surfaceVariant,
        )
        Spacer(Modifier.height(24.dp))
        ModalAmountSection(
            label = stringResource(R.string.edit_savings_goal),
            currency = modal?.currency ?: "",
            amount = newBufferAmount
        ) {
            amountModalVisible = true
        }
    }

    AmountModal(
        visible = amountModalVisible,
        currency = modal?.currency ?: "",
        initialAmount = newBufferAmount,
        dismiss = { amountModalVisible = false }
    ) {
        newBufferAmount = it
    }
}

@Preview
@Composable
private fun BufferModalPreview() {
    IvyWalletPreview {
        BufferModal(
            modal = BufferModalData(balance = 3250.5, buffer = 500.0, currency = "USD"),
            dismiss = {},
            onBufferChanged = {},
        )
    }
}
