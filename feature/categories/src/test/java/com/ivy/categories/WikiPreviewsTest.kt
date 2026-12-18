package com.ivy.categories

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
            WikiPreview("CategoriesBottomBar", "com.ivy.categories.CategoriesBottomBarKt", "PreviewBottomBar"),
            WikiPreview("AddedSpent", "com.ivy.categories.CategoriesScreenKt", "AddedSpentPreview"),
            WikiPreview("SortModal", "com.ivy.categories.CategoriesScreenKt", "SortModalPreview"),
        )
    }
}
