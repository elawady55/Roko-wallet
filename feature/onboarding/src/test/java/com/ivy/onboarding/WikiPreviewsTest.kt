package com.ivy.onboarding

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
            WikiPreview("OnboardingAccounts", "com.ivy.onboarding.steps.OnboardingAccountsKt", "Preview_Accounts"),
            WikiPreview("OnboardingCategories", "com.ivy.onboarding.steps.OnboardingCategoriesKt", "Preview_Empty"),
            WikiPreview("OnboardingPrivacyTC", "com.ivy.onboarding.steps.archived.OnboardingPrivacyTCKt", "Preview"),
            WikiPreview(
                "OnboardingProgressSlider",
                "com.ivy.onboarding.components.OnboardingProgressSliderKt",
                "OnboardingProgressSliderPreview",
            ),
            WikiPreview("OnboardingSetCurrency", "com.ivy.onboarding.steps.OnboardingSetCurrencyKt", "Preview"),
            WikiPreview("OnboardingSetName", "com.ivy.onboarding.steps.archived.OnboardingSetNameKt", "Preview"),
            WikiPreview("OnboardingSplashLogin", "com.ivy.onboarding.steps.OnboardingSplashLoginKt", "Preview"),
            WikiPreview("OnboardingToolbar", "com.ivy.onboarding.components.OnboardingToolbarKt", "Preview"),
            WikiPreview("OnboardingType", "com.ivy.onboarding.steps.OnboardingTypeKt", "Preview"),
            WikiPreview("Suggestions", "com.ivy.onboarding.components.SuggestionsKt", "Preview"),
        )
    }
}
