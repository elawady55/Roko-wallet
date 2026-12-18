package com.ivy.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Fades scrolling content into the background, usually placed at the bottom behind buttons. */
@Composable
fun BottomFade(
    modifier: Modifier = Modifier,
    height: Dp = 96.dp,
) {
    Spacer(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .background(
                Brush.verticalGradient(listOf(Color.Transparent, MaterialTheme.colorScheme.background))
            )
    )
}

private const val PreviewListItems = 6

@Preview
@Composable
private fun BottomFadePreview() {
    ComponentPreview {
        // The fade is only visible over content.
        Box(Modifier.fillMaxWidth().height(160.dp)) {
            Column(Modifier.padding(16.dp)) {
                repeat(PreviewListItems) { Text("List item ${it + 1}", style = MaterialTheme.typography.bodyLarge) }
            }
            BottomFade(Modifier.align(Alignment.BottomCenter))
        }
    }
}
