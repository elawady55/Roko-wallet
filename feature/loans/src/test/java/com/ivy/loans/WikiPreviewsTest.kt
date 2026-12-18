package com.ivy.loans

import com.ivy.ui.testing.WikiPreview
import com.ivy.ui.testing.WikiPreviewTest
import com.ivy.ui.testing.wikiPreviews
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

/** Component wiki images for this module; see [WikiPreviewTest] and wiki/scripts/render-images.sh. */
@RunWith(Parameterized::class)
class WikiPreviewsTest(
    preview: WikiPreview,
    dark: Boolean,
    @Suppress("UnusedPrivateProperty") name: String,
) : WikiPreviewTest(preview, dark) {
    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{2}")
        fun previews() = wikiPreviews(
            WikiPreview("DateTimeRow", "com.ivy.loans.DateTimeRowKt", "DateTimeRowPreview"),
            WikiPreview("LoanModal", "com.ivy.loans.LoanModalKt", "Preview"),
            WikiPreview("LoanProgressBar", "com.ivy.loans.LoanProgressBarKt", "LoanProgressBarPreview"),
            WikiPreview("LoanRecordModal", "com.ivy.loans.LoanRecordModalKt", "Preview"),
            WikiPreview("LoanBottomBar", "com.ivy.loans.loan.LoanBottomBarKt", "PreviewTabularBottomBar"),
            WikiPreview("LoanDetailsScreen", "com.ivy.loans.loandetails.LoanDetailsScreenKt", "LoanDetailScreenUiTest"),
        )
    }
}
