package com.ivy.transactioneditor

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.sharp.CopyAll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.base.model.TransactionType
import com.ivy.design.system.IvyTheme
import com.ivy.design.system.colors.asBrush
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.navigation.navigation
import com.ivy.ui.R
import com.ivy.ui.component.CircleIconButton
import com.ivy.ui.component.SecondaryButton
import java.util.UUID

@Composable
fun Toolbar(
    type: TransactionType,
    initialTransactionId: UUID?,

    onDeleteTrnModal: () -> Unit,
    onChangeTransactionTypeModal: () -> Unit,

    showDuplicateButton: Boolean,
    modifier: Modifier = Modifier,
    onDuplicate: () -> Unit,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(24.dp))

        val nav = navigation()
        CircleIconButton(
            icon = com.ivy.ui.R.drawable.ic_dismiss,
            contentDescription = "close",
            containerColor = MaterialTheme.colorScheme.background,
            borderColor = MaterialTheme.colorScheme.surfaceVariant,
            iconPadding = 6.dp
        ) {
            nav.back()
        }

        Spacer(Modifier.weight(1f))

        when (type) {
            TransactionType.INCOME -> {
                SecondaryButton(
                    text = stringResource(R.string.income),
                    iconStart = R.drawable.ic_income
                ) {
                    onChangeTransactionTypeModal()
                }

                Spacer(Modifier.width(12.dp))
            }

            TransactionType.EXPENSE -> {
                SecondaryButton(
                    text = stringResource(R.string.expense),
                    iconStart = R.drawable.ic_expense
                ) {
                    onChangeTransactionTypeModal()
                }

                Spacer(Modifier.width(12.dp))
            }

            else -> {
                // show nothing
            }
        }

        if (initialTransactionId != null) {
            if (showDuplicateButton) {
                OutlinedIconButton(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color.Transparent, CircleShape)
                        .testTag("duplicate_button"),
                    shape = CircleShape,
                    colors = IconButtonDefaults.outlinedIconButtonColors()
                        .copy(contentColor = MaterialTheme.colorScheme.surfaceVariant),
                    border = IconButtonDefaults.outlinedIconButtonBorder(enabled = true)
                        .copy(width = 2.dp, brush = MaterialTheme.colorScheme.surfaceVariant.asBrush()),
                    onClick = onDuplicate
                ) {
                    Icon(
                        modifier = Modifier.padding(6.dp),
                        imageVector = Icons.Sharp.CopyAll,
                        contentDescription = "duplicate_button",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }

                Spacer(Modifier.width(12.dp))
            }

            CircleIconButton(
                icon = com.ivy.ui.R.drawable.ic_delete,
                contentDescription = "delete",
                containerColor = IvyTheme.extraColors.expense,
                tint = Color.White,
                size = 48.dp,
                iconPadding = 6.dp
            ) {
                onDeleteTrnModal()
            }

            Spacer(Modifier.width(24.dp))
        }
    }
}

@Preview
@Composable
private fun ToolbarPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        Toolbar(
            type = TransactionType.EXPENSE,
            initialTransactionId = UUID(0, 1),
            onDeleteTrnModal = {},
            onChangeTransactionTypeModal = {},
            showDuplicateButton = true,
            onDuplicate = {},
        )
    }
}
