package com.ivy.legacy.ui.component.tags

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.graphics.Color
import com.ivy.ui.component.SecondaryButton
import com.ivy.ui.component.PrimaryButton
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ivy.data.model.TagId
import com.ivy.design.system.colors.Gradient
import com.ivy.design.system.colors.ItemColors.Orange3
import com.ivy.design.system.colors.findContrastTextColor
import com.ivy.ui.R
import kotlinx.collections.immutable.ImmutableList

@Composable
fun AddTagButton(
    transactionAssociatedTags: ImmutableList<TagId>,
    onClick: () -> Unit
) {
    if (transactionAssociatedTags.isNotEmpty()) {
        ViewTagsButton(transactionTags = transactionAssociatedTags, onClick = onClick)
    } else {
        AddTagsButton(onClick = onClick)
    }
}

@Composable
private fun ViewTagsButton(
    transactionTags: ImmutableList<TagId>,
    onClick: () -> Unit,
) {
    val contrastColor = findContrastTextColor(Orange3)
    PrimaryButton(
        modifier = Modifier.padding(start = 24.dp),
        text = if (transactionTags.size <= 1) "${transactionTags.size}\t Tag" else "${transactionTags.size}\t Tags",
        containerColor = Orange3,
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            color = contrastColor,
            fontWeight = FontWeight.Bold
        ),
        iconTint = contrastColor,
        iconEnd = R.drawable.ic_onboarding_next_arrow,
        onClick = onClick
    )
}

@Composable
private fun AddTagsButton(
    onClick: () -> Unit,
) {
    SecondaryButton(
        modifier = Modifier.padding(start = 24.dp),
        iconStart = R.drawable.ic_plus,
        iconTint = MaterialTheme.colorScheme.onBackground,
        text = stringResource(R.string.add_tags),
        onClick = onClick
    )
}
