package com.ivy.wallet.domain.deprecated.logic

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.toArgb
import arrow.core.raise.either
import com.ivy.base.resource.ResourceProvider
import com.ivy.data.model.Account
import com.ivy.data.model.AccountId
import com.ivy.data.model.Category
import com.ivy.data.model.CategoryId
import com.ivy.data.model.primitive.AssetCode
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.IconAsset
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.repository.AccountRepository
import com.ivy.data.repository.CategoryRepository
import com.ivy.data.repository.CurrencyRepository
import com.ivy.design.system.colors.ItemColors.Blue
import com.ivy.design.system.colors.ItemColors.Blue2
import com.ivy.design.system.colors.ItemColors.Blue2Light
import com.ivy.design.system.colors.ItemColors.Blue3
import com.ivy.design.system.colors.ItemColors.BlueDark
import com.ivy.design.system.colors.ItemColors.BlueLight
import com.ivy.design.system.colors.ItemColors.Green
import com.ivy.design.system.colors.ItemColors.Green2
import com.ivy.design.system.colors.ItemColors.Green2Light
import com.ivy.design.system.colors.ItemColors.GreenLight
import com.ivy.design.system.colors.ItemColors.Ivy
import com.ivy.design.system.colors.ItemColors.IvyDark
import com.ivy.design.system.colors.ItemColors.IvyLight
import com.ivy.design.system.colors.ItemColors.Orange
import com.ivy.design.system.colors.ItemColors.Orange2
import com.ivy.design.system.colors.ItemColors.Orange3
import com.ivy.design.system.colors.ItemColors.Orange3Light
import com.ivy.design.system.colors.ItemColors.Purple1
import com.ivy.design.system.colors.ItemColors.Purple2
import com.ivy.design.system.colors.ItemColors.Red
import com.ivy.design.system.colors.ItemColors.Red3
import com.ivy.design.system.colors.ItemColors.Red3Light
import com.ivy.design.system.colors.ItemColors.RedLight
import com.ivy.design.system.colors.ItemColors.Yellow
import com.ivy.design.system.colors.ItemColors.YellowLight
import com.ivy.ui.R
import com.ivy.wallet.domain.deprecated.logic.model.CreateAccountData
import com.ivy.wallet.domain.deprecated.logic.model.CreateCategoryData
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import java.util.UUID
import javax.inject.Inject

