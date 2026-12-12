package com.ivy.legacy.ui.component

import com.ivy.design.system.IvyTheme
import com.ivy.ui.component.CircleIconButton
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.text.font.FontWeight
import com.ivy.ui.component.SecondaryButton
import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ivy.navigation.navigation
import com.ivy.ui.R

@SuppressLint("ComposeModifierMissing")
@Deprecated("Old design system. Use `:ivy-design` and Material3")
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
                textStyle = MaterialTheme.typography.bodyLarge.copy(color = contrastColor, fontWeight = FontWeight.Bold),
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
