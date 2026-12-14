package com.ivy.ui.model

import androidx.compose.runtime.Immutable
import com.ivy.data.model.Account
import com.ivy.data.model.Category
import kotlinx.collections.immutable.ImmutableList

/** The base currency, accounts and categories that transaction lists and pickers render with. */
@Immutable
data class AppBaseData(
    val baseCurrency: String,
    val accounts: ImmutableList<Account>,
    val categories: ImmutableList<Category>
)
