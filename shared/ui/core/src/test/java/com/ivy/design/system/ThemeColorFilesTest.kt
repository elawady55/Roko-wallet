package com.ivy.design.system

import io.kotest.matchers.collections.shouldContainExactlyInAnyOrder
import io.kotest.matchers.shouldBe
import org.junit.Test
import java.io.File

class ThemeColorFilesTest {
    private val valuesDir = File("src/main/res/values")

    private fun colorNames(variant: String): List<String> {
        val file = File(valuesDir, "colors_theme_$variant.xml")
        return Regex("""<color name="${variant}_([a-z_]+)">""")
            .findAll(file.readText())
            .map { it.groupValues[1] }
            .toList()
    }

    @Test
    fun `every theme variant has a color file`() {
        // Given
        val variants = ThemeVariant.entries.map { it.name.lowercase() }

        // When
        val missing = variants.filterNot { File(valuesDir, "colors_theme_$it.xml").exists() }

        // Then
        missing shouldBe emptyList()
    }

    @Test
    fun `every theme variant defines the same colors as light`() {
        // Given
        val expected = colorNames("light")

        // When / Then
        ThemeVariant.entries.map { it.name.lowercase() }.forEach { variant ->
            colorNames(variant) shouldContainExactlyInAnyOrder expected
        }
    }
}
