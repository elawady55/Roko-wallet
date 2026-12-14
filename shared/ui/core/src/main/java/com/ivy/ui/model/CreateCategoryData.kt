package com.ivy.ui.model

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/** What the category form returns: a new category, or the edited fields of an existing one. */
@Immutable
data class CreateCategoryData(
    val name: String,
    val color: Color,
    val icon: String?
)
