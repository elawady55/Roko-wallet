package com.ivy.navigation

import androidx.compose.runtime.Composable
import com.ivy.design.system.IvyMaterial3Theme
import com.ivy.design.system.IvyTheme

/**
 * Wraps preview content in the app theme. By default it keeps the theme of the enclosing
 * preview (light when there is none), so nesting it inside a dark preview stays dark.
 */
@Composable
fun IvyPreview(
    dark: Boolean = !IvyTheme.variant.isLight,
    content: @Composable () -> Unit,
) {
    NavigationRoot(navigation = Navigation()) {
        IvyMaterial3Theme(dark = dark, content = content)
    }
}
