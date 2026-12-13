package com.ivy.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntSize
import com.ivy.base.model.Theme
import com.ivy.base.time.TimeConverter
import com.ivy.base.time.TimeProvider
import com.ivy.design.system.IvyMaterial3Theme
import com.ivy.ui.time.TimeFormatter

val LocalTimeConverter = compositionLocalOf<TimeConverter> { error("No LocalTimeConverter") }

val LocalTimeProvider = compositionLocalOf<TimeProvider> { error("No LocalTimeProvider") }

val LocalTimeFormatter = compositionLocalOf<TimeFormatter> { error("No LocalTimeFormatter") }

/** Size of the app's content area in pixels (the whole window, edge to edge). */
val LocalScreenSize = compositionLocalOf { IntSize.Zero }

/**
 * Root of every screen: applies the [theme], provides the time helpers and [LocalScreenSize],
 * and optionally draws a [Surface] behind the [content].
 */
@Suppress("ModifierMissing")
@SuppressLint("ComposeModifierMissing")
@Composable
fun IvyAppContent(
    theme: Theme,
    timeConverter: TimeConverter,
    timeProvider: TimeProvider,
    timeFormatter: TimeFormatter,
    includeSurface: Boolean = true,
    content: @Composable BoxWithConstraintsScope.() -> Unit
) {
    CompositionLocalProvider(
        LocalTimeConverter provides timeConverter,
        LocalTimeProvider provides timeProvider,
        LocalTimeFormatter provides timeFormatter,
    ) {
        IvyMaterial3Theme(theme = theme) {
            WrapWithSurface(includeSurface = includeSurface) {
                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val screenSize = with(LocalDensity.current) {
                        IntSize(maxWidth.roundToPx(), maxHeight.roundToPx())
                    }
                    CompositionLocalProvider(LocalScreenSize provides screenSize) {
                        content()
                    }
                }
            }
        }
    }
}

@Composable
private fun WrapWithSurface(
    includeSurface: Boolean,
    content: @Composable () -> Unit,
) {
    if (includeSurface) {
        Surface(content = content)
    } else {
        content()
    }
}
