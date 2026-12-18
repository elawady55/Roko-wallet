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
            WikiPreview("OnboardingScreen", "com.ivy.onboarding.OnboardingScreenKt", "OnboardingScreenPreview"),
            WikiPreview(
                "OnboardingProgressSlider",
                "com.ivy.onboarding.components.OnboardingProgressSliderKt",
                "OnboardingProgressSliderPreview",
            ),
            WikiPreview("OnboardingToolbar", "com.ivy.onboarding.components.OnboardingToolbarKt", "Preview"),
            WikiPreview("Suggestions", "com.ivy.onboarding.components.SuggestionsKt", "Preview"),
            WikiPreview("OnboardingAccounts", "com.ivy.onboarding.steps.OnboardingAccountsKt", "Preview_Accounts"),
            WikiPreview("OnboardingCategories", "com.ivy.onboarding.steps.OnboardingCategoriesKt", "Preview_Empty"),
            WikiPreview("OnboardingSetCurrency", "com.ivy.onboarding.steps.OnboardingSetCurrencyKt", "Preview"),
            WikiPreview("OnboardingSplashLogin", "com.ivy.onboarding.steps.OnboardingSplashLoginKt", "Preview"),
            WikiPreview("OnboardingType", "com.ivy.onboarding.steps.OnboardingTypeKt", "Preview"),
            WikiPreview("OnboardingPrivacyTC", "com.ivy.onboarding.steps.archived.OnboardingPrivacyTCKt", "Preview"),
            WikiPreview("OnboardingSetName", "com.ivy.onboarding.steps.archived.OnboardingSetNameKt", "Preview"),
        )
    }
}
