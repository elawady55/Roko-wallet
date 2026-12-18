package com.ivy.common

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.data.model.TagId
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.ui.R
import com.ivy.ui.component.PrimaryButton
import com.ivy.ui.component.SecondaryButton
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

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
    val contrastColor = MaterialTheme.colorScheme.onTertiary
    PrimaryButton(
        modifier = Modifier.padding(start = 24.dp),
        text = if (transactionTags.size <= 1) "${transactionTags.size}\t Tag" else "${transactionTags.size}\t Tags",
        containerColor = MaterialTheme.colorScheme.tertiary,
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

@Preview
@Composable
private fun AddTagButtonPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        AddTagButton(transactionAssociatedTags = persistentListOf<TagId>(), onClick = {})
    }
}
