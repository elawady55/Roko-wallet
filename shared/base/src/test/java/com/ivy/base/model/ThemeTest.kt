package com.ivy.base.model

import io.kotest.matchers.shouldBe
import org.junit.Test

class ThemeTest {
    @Test
    fun `stored theme names map to themes`() {
        // Given / When / Then
        Theme.fromName("LIGHT") shouldBe Theme.LIGHT
        Theme.fromName("DARK") shouldBe Theme.DARK
        Theme.fromName("AUTO") shouldBe Theme.AUTO
    }

    @Test
    fun `removed AMOLED theme becomes dark`() {
        // Given
        val storedName = "AMOLED_DARK"

        // When
        val theme = Theme.fromName(storedName)

        // Then
        theme shouldBe Theme.DARK
    }

    @Test
    fun `unknown theme name follows the system`() {
        // When
        val theme = Theme.fromName("SOMETHING_ELSE")

        // Then
        theme shouldBe Theme.AUTO
    }
}