class PreloadDataLogic @Inject constructor(
    private val resourceProvider: ResourceProvider,
    private val categoryRepository: CategoryRepository,
    private val accountRepository: AccountRepository,
    private val currencyRepository: CurrencyRepository,
) {
    private var categoryOrderNum = 0.0

    suspend fun preloadAccounts() {
        val baseCurrency = currencyRepository.getBaseCurrency()
        preloadAccount(R.string.cash, Green.toArgb(), "cash", 0.0, baseCurrency)
        preloadAccount(R.string.bank, IvyDark.toArgb(), "bank", 1.0, baseCurrency)
    }

    private suspend fun preloadAccount(
        @StringRes name: Int,
        color: Int,
        icon: String,
        orderNum: Double,
        baseCurrency: AssetCode,
    ) {
        val accountName = NotBlankTrimmedString.from(resourceProvider.getString(name)).getOrNull() ?: return
        accountRepository.save(
            Account(
                id = AccountId(UUID.randomUUID()),
                name = accountName,
                asset = baseCurrency,
                color = ColorInt(color),
                icon = IconAsset.from(icon).getOrNull(),
                includeInBalance = true,
                orderNum = orderNum,
            )
        )
    }

    fun accountSuggestions(baseCurrency: String): ImmutableList<CreateAccountData> =
        persistentListOf(
            CreateAccountData(
                name = resourceProvider.getString(R.string.cash),
                currency = baseCurrency,
                color = Green,
                icon = "cash",
                balance = 0.0
            ),
            CreateAccountData(
                name = resourceProvider.getString(R.string.bank),
                currency = baseCurrency,
                color = IvyDark,
                icon = "bank",
                balance = 0.0
            ),
            CreateAccountData(
                name = resourceProvider.getString(R.string.revoult),
                currency = baseCurrency,
                color = Blue,
                icon = "revolut",
                balance = 0.0
            ),
        )

    suspend fun preloadCategories() {
        categoryOrderNum = 0.0

        val categoriesToPreload = preloadCategoriesCreateData()

        for (createData in categoriesToPreload) {
            preloadCategory(createData)
        }
    }

    private fun preloadCategoriesCreateData() = listOf(
        CreateCategoryData(
            name = resourceProvider.getString(R.string.food_drinks),
            color = Green,
            icon = "fooddrink"
        ),

        CreateCategoryData(
            name = resourceProvider.getString(R.string.bills_fees),
            color = Red,
            icon = "bills"
        ),

        CreateCategoryData(
            name = resourceProvider.getString(R.string.transport),
            color = YellowLight,
            icon = "transport"
        ),

        CreateCategoryData(
            name = resourceProvider.getString(R.string.groceries),
            color = GreenLight,
            icon = "groceries"
        ),

        CreateCategoryData(
            name = resourceProvider.getString(R.string.entertainment),
            color = Orange,
            icon = "game"
        ),

        CreateCategoryData(
            name = resourceProvider.getString(R.string.shopping),
            color = Ivy,
            icon = "shopping"
        ),

        CreateCategoryData(
            name = resourceProvider.getString(R.string.gifts),
            color = RedLight,
            icon = "gift"
        ),

        CreateCategoryData(
            name = resourceProvider.getString(R.string.health),
            color = IvyLight,
            icon = "health"
        ),

        CreateCategoryData(
            name = resourceProvider.getString(R.string.investments),
            color = IvyDark,
            icon = "leaf"
        ),

        CreateCategoryData(
            name = resourceProvider.getString(R.string.loans),
            color = BlueDark,
            icon = "loan"
        ),
    )

    private suspend fun preloadCategory(
        data: CreateCategoryData,
    ) {
        val category: Category? = either {
            Category(
                name = NotBlankTrimmedString.from(data.name).bind(),
                color = ColorInt(data.color.toArgb()),
                icon = data.icon?.let(IconAsset::from)?.getOrNull(),
                orderNum = categoryOrderNum++,
                id = CategoryId(UUID.randomUUID()),
            )
        }.getOrNull()

        if (category != null) {
            categoryRepository.save(category)
        }
    }

    fun categorySuggestions(): ImmutableList<CreateCategoryData> = preloadCategoriesCreateData()
        .plus(
            listOf(
                CreateCategoryData(
                    name = resourceProvider.getString(R.string.car),
                    color = Blue3,
                    icon = "vehicle"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.work),
                    color = Blue2Light,
                    icon = "work"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.home_category),
                    color = Green2,
                    icon = "house"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.restaurant),
                    color = Orange3,
                    icon = "restaurant"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.family),
                    color = Red3Light,
                    icon = "family"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.social_life),
                    color = Blue2,
                    icon = "people"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.order_food),
                    color = Orange2,
                    icon = "orderfood2"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.travel),
                    color = BlueLight,
                    icon = "travel"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.fitness),
                    color = Purple2,
                    icon = "fitness"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.self_development),
                    color = Yellow,
                    icon = "selfdevelopment"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.clothes),
                    color = Green2Light,
                    icon = "clothes2"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.beauty),
                    color = Red3,
                    icon = "makeup"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.education),
                    color = Blue,
                    icon = "education"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.pet),
                    color = Orange3Light,
                    icon = "pet"
                ),

                CreateCategoryData(
                    name = resourceProvider.getString(R.string.sports),
                    color = Purple1,
                    icon = "sports"
                ),
            )
        ).toImmutableList()
}
