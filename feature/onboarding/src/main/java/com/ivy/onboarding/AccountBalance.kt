package com.ivy.onboarding

import androidx.compose.runtime.Immutable
import com.ivy.data.model.Account

@Immutable
data class AccountBalance(
    val account: Account,
    val balance: Double
)
