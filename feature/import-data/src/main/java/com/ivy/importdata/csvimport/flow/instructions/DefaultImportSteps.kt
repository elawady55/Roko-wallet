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
fun DefaultImportSteps(
    videoUrl: String? = null,
    articleUrl: String? = null,

    onUploadClick: () -> Unit
) {
    Spacer(Modifier.height(12.dp))

    StepTitle(
        number = 1,
        title = stringResource(R.string.export_csv_file)
    )

    Spacer(Modifier.height(12.dp))

    VideoArticleRow(
        videoUrl = videoUrl,
        articleUrl = articleUrl
    )

    Spacer(Modifier.height(24.dp))

    UploadFileStep(
        stepNumber = 2,
        onUploadClick = onUploadClick
    )
}

/** The video and article links call rootScreen(), so it renders only in the app or with a RootScreen context. */
@Preview
@Composable
private fun DefaultImportStepsPreview() {
    IvyWalletComponentPreview(modifier = Modifier.padding(16.dp)) {
        Column {
            DefaultImportSteps(
                videoUrl = "https://example.com/video",
                articleUrl = "https://example.com/article",
                onUploadClick = {},
            )
        }
    }
}
