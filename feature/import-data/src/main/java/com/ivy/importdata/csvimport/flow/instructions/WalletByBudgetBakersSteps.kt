package com.ivy.importdata.csvimport.flow.instructions

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.navigation.IvyWalletComponentPreview

@Composable
fun WalletByBudgetBakersSteps(
    onUploadClick: () -> Unit
) {
    DefaultImportSteps(
        articleUrl = "https://support.budgetbakers.com/hc/en-us/articles/209753325-How-to-EXPORT-transactions-from-Wallet",
        onUploadClick = onUploadClick
    )
}

/** The article link calls rootScreen(), so it renders only in the app or with a RootScreen context. */
@Preview
@Composable
private fun WalletByBudgetBakersStepsPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        Column { WalletByBudgetBakersSteps(onUploadClick = {}) }
    }
}
