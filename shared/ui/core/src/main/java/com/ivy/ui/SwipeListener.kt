package com.ivy.ui

import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput

/** Drag progress of the current gesture; [gestureConsumed] makes one drag fire at most one swipe. */
@Immutable
data class SwipeListenerState(
    val swipeOffset: Float,
    val gestureConsumed: Boolean,
)

@Composable
fun rememberSwipeListenerState(): MutableState<SwipeListenerState> = remember {
    mutableStateOf(SwipeListenerState(swipeOffset = 0f, gestureConsumed = false))
}

/** Calls [onSwipeUp]/[onSwipeDown] once a drag passes [sensitivity] px (lower = more sensitive). */
fun Modifier.verticalSwipeListener(
    sensitivity: Int,
    state: MutableState<SwipeListenerState>,
    onSwipeUp: () -> Unit = {},
    onSwipeDown: () -> Unit = {}
): Modifier = pointerInput(Unit) {
    detectVerticalDragGestures(
        onDragEnd = { state.reset() },
        onVerticalDrag = { _, dragAmount ->
            state.onDrag(dragAmount, sensitivity, onNegative = onSwipeUp, onPositive = onSwipeDown)
        }
    )
}

/** Calls [onSwipeLeft]/[onSwipeRight] once a drag passes [sensitivity] px (lower = more sensitive). */
fun Modifier.horizontalSwipeListener(
    sensitivity: Int,
    state: MutableState<SwipeListenerState>,
    onSwipeLeft: () -> Unit = {},
    onSwipeRight: () -> Unit = {}
): Modifier = pointerInput(Unit) {
    detectHorizontalDragGestures(
        onDragEnd = { state.reset() },
        onHorizontalDrag = { _, dragAmount ->
            state.onDrag(dragAmount, sensitivity, onNegative = onSwipeLeft, onPositive = onSwipeRight)
        }
    )
}

private fun MutableState<SwipeListenerState>.reset() {
    value = SwipeListenerState(swipeOffset = 0f, gestureConsumed = false)
}

private fun MutableState<SwipeListenerState>.onDrag(
    dragAmount: Float,
    sensitivity: Int,
    onNegative: () -> Unit,
    onPositive: () -> Unit,
) {
    val offset = value.swipeOffset + dragAmount
    var consumed = value.gestureConsumed
    if (!consumed && (offset > sensitivity || offset < -sensitivity)) {
        if (offset > 0) onPositive() else onNegative()
        consumed = true
    }
    value = SwipeListenerState(offset, consumed)
}
