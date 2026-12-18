package com.ivy.transactioneditor

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.data.model.Category
import com.ivy.design.system.colors.Gradient
import com.ivy.design.system.colors.findContrastTextColor
import com.ivy.design.system.colors.toComposeColor
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.ui.R
import com.ivy.ui.component.PrimaryButton
import com.ivy.ui.component.SecondaryButton
import com.ivy.ui.component.getCustomIconIdS

@Composable
fun Category(
    category: Category?,
    modifier: Modifier = Modifier,
    onChooseCategory: () -> Unit,
) {
    if (category != null) {
        CategoryButton(category = category, modifier = modifier) {
            onChooseCategory()
        }
    } else {
        SecondaryButton(
            modifier = modifier.padding(start = 24.dp),
            iconStart = R.drawable.ic_plus,
            iconTint = MaterialTheme.colorScheme.onBackground,
            text = stringResource(R.string.add_category)
        ) {
            onChooseCategory()
        }
    }
}

@Composable
private fun CategoryButton(
    category: Category,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    val contrastColor = findContrastTextColor(category.color.value.toComposeColor())
    PrimaryButton(
        modifier = modifier.padding(start = 24.dp),
        text = category.name.value,
        iconStart = getCustomIconIdS(
            iconName = category.icon?.id,
            defaultIcon = R.drawable.ic_custom_category_s
        ),
        containerColor = (Gradient.from(category.color.value, category.color.value)).startColor,
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            color = contrastColor,
            fontWeight = FontWeight.Bold
        ),
        iconTint = contrastColor,
        iconEnd = R.drawable.ic_onboarding_next_arrow,
        onClick = onClick
    )
}

@Preview
@Composable
private fun CategoryPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        Category(category = null, onChooseCategory = {})
    }
}
