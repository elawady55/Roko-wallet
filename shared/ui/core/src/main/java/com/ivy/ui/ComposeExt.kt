package com.ivy.ui

import android.animation.ArgbEvaluator
import android.content.Context
import android.util.DisplayMetrics
import androidx.annotation.FloatRange
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.graphics.Insets
import androidx.core.view.WindowInsetsCompat
import kotlin.math.roundToInt

@Composable
fun rememberInteractionSource(): MutableInteractionSource = remember { MutableInteractionSource() }

/** Applies [otherModifier] only when [condition] is true. */
fun Modifier.thenIf(
    condition: Boolean,
    otherModifier: Modifier.() -> Modifier
): Modifier = if (condition) this.otherModifier() else this

fun Modifier.clickableNoIndication(
    interactionSource: MutableInteractionSource,
    onClick: () -> Unit
): Modifier = this.clickable(
    interactionSource = interactionSource,
    onClick = onClick,
    role = null,
    indication = null
)

/** Stops clicks from reaching what is drawn below. */
fun Modifier.consumeClicks(interactionSource: MutableInteractionSource): Modifier =
    clickableNoIndication(interactionSource) {
        // consume click
    }

@Suppress("MagicNumber")
fun Modifier.drawColoredShadow(
    color: Color,
    alpha: Float = 0.15f,
    borderRadius: Dp = 0.dp,
    shadowRadius: Dp = 16.dp,
    offsetX: Dp = 0.dp,
    offsetY: Dp = 8.dp
): Modifier = this.drawBehind {
    val transparentColor = color.copy(alpha = 0.0f).toArgb()
    val shadowColor = color.copy(alpha = alpha).toArgb()
    this.drawIntoCanvas {
        val frameworkPaint = android.graphics.Paint()
        frameworkPaint.color = transparentColor
        frameworkPaint.setShadowLayer(
            shadowRadius.toPx(),
            offsetX.toPx(),
            offsetY.toPx(),
            shadowColor
        )
        it.nativeCanvas.drawRoundRect(
            0f,
            0f,
            this.size.width,
            this.size.height,
            borderRadius.toPx(),
            borderRadius.toPx(),
            frameworkPaint
        )
    }
}

@Suppress("MagicNumber")
fun <T> springBounce(
    stiffness: Float = 500f,
): SpringSpec<T> = spring(
    dampingRatio = 0.75f,
    stiffness = stiffness,
)

@Suppress("MagicNumber")
fun <T> springBounceSlow(): SpringSpec<T> = spring(
    dampingRatio = 0.75f,
    stiffness = Spring.StiffnessVeryLow,
)

fun selectEndTextFieldValue(text: String?): TextFieldValue = TextFieldValue(
    text = text ?: "",
    selection = TextRange(text?.length ?: 0)
)

@Composable
fun <T> densityScope(densityScope: @Composable Density.() -> T): T =
    with(LocalDensity.current) { densityScope() }

@Composable
fun Dp.toDensityPx(): Float = densityScope { toPx() }

@Composable
fun Int.toDensityDp(): Dp = densityScope { toDp() }

@Composable
fun Float.toDensityDp(): Dp = densityScope { toDp() }

fun convertDpToPixel(context: Context, dp: Float): Float =
    dp * (context.resources.displayMetrics.densityDpi.toFloat() / DisplayMetrics.DENSITY_DEFAULT)

@Composable
private fun windowInsets(): WindowInsetsCompat {
    val rootView = LocalView.current
    return WindowInsetsCompat.toWindowInsetsCompat(rootView.rootWindowInsets, rootView)
}

@Composable
fun statusBarInset(): Int = windowInsets().getInsets(WindowInsetsCompat.Type.statusBars()).top

@Composable
fun navigationBarInsets(): Insets = windowInsets().getInsets(WindowInsetsCompat.Type.navigationBars())

@Composable
fun navigationBarInset(): Int = navigationBarInsets().bottom

@Composable
fun keyboardOnlyWindowInsets(): Insets = windowInsets().getInsets(WindowInsetsCompat.Type.ime())

fun lerp(start: Int, end: Int, @FloatRange(from = 0.0, to = 1.0) fraction: Float): Int =
    (start + fraction * (end - start)).roundToInt()

fun lerp(start: Float, end: Float, @FloatRange(from = 0.0, to = 1.0) fraction: Float): Float =
    start + fraction * (end - start)

fun lerp(start: Double, end: Double, @FloatRange(from = 0.0, to = 1.0) fraction: Double): Double =
    start + fraction * (end - start)

fun colorLerp(start: Color, end: Color, fraction: Float): Color =
    Color(ArgbEvaluator().evaluate(fraction, start.toArgb(), end.toArgb()) as Int)
