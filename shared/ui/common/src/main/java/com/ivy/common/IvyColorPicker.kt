package com.ivy.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.design.system.colors.ItemColors
import com.ivy.design.system.colors.dynamicContrast
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.ui.R

/** Material3 row of the colors an account or category can have; the selected one is ringed. */
@Suppress("ParameterNaming")
@Composable
fun IvyColorPicker(
    selectedColor: Color,
    modifier: Modifier = Modifier,
    onColorSelected: (Color) -> Unit,
) {
    val colors = ItemColors.free + ItemColors.premium
    val listState = rememberLazyListState()
    LaunchedEffect(Unit) {
        val index = colors.indexOf(selectedColor)
        if (index != -1) listState.scrollToItem(index)
    }
    Column(modifier = modifier) {
        Text(
            modifier = Modifier.padding(horizontal = 32.dp),
            text = stringResource(R.string.choose_color),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.ExtraBold,
        )
        Spacer(Modifier.height(16.dp))
        LazyRow(
            state = listState,
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            items(colors) { color ->
                val selected = color == selectedColor
                Surface(
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("color_item_${color.value}"),
                    selected = selected,
                    onClick = { onColorSelected(color) },
                    shape = CircleShape,
                    color = color,
                    border = if (selected) BorderStroke(4.dp, color.dynamicContrast()) else null,
                    content = {},
                )
            }
        }
    }
}

@Preview
@Composable
private fun IvyColorPickerPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        IvyColorPicker(selectedColor = ItemColors.Ivy, onColorSelected = {})
    }
}
