package com.ivy.ui.component

import android.content.Context
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ivy.ui.R
import java.util.Locale

/**
 * The icon a user picked for an account or category, looked up by its stored [iconName].
 * Old icons are drawables named `ic_custom_<name>_<size>` and drawn at their own size;
 * newer ones are named `<name>` and scaled to fit.
 */
@Suppress("DataClassTypedIDs") // a drawable resource id, not an entity id
data class ItemIconRes(
    @DrawableRes val iconId: Int,
    val newFormat: Boolean,
)

private const val SizeM = "m"
private const val SizeS = "s"

/** Finds the drawable for [iconName] in size [size] ("s", "m" or "l"), or null when there is none. */
@Suppress("DiscouragedApi", "ReturnCount") // icons are stored by name, so they can only be looked up by name
fun findItemIcon(context: Context, iconName: String?, size: String): ItemIconRes? {
    val name = iconName?.replace(" ", "")?.trim()?.lowercase(Locale.getDefault())
        ?.takeIf { it.isNotEmpty() } ?: return null
    fun lookup(resName: String): Int =
        context.resources.getIdentifier(resName, "drawable", context.packageName)
    val oldId = lookup("ic_custom_${name}_$size")
    if (oldId != 0) return ItemIconRes(oldId, newFormat = false)
    val newId = lookup(name)
    return if (newId != 0) ItemIconRes(newId, newFormat = true) else null
}

@Composable
private fun rememberItemIcon(iconName: String?, size: String): ItemIconRes? {
    val context = LocalContext.current
    return remember(iconName, size) { findItemIcon(context, iconName, size) }
}

/** Drawable id of the small icon for [iconName], or [defaultIcon] when it has none. */
@DrawableRes
@Composable
fun getCustomIconIdS(
    iconName: String?,
    @DrawableRes defaultIcon: Int,
): Int = rememberItemIcon(iconName, SizeS)?.iconId ?: defaultIcon

/** 48dp item icon; draws [default] when [iconName] has no icon. */
@Composable
fun ItemIconM(
    iconName: String?,
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.onBackground,
    iconContentScale: ContentScale? = null,
    default: (@Composable () -> Unit)? = null,
) {
    ItemIcon(iconName, SizeM, 48.dp, tint, iconContentScale, default, modifier)
}

/** 32dp item icon; draws [default] when [iconName] has no icon. */
@Composable
fun ItemIconS(
    iconName: String?,
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.onBackground,
    iconContentScale: ContentScale? = null,
    default: (@Composable () -> Unit)? = null,
) {
    ItemIcon(iconName, SizeS, 32.dp, tint, iconContentScale, default, modifier)
}

/** 48dp item icon, or [defaultIcon] when [iconName] has none. */
@Composable
fun ItemIconMDefaultIcon(
    iconName: String?,
    @DrawableRes defaultIcon: Int,
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.onBackground,
) {
    ItemIconM(iconName = iconName, modifier = modifier, tint = tint) {
        Icon(painter = painterResource(defaultIcon), contentDescription = null, tint = tint)
    }
}

/** 32dp item icon, or [defaultIcon] when [iconName] has none. */
@Composable
fun ItemIconSDefaultIcon(
    iconName: String?,
    @DrawableRes defaultIcon: Int,
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.onBackground,
) {
    ItemIconS(iconName = iconName, modifier = modifier, tint = tint) {
        Icon(painter = painterResource(defaultIcon), contentDescription = null, tint = tint)
    }
}

@Suppress("LongParameterList")
@Composable
private fun ItemIcon(
    iconName: String?,
    sizeName: String,
    size: Dp,
    tint: Color,
    iconContentScale: ContentScale?,
    default: (@Composable () -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val icon = rememberItemIcon(iconName, sizeName)
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        if (icon == null) {
            default?.invoke()
        } else {
            // Image rather than Icon: old-format icons must keep their own size (ContentScale.None).
            Image(
                modifier = Modifier
                    .size(size)
                    .then(if (icon.newFormat) Modifier.padding(4.dp) else Modifier),
                painter = painterResource(id = icon.iconId),
                colorFilter = ColorFilter.tint(tint),
                contentScale = iconContentScale ?: if (icon.newFormat) ContentScale.Fit else ContentScale.None,
                contentDescription = iconName,
            )
        }
    }
}

@Preview
@Composable
private fun ItemIconMPreview() {
    ComponentPreview { ItemIconM(iconName = "groceries") }
}

@Preview
@Composable
private fun ItemIconSPreview() {
    ComponentPreview { ItemIconS(iconName = "groceries") }
}

@Preview
@Composable
private fun ItemIconMDefaultIconPreview() {
    ComponentPreview { ItemIconMDefaultIcon(iconName = null, defaultIcon = R.drawable.ic_custom_category_m) }
}

@Preview
@Composable
private fun ItemIconSDefaultIconPreview() {
    ComponentPreview { ItemIconSDefaultIcon(iconName = null, defaultIcon = R.drawable.ic_custom_category_s) }
}
