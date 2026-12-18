package com.ivy.main

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.design.system.IvyTheme
import com.ivy.navigation.IvyWalletPreview
import com.ivy.ui.MainTab
import com.ivy.ui.R

val FAB_BUTTON_SIZE = 56.dp

/**
 * Material3 navigation bar of the main screen: Home and Accounts tabs with an add button between them.
 * On Home the button opens a sheet to add an income, expense, transfer or planned payment;
 * on Accounts it adds an account.
 */
@Composable
fun BottomBar(
    tab: MainTab,
    selectTab: (MainTab) -> Unit,
    onAddIncome: () -> Unit,
    onAddExpense: () -> Unit,
    onAddTransfer: () -> Unit,
    onAddPlannedPayment: () -> Unit,
    showAddAccountModal: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var addMenuVisible by remember { mutableStateOf(false) }

    NavigationBar(modifier = modifier.fillMaxWidth()) {
        NavigationBarItem(
            modifier = Modifier.testTag("home"),
            selected = tab == MainTab.HOME,
            onClick = { selectTab(MainTab.HOME) },
            icon = { Icon(painter = painterResource(R.drawable.ic_home), contentDescription = null) },
            label = { Text(stringResource(R.string.home)) },
        )
        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
            FloatingActionButton(
                modifier = Modifier.testTag("fab_add"),
                onClick = {
                    when (tab) {
                        MainTab.HOME -> addMenuVisible = true
                        MainTab.ACCOUNTS -> showAddAccountModal()
                    }
                },
                containerColor = when (tab) {
                    MainTab.HOME -> androidx.compose.material3.MaterialTheme.colorScheme.primary
                    MainTab.ACCOUNTS -> IvyTheme.extraColors.income
                },
            ) {
                Icon(painter = painterResource(R.drawable.ic_add), contentDescription = stringResource(R.string.add))
            }
        }
        NavigationBarItem(
            modifier = Modifier.testTag("accounts"),
            selected = tab == MainTab.ACCOUNTS,
            onClick = { selectTab(MainTab.ACCOUNTS) },
            icon = { Icon(painter = painterResource(R.drawable.ic_accounts), contentDescription = null) },
            label = { Text(stringResource(R.string.accounts)) },
        )
    }

    if (addMenuVisible) {
        AddTransactionSheet(
            dismiss = { addMenuVisible = false },
            onAddIncome = onAddIncome,
            onAddExpense = onAddExpense,
            onAddTransfer = onAddTransfer,
            onAddPlannedPayment = onAddPlannedPayment,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddTransactionSheet(
    dismiss: () -> Unit,
    onAddIncome: () -> Unit,
    onAddExpense: () -> Unit,
    onAddTransfer: () -> Unit,
    onAddPlannedPayment: () -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = dismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    ) {
        val pick = { action: () -> Unit ->
            dismiss()
            action()
        }
        AddOption(R.drawable.ic_income, stringResource(R.string.income), "add_income") { pick(onAddIncome) }
        AddOption(R.drawable.ic_expense, stringResource(R.string.expense), "add_expense") { pick(onAddExpense) }
        AddOption(R.drawable.ic_transfer, stringResource(R.string.transfer), "add_transfer") { pick(onAddTransfer) }
        AddOption(
            R.drawable.ic_planned_payments,
            stringResource(R.string.add_planned_payment),
            "add_planned_payment"
        ) { pick(onAddPlannedPayment) }
        Box(Modifier.navigationBarsPadding())
    }
}

@Composable
private fun AddOption(
    @DrawableRes icon: Int,
    text: String,
    testTag: String,
    onClick: () -> Unit,
) {
    ListItem(
        modifier = Modifier
            .clickable(onClick = onClick)
            .testTag(testTag),
        leadingContent = { Icon(painter = painterResource(icon), contentDescription = null) },
        headlineContent = { Text(text) },
    )
}

@Preview
@Composable
private fun BottomBarPreview() {
    IvyWalletPreview {
        BottomBar(
            tab = MainTab.HOME,
            selectTab = {},
            onAddIncome = {},
            onAddExpense = {},
            onAddTransfer = {},
            onAddPlannedPayment = {},
            showAddAccountModal = {},
        )
    }
}
