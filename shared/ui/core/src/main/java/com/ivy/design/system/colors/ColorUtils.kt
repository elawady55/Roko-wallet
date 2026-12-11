package com.ivy.design.system.colors

import androidx.annotation.ColorInt
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.graphics.ColorUtils

private const val DarkLuminanceThreshold = 0.5
private const val HsvComponents = 3

/** White or black, whichever reads better on [backgroundColor]. */
fun findContrastTextColor(backgroundColor: Color): Color =
    if (isDarkColor(backgroundColor)) IvyColors.White else IvyColors.Black

fun isDarkColor(color: Color): Boolean = isDarkColor(color.toArgb())

fun isDarkColor(@ColorInt color: Int): Boolean =
    ColorUtils.calculateLuminance(color) <= DarkLuminanceThreshold

fun Int.toComposeColor(): Color = Color(this)

fun Color.asBrush(): Brush = Brush.horizontalGradient(listOf(this, this))

/** A lighter or darker version of this color that stands out against it. */
@Suppress("MagicNumber")
fun Color.dynamicContrast(): Color {
    val picked = toHSVSpec()
    return when {
        picked.s >= 0.5f && picked.v >= 0.4f -> if (isDarkColor(this)) lighten() else darken()
        picked.s <= 0.5f && picked.v >= 0.8f -> darken()
        picked.s >= 0.1f && picked.v <= 0.6f -> lighten()
        else -> if (isDarkColor(this)) lighten() else darken()
    }
}

@Suppress("MagicNumber")
fun Color.lighten(): Color = hsv(s = 0.3f, v = 1f)

@Suppress("MagicNumber")
fun Color.darken(): Color = hsv(s = 0.6f, v = 0.5f)

fun Color.toHSVSpec(): HSVSpec {
    val hsv = FloatArray(HsvComponents)
    android.graphics.Color.colorToHSV(toArgb(), hsv)
    return HSVSpec(hsv[0], hsv[1], hsv[2])
}

data class HSVSpec(
    val h: Float,
    val s: Float,
    val v: Float
)

fun Color.hsv(
    h: Float? = null,
    s: Float,
    v: Float
): Color {
    val hsv = FloatArray(HsvComponents)
    android.graphics.Color.colorToHSV(toArgb(), hsv)
    if (h != null) hsv[0] = h
    hsv[1] = s
    hsv[2] = v
    return Color(android.graphics.Color.HSVToColor(hsv))
}
