package com.ivy.common

import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.ui.R

/**
 * Material3 sheet for putting [initialItems] in a new order: long-press a row's handle and drag it.
 * Done passes the new order to [onReordered]; Cancel or a swipe down keeps the old one.
 */
@Suppress("MagicNumber", "ReturnCount", "ParameterNaming")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> ReorderModalSingleType(
    visible: Boolean,
    initialItems: List<T>,
    dismiss: () -> Unit,
    onReordered: (List<T>) -> Unit,
    modifier: Modifier = Modifier,
    itemContent: @Composable (Int, T) -> Unit,
) {
    if (!visible) return
    val items = remember(initialItems) { initialItems.toMutableStateList() }
    val listState = rememberLazyListState()
    var draggedIndex by remember { mutableStateOf<Int?>(null) }
    var dragOffset by remember { mutableFloatStateOf(0f) }

    fun onDrag(dy: Float) {
        val from = draggedIndex ?: return
        dragOffset += dy
        val visibleItems = listState.layoutInfo.visibleItemsInfo
        val current = visibleItems.firstOrNull { it.index == from } ?: return
        val target = if (dragOffset > 0) from + 1 else from - 1
        val neighbor = visibleItems.firstOrNull { it.index == target } ?: return
        val crossed = if (dragOffset > 0) {
            current.offset + dragOffset + current.size / 2 > neighbor.offset + neighbor.size / 2
        } else {
            current.offset + dragOffset + current.size / 2 < neighbor.offset + neighbor.size / 2
        }
        if (crossed) {
            items.add(target, items.removeAt(from))
            dragOffset += (current.offset - neighbor.offset).toFloat()
            draggedIndex = target
        }
    }

    ModalBottomSheet(
        modifier = modifier,
        onDismissRequest = dismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    ) {
        Text(
            modifier = Modifier.padding(horizontal = 24.dp),
            text = stringResource(R.string.reorder),
            style = MaterialTheme.typography.titleLarge,
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.7f),
            state = listState,
        ) {
            itemsIndexed(items) { index, item ->
                val dragging = index == draggedIndex
                ListItem(
                    modifier = Modifier
                        .zIndex(if (dragging) 1f else 0f)
                        .graphicsLayer { translationY = if (dragging) dragOffset else 0f },
                    tonalElevation = if (dragging) 4.dp else 0.dp,
                    colors = ListItemDefaults.colors(
                        containerColor = if (dragging) {
                            MaterialTheme.colorScheme.surfaceVariant
                        } else {
                            MaterialTheme.colorScheme.surface
                        }
                    ),
                    headlineContent = { itemContent(index, item) },
                    trailingContent = {
                        Icon(
                            modifier = Modifier
                                .testTag("reorder_handle_$index")
                                .pointerInput(Unit) {
                                    detectDragGesturesAfterLongPress(
                                        onDragStart = {
                                            draggedIndex = items.indexOf(item)
                                            dragOffset = 0f
                                        },
                                        onDragEnd = { draggedIndex = null },
                                        onDragCancel = { draggedIndex = null },
                                        onDrag = { change, amount ->
                                            change.consume()
                                            onDrag(amount.y)
                                        },
                                    )
                                },
                            painter = painterResource(R.drawable.ic_drag_handle),
                            contentDescription = "drag to reorder",
                        )
                    },
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.End,
        ) {
            TextButton(onClick = dismiss) {
                Text(stringResource(android.R.string.cancel))
            }
            Spacer(Modifier.width(8.dp))
            Button(
                modifier = Modifier.testTag("reorder_done"),
                onClick = {
                    onReordered(items.toList())
                    dismiss()
                },
            ) {
                Text(stringResource(R.string.save))
            }
        }
    }
}

/** Opens the reorder sheet. */
@Composable
fun ReorderButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    FilledTonalIconButton(
        modifier = modifier.testTag("reorder_button"),
        onClick = onClick,
    ) {
        Icon(painter = painterResource(R.drawable.ic_reorder), contentDescription = stringResource(R.string.reorder))
    }
}

@Preview
@Composable
private fun ReorderButtonPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        ReorderButton(onClick = {})
    }
}
