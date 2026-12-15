package com.ivy.domain.logic

import com.ivy.data.repository.TransactionRepository
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.util.UUID

class SmartTitleSuggestionsLogicTest {
    private val repository = mockk<TransactionRepository>()
    private val logic = SmartTitleSuggestionsLogic(repository)
    private val category = UUID.randomUUID()
    private val account = UUID.randomUUID()

    @Test
    fun `title matches come first, most used first, capitalized and without the typed title`() = runTest {
        // Given
        coEvery { repository.findTitlesStartingWith("Co") } returns listOf("coffee", "cola", "co", " ", "coffee")
        coEvery { repository.countByTitlePattern("Coffee%") } returns 5
        coEvery { repository.countByTitlePattern("Cola%") } returns 9
        coEvery { repository.countByTitlePattern("Co%") } returns 1

        // When
        val result = logic.suggest(title = "Co", categoryId = null, accountId = null)

        // Then
        result.toList() shouldBe listOf("Cola", "Coffee")
    }

    @Test
    fun `category titles follow title matches and account titles fill up the rest`() = runTest {
        // Given
        coEvery { repository.findTitlesStartingWith("gr") } returns listOf("groceries")
        coEvery { repository.countByTitlePattern(any()) } returns 1
        coEvery { repository.findTitlesByCategory(category) } returns listOf("groceries", "market", "bakery")
        coEvery { repository.countByTitlePatternAndCategory("Market", category) } returns 2
        coEvery { repository.countByTitlePatternAndCategory("Bakery", category) } returns 7
        coEvery { repository.findTitlesByAccount(account) } returns listOf("rent")
        coEvery { repository.countByTitlePatternAndAccount(any(), account) } returns 1

        // When
        val result = logic.suggest(title = "gr", categoryId = category, accountId = account)

        // Then
        result.toList() shouldBe listOf("Groceries", "Bakery", "Market", "Rent")
    }

    @Test
    fun `account titles are skipped once there are enough suggestions`() = runTest {
        // Given
        val many = (1..SUGGESTIONS_LIMIT).map { "title $it" }
        coEvery { repository.findTitlesByCategory(category) } returns many
        coEvery { repository.countByTitlePatternAndCategory(any(), category) } returns 1

        // When
        val result = logic.suggest(title = null, categoryId = category, accountId = account)

        // Then
        result.size shouldBe SUGGESTIONS_LIMIT
        coVerify(exactly = 0) { repository.findTitlesByAccount(any()) }
    }
}
