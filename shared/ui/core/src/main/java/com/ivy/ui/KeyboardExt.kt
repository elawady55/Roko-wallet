package com.ivy.ui

import android.app.Activity
import android.view.View
import android.view.inputmethod.InputMethodManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.doOnLayout

fun View.hideKeyboard() {
    val imm = context.getSystemService(Activity.INPUT_METHOD_SERVICE) as? InputMethodManager
    imm?.hideSoftInputFromWindow(windowToken, 0)
}

@JvmName("hideKeyboardOf")
fun hideKeyboard(view: View) {
    view.hideKeyboard()
}

@Composable
fun keyboardVisibleState(): State<Boolean> {
    val rootView = LocalView.current
    val keyboardVisible = remember { mutableStateOf(false) }
    LaunchedEffect(rootView) {
        rootView.addKeyboardListener {
            keyboardVisible.value = it
        }
    }
    return keyboardVisible
}

/** Calls [keyboardCallback] once laid out, and again whenever the keyboard opens or closes. */
fun View.addKeyboardListener(keyboardCallback: (visible: Boolean) -> Unit) {
    doOnLayout {
        var keyboardVisible = isKeyboardOpen(this)
        keyboardCallback(keyboardVisible)

        viewTreeObserver.addOnGlobalLayoutListener {
            val keyboardUpdateCheck = isKeyboardOpen(this)
            // the observer is hit often, so only call back on a change
            if (keyboardUpdateCheck != keyboardVisible) {
                keyboardCallback(keyboardUpdateCheck)
                keyboardVisible = keyboardUpdateCheck
            }
        }
    }
}

private fun isKeyboardOpen(rootView: View): Boolean {
    val insets = rootView.rootWindowInsets ?: return false
    return WindowInsetsCompat.toWindowInsetsCompat(insets, rootView)
        .isVisible(WindowInsetsCompat.Type.ime())
}
