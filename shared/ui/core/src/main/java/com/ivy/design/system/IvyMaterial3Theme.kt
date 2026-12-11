package com.ivy.design.system

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.colorResource
import androidx.core.view.WindowCompat
import com.ivy.base.model.Theme

@Composable
fun IvyMaterial3Theme(
    dark: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    IvyMaterial3Theme(
        variant = if (dark) ThemeVariant.DARK else ThemeVariant.LIGHT,
        content = content,
    )
}

/**
 * The app theme for the user's [Theme] setting: picks light or dark ([Theme.AUTO] follows the system)
 * and matches the status bar icons to it.
 */
@Composable
fun IvyMaterial3Theme(
    theme: Theme,
    isSystemDark: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val dark = when (theme) {
        Theme.LIGHT -> false
        Theme.DARK -> true
        Theme.AUTO -> isSystemDark
    }

    val view = LocalView.current
    if (!view.isInEditMode && view.context is Activity) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !dark
        }
    }

    IvyMaterial3Theme(dark = dark, content = content)
}

@Composable
fun IvyMaterial3Theme(
    variant: ThemeVariant,
    content: @Composable () -> Unit
) {
    val colors = variant.colors
    CompositionLocalProvider(
        LocalIvyExtraColors provides extraColors(colors),
        LocalThemeVariant provides variant,
    ) {
        MaterialTheme(
            colorScheme = colorScheme(colors),
            content = content,
        )
    }
}

@Composable
private fun colorScheme(res: ThemeColorRes): ColorScheme = ColorScheme(
    primary = colorResource(res.primary),
    onPrimary = colorResource(res.onPrimary),
    primaryContainer = colorResource(res.primaryContainer),
    onPrimaryContainer = colorResource(res.onPrimaryContainer),
    inversePrimary = colorResource(res.inversePrimary),
    secondary = colorResource(res.secondary),
    onSecondary = colorResource(res.onSecondary),
    secondaryContainer = colorResource(res.secondaryContainer),
    onSecondaryContainer = colorResource(res.onSecondaryContainer),
    tertiary = colorResource(res.tertiary),
    onTertiary = colorResource(res.onTertiary),
    tertiaryContainer = colorResource(res.tertiaryContainer),
    onTertiaryContainer = colorResource(res.onTertiaryContainer),
    error = colorResource(res.error),
    onError = colorResource(res.onError),
    errorContainer = colorResource(res.errorContainer),
    onErrorContainer = colorResource(res.onErrorContainer),
    background = colorResource(res.background),
    onBackground = colorResource(res.onBackground),
    surface = colorResource(res.surface),
    onSurface = colorResource(res.onSurface),
    surfaceVariant = colorResource(res.surfaceVariant),
    onSurfaceVariant = colorResource(res.onSurfaceVariant),
    surfaceDim = colorResource(res.surfaceDim),
    surfaceBright = colorResource(res.surfaceBright),
    surfaceContainerLowest = colorResource(res.surfaceContainerLowest),
    surfaceContainerLow = colorResource(res.surfaceContainerLow),
    surfaceContainer = colorResource(res.surfaceContainer),
    surfaceContainerHigh = colorResource(res.surfaceContainerHigh),
    surfaceContainerHighest = colorResource(res.surfaceContainerHighest),
    surfaceTint = colorResource(res.surfaceTint),
    inverseSurface = colorResource(res.inverseSurface),
    inverseOnSurface = colorResource(res.inverseOnSurface),
    outline = colorResource(res.outline),
    outlineVariant = colorResource(res.outlineVariant),
    scrim = colorResource(res.scrim),
)

@Composable
private fun extraColors(res: ThemeColorRes): IvyExtraColors = IvyExtraColors(
    income = colorResource(res.income),
    onIncome = colorResource(res.onIncome),
    expense = colorResource(res.expense),
    onExpense = colorResource(res.onExpense),
    warning = colorResource(res.warning),
    onWarning = colorResource(res.onWarning),
)
