package com.ivy.ui.model

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/** What the account form returns: a new account, or the edited fields of an existing one. */
@Immutable
data class CreateAccountData(
    val name: String,
    val currency: String,
    val color: Color,
    val icon: String?,
    val balance: Double,
    val includeBalance: Boolean = true,
)
