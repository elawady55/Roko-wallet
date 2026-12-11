package com.ivy.design.system

import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.ZeroCornerSize

/**
 * The same shape with only the top corners rounded, e.g. for bottom sheets.
 */
fun CornerBasedShape.top(): CornerBasedShape = copy(
    bottomStart = ZeroCornerSize,
    bottomEnd = ZeroCornerSize,
)
