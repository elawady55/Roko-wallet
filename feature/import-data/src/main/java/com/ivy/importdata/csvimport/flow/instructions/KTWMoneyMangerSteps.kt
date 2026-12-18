package com.ivy.importdata.csvimport.flow.instructions

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.navigation.IvyWalletComponentPreview

@Composable
fun KTWMoneyManagerSteps(
    onUploadClick: () -> Unit
) {
    DefaultImportSteps(
        onUploadClick = onUploadClick
    )
}

@Preview
@Composable
private fun KTWMoneyManagerStepsPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        Column { KTWMoneyManagerSteps(onUploadClick = {}) }
    }
}
