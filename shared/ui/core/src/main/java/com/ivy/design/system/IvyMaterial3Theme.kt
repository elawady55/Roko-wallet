package com.ivy.design.system

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.res.colorResource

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
