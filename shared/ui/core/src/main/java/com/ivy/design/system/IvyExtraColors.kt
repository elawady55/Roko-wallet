package com.ivy.design.system

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Theme colors that Material3's ColorScheme has no slot for.
 * Read them with `IvyTheme.extraColors` inside [IvyMaterial3Theme].
 */
@Immutable
data class IvyExtraColors(
    val income: Color,
    val onIncome: Color,
    val expense: Color,
    val onExpense: Color,
    val warning: Color,
    val onWarning: Color,
)

val LocalIvyExtraColors = staticCompositionLocalOf<IvyExtraColors> {
    error("No IvyExtraColors. Wrap the content in IvyMaterial3Theme.")
}

val LocalThemeVariant = staticCompositionLocalOf { ThemeVariant.LIGHT }

object IvyTheme {
    val extraColors: IvyExtraColors
        @Composable
        @ReadOnlyComposable
        get() = LocalIvyExtraColors.current

    /** The active theme variant, e.g. to check [ThemeVariant.isLight]. */
    val variant: ThemeVariant
        @Composable
        @ReadOnlyComposable
        get() = LocalThemeVariant.current
}
