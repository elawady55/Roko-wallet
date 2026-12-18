package com.ivy.budgets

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
            WikiPreview("BudgetBattery", "com.ivy.budgets.BudgetBatteryKt", "BudgetBatteryPreview"),
            WikiPreview("BudgetBottomBar", "com.ivy.budgets.BudgetBottomBarKt", "PreviewBottomBar"),
            WikiPreview("BudgetModal", "com.ivy.budgets.BudgetModalKt", "Preview_create"),
            WikiPreview("BudgetScreen", "com.ivy.budgets.BudgetScreenKt", "BudgetScreenPreview"),
        )
    }
}
