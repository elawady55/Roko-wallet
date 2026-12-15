package com.ivy.accounts

import com.ivy.domain.action.account.AccountData

sealed interface AccountsEvent {
    data class OnReorder(val reorderedList: List<AccountData>) :
        AccountsEvent
    data class OnReorderModalVisible(val reorderVisible: Boolean) : AccountsEvent
}
