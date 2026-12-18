package com.ivy.ui

import androidx.compose.runtime.compositionLocalOf

/**
 * Whether amount keypads use the phone layout (1-2-3 on the top row) instead of the calculator
 * layout (7-8-9 on top). `RootActivity` provides it from the "Standard keypad layout" setting;
 * previews and tests get the setting's default, the calculator layout.
 */
@Suppress("CompositionLocalAllowlist") // Replaces a Hilt lookup inside AmountKeyboard, so previews can render it.
val LocalStandardKeypadLayout = compositionLocalOf { false }
