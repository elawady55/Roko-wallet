package com.ivy.design.system.colors

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
class Gradient(
    val startColor: Color,
    val endColor: Color
) {
    companion object {
        fun from(startColor: Int, endColor: Int?): Gradient = Gradient(
            startColor = startColor.toComposeColor(),
            endColor = (endColor ?: startColor).toComposeColor()
        )

        fun solid(color: Color): Gradient = Gradient(color, color)

        @Composable
        fun black(): Gradient = Gradient(MaterialTheme.colorScheme.outline, MaterialTheme.colorScheme.onBackground)
    }

    fun asHorizontalBrush(): Brush = Brush.horizontalGradient(colors = listOf(startColor, endColor))

    fun asVerticalBrush(): Brush = Brush.verticalGradient(colors = listOf(startColor, endColor))

    override fun equals(other: Any?): Boolean =
        other is Gradient && startColor == other.startColor && endColor == other.endColor

    override fun hashCode(): Int = 31 * startColor.hashCode() + endColor.hashCode()

    override fun toString(): String = "Gradient(startColor=$startColor, endColor=$endColor)"
}

val GradientIvy = Gradient(ItemColors.Ivy, Color(0xFFAA99FF))
val GradientGreen = Gradient(ItemColors.Green, Color(0xFF49F2C8))
val GradientRed = Gradient(ItemColors.Red, Color(0xFFFF99AB))
val GradientOrangeRevert = Gradient(Color(0xFFF2CD9E), ItemColors.Orange)

@Composable
fun gradientExpenses(): Gradient = Gradient(MaterialTheme.colorScheme.onBackground, MaterialTheme.colorScheme.outline)

/** The background color, slightly see-through, for bars drawn over content. */
@Composable
fun pureBlur(): Color = MaterialTheme.colorScheme.background.copy(alpha = 0.95f)

@Composable
fun mediumBlur(): Color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.95f)

fun Modifier.gradientCutBackgroundTop(
    pure: Color,
    density: Density,
    endY: Dp = 32.dp
): Modifier = background(
    brush = Brush.verticalGradient(
        colors = listOf(Color.Transparent, pure),
        endY = with(density) { endY.toPx() }
    )
).padding(top = 16.dp)

fun Modifier.gradientCutBackgroundBottom(
    pure: Color,
    paddingBottom: Dp,
): Modifier = background(
    brush = Brush.verticalGradient(colors = listOf(pure, Color.Transparent))
).padding(bottom = paddingBottom)
