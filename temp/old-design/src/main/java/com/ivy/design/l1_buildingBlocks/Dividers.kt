package com.ivy.design.l1_buildingBlocks

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.shape.CircleShape
import com.ivy.design.utils.IvyComponentPreview

@Deprecated("Old design system. Use `:ivy-design` and Material3")
@Composable
fun RowScope.DividerW(
    weight: Float = 1f,
    height: Dp = 1.dp,
    color: Color = MaterialTheme.colorScheme.outline,
    shape: Shape = CircleShape
) {
    Divider(
        modifier = Modifier
            .weight(weight)
            .height(1.dp),
        color = color,
        shape = shape
    )
}

@Deprecated("Old design system. Use `:ivy-design` and Material3")
@Composable
fun Divider(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.outline,
    shape: Shape = CircleShape
) {
    Spacer(
        modifier = modifier
            .background(color, shape)
    )
}

@Preview
@Composable
private fun PreviewDivider() {
    IvyComponentPreview {
        Row {
            SpacerHor(16.dp)

            Divider(
                modifier = Modifier
                    .weight(1f)
                    .height(2.dp)
            )

            SpacerHor(16.dp)

            Divider(
                modifier = Modifier
                    .weight(1f)
                    .height(2.dp)
            )

            SpacerHor(16.dp)

            Divider(
                modifier = Modifier
                    .weight(1f)
                    .height(2.dp)
            )

            SpacerHor(16.dp)
        }
    }
}
