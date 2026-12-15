package com.ivy.common.logic

import com.ivy.base.resource.ResourceProvider
import com.ivy.data.model.Account
import com.ivy.data.model.Category
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.CategoryRepository
import com.ivy.data.repository.CurrencyRepository
import com.ivy.ui.R
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import kotlinx.coroutines.test.runTest
import org.junit.Test

class PreloadDataLogicTest {
    private val resources = mockk<ResourceProvider> {
        every { getString(any()) } answers { "string-${firstArg<Int>()}" }
    }
    private val savedAccounts = mutableListOf<Account>()
    private val savedCategories = mutableListOf<Category>()
    private val logic = PreloadDataLogic(
        resourceProvider = resources,
        categoryRepository = mockk<CategoryRepository> { coEvery { save(capture(savedCategories)) } just runs },
        accountRepository = mockk<AccountRepository> { coEvery { save(capture(savedAccounts)) } just runs },
        currencyRepository = mockk<CurrencyRepository> {
            coEvery { getBaseCurrency() } returns AssetCode.unsafe("EUR")
        },
    )

    @Test
    fun `preloaded accounts are cash and bank in the base currency`() = runTest {
        // Given / When
        logic.preloadAccounts()

        // Then
        savedAccounts.map { it.name.value } shouldBe listOf("string-${R.string.cash}", "string-${R.string.bank}")
        savedAccounts.map { it.asset.code } shouldBe listOf("EUR", "EUR")
        savedAccounts.map { it.orderNum } shouldBe listOf(0.0, 1.0)
        savedAccounts.all { it.includeInBalance } shouldBe true
    }

    @Test
    fun `preloaded categories are the first 10 suggestions, in order`() = runTest {
        // Given
        val suggestions = logic.categorySuggestions().take(10)

        // When
        logic.preloadCategories()

        // Then
        savedCategories shouldHaveSize 10
        logic.categorySuggestions().size shouldBe 25
        savedCategories.map { it.name.value } shouldBe suggestions.map { it.name }
        savedCategories.map { it.orderNum } shouldBe suggestions.indices.map { it.toDouble() }
    }

    @Test
    fun `account suggestions use the given base currency`() {
        // Given / When
        val suggestions = logic.accountSuggestions(baseCurrency = "JPY")

        // Then
        suggestions.first().currency shouldBe "JPY"
    }
}
