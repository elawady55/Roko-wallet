package com.ivy.importdata.csvimport.flow.instructions

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.navigation.IvyWalletComponentPreview

@Composable
fun FortuneCitySteps(
    onUploadClick: () -> Unit
) {
    DefaultImportSteps(
        articleUrl = "https://fourdesire.helpshift.com/hc/en/5-fortune-city/faq/242-can-i-export-my-fortune-city-records/",
        onUploadClick = onUploadClick
    )
}

/** The article link calls rootScreen(), so it renders only in the app or with a RootScreen context. */
@Preview
@Composable
private fun FortuneCityStepsPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        Column { FortuneCitySteps(onUploadClick = {}) }
    }
}
