package com.ivy.transactioneditor

import androidx.compose.material3.Surface
import com.ivy.design.system.IvyTheme
import com.ivy.ui.component.ModalTitle
import com.ivy.ui.component.ModalSet
import com.ivy.ui.component.IvyBottomSheet
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.base.model.TransactionType
import com.ivy.design.system.colors.Gradient
import com.ivy.design.system.colors.IvyColors.White
import com.ivy.navigation.IvyWalletPreview
import com.ivy.ui.R
import java.util.UUID

@Suppress("ParameterNaming")
@Composable
fun BoxWithConstraintsScope.ChangeTransactionTypeModal(
    title: String = stringResource(R.string.set_transaction_type),
    visible: Boolean,
    includeTransferType: Boolean,
    initialType: TransactionType,
    id: UUID = UUID.randomUUID(),
    dismiss: () -> Unit,
    onTransactionTypeChanged: (TransactionType) -> Unit
) {
    var transactionType by remember(id) {
        mutableStateOf(initialType)
    }

    IvyBottomSheet(
        visible = visible,
        dismiss = dismiss,
        primaryAction = {
            ModalSet {
                save(
                    transactionType = transactionType,
                    onTransactionTypeChanged = onTransactionTypeChanged,
                    dismiss = dismiss,
                )
            }
        }
    ) {
        Spacer(Modifier.height(32.dp))

        ModalTitle(text = title)

        Spacer(Modifier.height(32.dp))

        TransactionTypeButton(
            transactionType = TransactionType.INCOME,
            selected = transactionType == TransactionType.INCOME,
            selectedColor = IvyTheme.extraColors.income,
            textSelectedColor = White
        ) {
            transactionType = TransactionType.INCOME
            save(
                transactionType = transactionType,
                onTransactionTypeChanged = onTransactionTypeChanged,
                dismiss = dismiss,
            )
        }

        Spacer(Modifier.height(12.dp))

        TransactionTypeButton(
            transactionType = TransactionType.EXPENSE,
            selected = transactionType == TransactionType.EXPENSE,
            selectedColor = MaterialTheme.colorScheme.onBackground,
            textSelectedColor = MaterialTheme.colorScheme.background
        ) {
            transactionType = TransactionType.EXPENSE
            save(
                transactionType = transactionType,
                onTransactionTypeChanged = onTransactionTypeChanged,
                dismiss = dismiss,
            )
        }

        if (includeTransferType) {
            Spacer(Modifier.height(12.dp))

            TransactionTypeButton(
                transactionType = TransactionType.TRANSFER,
                selected = transactionType == TransactionType.TRANSFER,
                selectedColor = MaterialTheme.colorScheme.primary,
                textSelectedColor = White
            ) {
                transactionType = TransactionType.TRANSFER
                save(
                    transactionType = transactionType,
                    onTransactionTypeChanged = onTransactionTypeChanged,
                    dismiss = dismiss,
                )
            }
        }

        Spacer(Modifier.height(48.dp))
    }
}

private fun save(
    transactionType: TransactionType,
    onTransactionTypeChanged: (TransactionType) -> Unit,
    dismiss: () -> Unit
) {
    onTransactionTypeChanged(transactionType)
    dismiss()
}

@Composable
private fun TransactionTypeButton(
    transactionType: TransactionType,
    selected: Boolean,
    selectedColor: Color,
    textSelectedColor: Color,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .testTag("modal_type_${transactionType.name}"),
        selected = selected,
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        color = if (selected) selectedColor else MaterialTheme.colorScheme.surfaceVariant,
    ) {
        Row(
            modifier = Modifier.padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.width(16.dp))
    
            val textColor = if (selected) textSelectedColor else MaterialTheme.colorScheme.onBackground
    
            Icon(
                painter = painterResource(
                    id = when (transactionType) {
                        TransactionType.INCOME -> R.drawable.ic_income
                        TransactionType.EXPENSE -> R.drawable.ic_expense
                        TransactionType.TRANSFER -> R.drawable.ic_transfer
                    }
                ),
                tint = textColor,
                contentDescription = null
            )
    
            Spacer(Modifier.width(12.dp))
    
            Text(
                text = when (transactionType) {
                    TransactionType.INCOME -> stringResource(R.string.income)
                    TransactionType.EXPENSE -> stringResource(R.string.expense)
                    TransactionType.TRANSFER -> stringResource(R.string.transfer)
                },
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
            )
    
            if (selected) {
                Spacer(Modifier.weight(1f))
    
                Icon(
                    painter = painterResource(id = R.drawable.ic_check),
                    tint = textSelectedColor,
                    contentDescription = null
                )
    
                Text(
                    text = stringResource(R.string.selected_text),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = textSelectedColor
                    )
                )
    
                Spacer(Modifier.width(24.dp))
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    IvyWalletPreview {
        ChangeTransactionTypeModal(
            includeTransferType = true,
            visible = true,
            initialType = TransactionType.INCOME,
            dismiss = {}
        ) {
        }
    }
}
