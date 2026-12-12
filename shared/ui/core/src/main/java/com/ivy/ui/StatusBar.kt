package com.ivy.ui

import android.annotation.SuppressLint
import android.app.Activity
import android.view.View
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

/** Dark status bar icons when [darkText] is true, light ones otherwise. */
@SuppressLint("ComposableNaming")
@Suppress("ComposableNaming")
@Composable
fun setStatusBarDarkTextCompat(darkText: Boolean) {
    setStatusBarDarkTextCompat(view = LocalView.current, darkText = darkText)
}

fun setStatusBarDarkTextCompat(view: View, darkText: Boolean) {
    val window = (view.context as? Activity)?.window ?: return
    WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkText
}
