package com.ivy.common

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.design.system.IvyTheme
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.navigation.navigation
import com.ivy.ui.R
import com.ivy.ui.component.CircleIconButton
import com.ivy.ui.component.SecondaryButton

@SuppressLint("ComposeModifierMissing")
@Composable
fun ItemStatisticToolbar(
    contrastColor: Color,
    onEdit: () -> Unit,
    showEditButton: Boolean = true,
    showDeleteButton: Boolean = true,
    onDelete: () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.width(24.dp))

        val nav = navigation()
        CircleIconButton(
            modifier = Modifier.testTag("toolbar_close"),
            icon = R.drawable.ic_dismiss,
            borderColor = contrastColor,
            tint = contrastColor,
            containerColor = Transparent,
            iconPadding = 6.dp
        ) {
            nav.back()
        }

        Spacer(Modifier.weight(1f))

        if (showEditButton) {
            SecondaryButton(
                iconStart = R.drawable.ic_edit,
                text = stringResource(R.string.edit),
                borderColor = contrastColor,
                iconTint = contrastColor,
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    color = contrastColor,
                    fontWeight = FontWeight.Bold
                ),
                containerColor = if (false) MaterialTheme.colorScheme.background else Color.Transparent
            ) {
                onEdit()
            }
        }

        Spacer(Modifier.width(16.dp))

        if (showDeleteButton) {
            CircleIconButton(
                icon = com.ivy.ui.R.drawable.ic_delete,
                contentDescription = "delete",
                containerColor = IvyTheme.extraColors.expense,
                tint = Color.White,
                size = 48.dp,
                iconPadding = 6.dp
            ) {
                onDelete()
            }
        }

        Spacer(Modifier.width(24.dp))
    }
}

@Preview
@Composable
private fun ItemStatisticToolbarPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        ItemStatisticToolbar(contrastColor = MaterialTheme.colorScheme.onBackground, onEdit = {}, onDelete = {})
    }
}
