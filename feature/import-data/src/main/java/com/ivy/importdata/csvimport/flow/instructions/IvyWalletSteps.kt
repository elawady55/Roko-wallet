package com.ivy.importdata.csvimport.flow.instructions

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.navigation.IvyWalletComponentPreview
import com.ivy.ui.R

@Composable
fun IvyWalletSteps(
    onUploadClick: () -> Unit
) {
    Spacer(Modifier.height(12.dp))

    StepTitle(
        number = 1,
        title = stringResource(R.string.export_data),
        description = """
            Settings > "Backup Data" (do NOT use "Export to CSV"!)
        """.trimIndent()
    )

    Spacer(Modifier.height(12.dp))

    VideoArticleRow(
        videoUrl = null,
        articleUrl = null
    )

    Spacer(Modifier.height(24.dp))

    UploadFileStep(
        stepNumber = 2,
        text = "Upload Backup (ZIP/CSV/JSON) file",
        btnTitle = "Upload Backup file",
        onUploadClick = onUploadClick
    )
}

/** The video link calls rootScreen(), so it renders only in the app or with a RootScreen context. */
@Preview
@Composable
private fun IvyWalletStepsPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        Column { IvyWalletSteps(onUploadClick = {}) }
    }
}
