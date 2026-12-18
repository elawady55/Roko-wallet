package com.ivy.disclaimer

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
            WikiPreview(
                "AcceptTermsText",
                "com.ivy.disclaimer.composables.AcceptTermsTextKt",
                "AcceptTermsTextPreview",
            ),
            WikiPreview("AgreeButton", "com.ivy.disclaimer.composables.AgreeButtonKt", "AgreeButtonPreview"),
            WikiPreview(
                "AgreementCheckBox",
                "com.ivy.disclaimer.composables.AgreementCheckBoxKt",
                "AgreementCheckBoxPreview",
            ),
            WikiPreview(
                "DisclaimerTopAppBar",
                "com.ivy.disclaimer.composables.DisclaimerTopAppBarKt",
                "DisclaimerTopAppBarPreview",
            ),
        )
    }
}
