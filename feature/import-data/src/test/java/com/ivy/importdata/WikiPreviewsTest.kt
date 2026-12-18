package com.ivy.importdata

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
            WikiPreview("CSVScreen", "com.ivy.importdata.csv.CSVScreenKt", "CSVScreenPreview"),
            WikiPreview("LabelContainsField", "com.ivy.importdata.csv.CSVScreenKt", "LabelContainsFieldPreview"),
            WikiPreview("ImportCSVScreen", "com.ivy.importdata.csvimport.ImportScreenKt", "Preview"),
            WikiPreview("ImportFrom", "com.ivy.importdata.csvimport.flow.ImportFromKt", "Preview"),
            WikiPreview("ImportProcessing", "com.ivy.importdata.csvimport.flow.ImportProcessingKt", "Preview"),
            WikiPreview("ImportResultUI", "com.ivy.importdata.csvimport.flow.ImportResultUIKt", "Preview"),
            WikiPreview(
                "DefaultImportSteps",
                "com.ivy.importdata.csvimport.flow.instructions.DefaultImportStepsKt",
                "DefaultImportStepsPreview",
            ),
            WikiPreview(
                "FinancistoSteps",
                "com.ivy.importdata.csvimport.flow.instructions.FinancistoStepsKt",
                "FinancistoStepsPreview",
            ),
            WikiPreview(
                "FortuneCitySteps",
                "com.ivy.importdata.csvimport.flow.instructions.FortuneCityStepsKt",
                "FortuneCityStepsPreview",
            ),
            WikiPreview(
                "ImportInstructions",
                "com.ivy.importdata.csvimport.flow.instructions.ImportInstructionsKt",
                "Preview",
            ),
            WikiPreview(
                "VideoArticleRow",
                "com.ivy.importdata.csvimport.flow.instructions.ImportInstructionsKt",
                "VideoArticleRowPreview",
            ),
            WikiPreview(
                "VideoButton",
                "com.ivy.importdata.csvimport.flow.instructions.ImportInstructionsKt",
                "VideoButtonPreview",
            ),
            WikiPreview(
                "ArticleButton",
                "com.ivy.importdata.csvimport.flow.instructions.ImportInstructionsKt",
                "ArticleButtonPreview",
            ),
            WikiPreview(
                "InstructionButton",
                "com.ivy.importdata.csvimport.flow.instructions.ImportInstructionsKt",
                "InstructionButtonPreview",
            ),
            WikiPreview(
                "UploadFileStep",
                "com.ivy.importdata.csvimport.flow.instructions.ImportInstructionsKt",
                "UploadFileStepPreview",
            ),
            WikiPreview(
                "StepTitle",
                "com.ivy.importdata.csvimport.flow.instructions.ImportInstructionsKt",
                "StepTitlePreview",
            ),
            WikiPreview(
                "IvyWalletSteps",
                "com.ivy.importdata.csvimport.flow.instructions.IvyWalletStepsKt",
                "IvyWalletStepsPreview",
            ),
            WikiPreview(
                "KTWMoneyManagerSteps",
                "com.ivy.importdata.csvimport.flow.instructions.KTWMoneyMangerStepsKt",
                "KTWMoneyManagerStepsPreview",
            ),
            WikiPreview(
                "MonefySteps",
                "com.ivy.importdata.csvimport.flow.instructions.MonefyStepsKt",
                "MonefyStepsPreview",
            ),
            WikiPreview(
                "MoneyManagerPraseSteps",
                "com.ivy.importdata.csvimport.flow.instructions.MoneyManagerPraseStepsKt",
                "MoneyManagerPraseStepsPreview",
            ),
            WikiPreview(
                "OneMoneySteps",
                "com.ivy.importdata.csvimport.flow.instructions.OneMoneyStepsKt",
                "OneMoneyStepsPreview",
            ),
            WikiPreview(
                "SpendeeSteps",
                "com.ivy.importdata.csvimport.flow.instructions.SpendeeStepsKt",
                "SpendeeStepsPreview",
            ),
            WikiPreview(
                "WalletByBudgetBakersSteps",
                "com.ivy.importdata.csvimport.flow.instructions.WalletByBudgetBakersStepsKt",
                "WalletByBudgetBakersStepsPreview",
            ),
        )
    }
}
