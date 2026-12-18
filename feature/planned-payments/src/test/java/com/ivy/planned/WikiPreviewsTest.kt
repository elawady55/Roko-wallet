package com.ivy.planned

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
            WikiPreview("EditPlannedScreen", "com.ivy.planned.edit.EditPlannedScreenKt", "Preview"),
            WikiPreview("RecurringRule", "com.ivy.planned.edit.RecurringRuleKt", "Preview_Repeat"),
            WikiPreview("RecurringRuleModal", "com.ivy.planned.edit.RecurringRuleModalKt", "Preview_oneTime"),
            WikiPreview("PlannedPaymentCard", "com.ivy.planned.list.PlannedPaymentCardKt", "Preview_recurring"),
            WikiPreview(
                "PlannedPaymentsBottomBar",
                "com.ivy.planned.list.PlannedPaymentsBottomBarKt",
                "PreviewBottomBar",
            ),
            WikiPreview(
                "PlannedPaymentsLazyColumn",
                "com.ivy.planned.list.PlannedPaymentsLazyColumnKt",
                "PlannedPaymentsLazyColumnPreview",
            ),
            WikiPreview("PlannedPaymentsScreen", "com.ivy.planned.list.PlannedPaymentsScreenKt", "Preview"),
        )
    }
}
