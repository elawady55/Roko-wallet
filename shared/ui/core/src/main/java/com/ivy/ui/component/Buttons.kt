package com.ivy.ui.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ivy.design.system.colors.findContrastTextColor
import com.ivy.ui.R

private val IconTextSpacing = 8.dp
private val ButtonIconSize = 24.dp

/** Filled Material3 button with optional icons before and after the text. */
@Composable
fun PrimaryButton(
    text: String,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.primary,
    textStyle: TextStyle = MaterialTheme.typography.bodyLarge.copy(
        color = MaterialTheme.colorScheme.onPrimary,
        fontWeight = FontWeight.Bold
    ),
    @DrawableRes iconStart: Int? = null,
    @DrawableRes iconEnd: Int? = null,
    iconTint: Color = textStyle.color,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    Button(
        modifier = modifier,
        onClick = onClick,
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(containerColor = containerColor),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
    ) {
        ButtonContent(text, textStyle, iconStart, iconEnd, iconTint)
    }
}

/** Outlined Material3 button. A [containerColor] other than transparent gives it a solid background. */
@Composable
fun SecondaryButton(
    text: String,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = MaterialTheme.typography.bodyLarge.copy(
        color = MaterialTheme.colorScheme.onBackground,
        fontWeight = FontWeight.Bold
    ),
    @DrawableRes iconStart: Int? = null,
    @DrawableRes iconEnd: Int? = null,
    iconTint: Color = textStyle.color,
    borderColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    containerColor: Color = Color.Transparent,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    OutlinedButton(
        modifier = modifier,
        onClick = onClick,
        enabled = enabled,
        border = BorderStroke(2.dp, borderColor),
        colors = ButtonDefaults.outlinedButtonColors(containerColor = containerColor),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
    ) {
        ButtonContent(text, textStyle, iconStart, iconEnd, iconTint)
    }
}

@Suppress("MultipleEmitters")
@Composable
private fun ButtonContent(
    text: String,
    textStyle: TextStyle,
    @DrawableRes iconStart: Int?,
    @DrawableRes iconEnd: Int?,
    iconTint: Color,
) {
    if (iconStart != null) {
        Icon(
            modifier = Modifier.size(ButtonIconSize),
            painter = painterResource(id = iconStart),
            contentDescription = null,
            tint = iconTint
        )
        Spacer(Modifier.width(IconTextSpacing))
    }
    Text(text = text, style = textStyle)
    if (iconEnd != null) {
        Spacer(Modifier.width(IconTextSpacing))
        Icon(
            modifier = Modifier.size(ButtonIconSize),
            painter = painterResource(id = iconEnd),
            contentDescription = null,
            tint = iconTint
        )
    }
}

/**
 * Round icon button: a Material3 [Surface] filled with [containerColor] and outlined when [borderColor]
 * is set. Without a size from [modifier] it wraps the icon plus [iconPadding]; with one, the icon fills
 * it minus [iconPadding]. A null [tint] draws the icon in its own colors.
 */
@Composable
fun CircleIconButton(
    @DrawableRes icon: Int,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    containerColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    tint: Color? = MaterialTheme.colorScheme.onBackground,
    borderColor: Color? = null,
    size: Dp? = null,
    iconPadding: Dp = 8.dp,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    Surface(
        modifier = if (size != null) modifier.size(size) else modifier,
        onClick = onClick,
        enabled = enabled,
        shape = CircleShape,
        color = if (enabled) containerColor else MaterialTheme.colorScheme.outline,
        border = borderColor?.let { BorderStroke(2.dp, it) },
    ) {
        Icon(
            modifier = Modifier.padding(iconPadding),
            painter = painterResource(id = icon),
            contentDescription = contentDescription,
            tint = tint ?: Color.Unspecified,
        )
    }
}

/** Material3 checkbox followed by a label; the whole row is clickable. */
@Composable
fun CheckboxWithText(
    text: String,
    checked: Boolean,
    modifier: Modifier = Modifier,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = modifier.clickable { onCheckedChange(!checked) },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
        )
    }
}

/**
 * Material3 [FilterChip] that is selected when [selectedColor] is set, filled with that color.
 * [onClick] receives whether the chip was selected before the click.
 */
@Composable
fun SelectableChip(
    text: String,
    selectedColor: Color?,
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable (tint: Color) -> Unit)? = null,
    onClick: (selected: Boolean) -> Unit,
) {
    val selected = selectedColor != null
    val contentColor = if (selectedColor != null) {
        findContrastTextColor(selectedColor)
    } else {
        MaterialTheme.colorScheme.onBackground
    }
    FilterChip(
        modifier = modifier,
        selected = selected,
        onClick = { onClick(selected) },
        shape = CircleShape,
        label = {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.ExtraBold),
            )
        },
        leadingIcon = leadingIcon?.let { { it(contentColor) } },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = selectedColor ?: Color.Transparent,
            selectedLabelColor = contentColor,
        ),
    )
}

private val PreviewPurple = Color(0xFF5C3DF5)

@Preview
@Composable
private fun PrimaryButtonPreview() {
    ComponentPreview {
        Column {
            PrimaryButton(text = "Primary", onClick = {})
            Spacer(Modifier.height(8.dp))
            PrimaryButton(text = "With icon", iconStart = R.drawable.ic_plus, onClick = {})
        }
    }
}

@Preview
@Composable
private fun SecondaryButtonPreview() {
    ComponentPreview { SecondaryButton(text = "Secondary", iconStart = R.drawable.ic_edit, onClick = {}) }
}

@Preview
@Composable
private fun CircleIconButtonPreview() {
    ComponentPreview {
        Row {
            CircleIconButton(icon = R.drawable.ic_back, onClick = {})
            Spacer(Modifier.width(8.dp))
            CircleIconButton(icon = R.drawable.ic_edit, onClick = {})
        }
    }
}

@Preview
@Composable
private fun CheckboxWithTextPreview() {
    ComponentPreview { CheckboxWithText(text = "Include in balance", checked = true, onCheckedChange = {}) }
}

@Preview
@Composable
private fun SelectableChipPreview() {
    ComponentPreview {
        Row {
            SelectableChip(text = "Selected", selectedColor = PreviewPurple, onClick = {})
            Spacer(Modifier.width(8.dp))
            SelectableChip(text = "Not selected", selectedColor = null, onClick = {})
        }
    }
}
