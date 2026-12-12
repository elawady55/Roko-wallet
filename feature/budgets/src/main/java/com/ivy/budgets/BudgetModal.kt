package com.ivy.budgets

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivy.common.AmountModal
import com.ivy.common.ModalAmountSection
import com.ivy.data.model.Account
import com.ivy.data.model.AccountId
import com.ivy.data.model.Budget
import com.ivy.data.model.BudgetId
import com.ivy.data.model.Category
import com.ivy.data.model.CategoryId
import com.ivy.data.model.primitive.ColorInt
import com.ivy.data.model.primitive.IconAsset
import com.ivy.data.model.primitive.NotBlankTrimmedString
import com.ivy.data.model.primitive.PositiveDouble
import com.ivy.design.system.IvyTheme
import com.ivy.design.system.colors.ItemColors.Green
import com.ivy.design.system.colors.ItemColors.Purple1Dark
import com.ivy.design.system.colors.ItemColors.Red3Light
import com.ivy.design.system.colors.toComposeColor
import com.ivy.legacy.utils.isNotNullOrBlank
import com.ivy.navigation.IvyWalletPreview
import com.ivy.ui.R
import com.ivy.ui.component.DeleteDialog
import com.ivy.ui.component.ItemIconSDefaultIcon
import com.ivy.ui.component.IvyFormSheet
import com.ivy.ui.component.SelectableChip
import com.ivy.ui.selectEndTextFieldValue
import com.ivy.wallet.domain.deprecated.logic.model.CreateBudgetData
import java.util.UUID

data class BudgetModalData(
    val budget: Budget?,

    val baseCurrency: String,
    val categories: List<Category>,
    val accounts: List<Account>,

    val id: UUID = UUID.randomUUID(),
    val autoFocusKeyboard: Boolean = true,
)

@Composable
fun BudgetModal(
    modal: BudgetModalData?,

    onCreate: (CreateBudgetData) -> Unit,
    onEdit: (Budget) -> Unit,
    onDelete: (Budget) -> Unit,
    dismiss: () -> Unit
) {
    val initialBudget = modal?.budget
    var nameTextFieldValue by remember(modal) {
        mutableStateOf(selectEndTextFieldValue(initialBudget?.name?.value))
    }
    var amount by remember(modal) {
        mutableDoubleStateOf(initialBudget?.amount?.value ?: 0.0)
    }
    var categoryIds by remember(modal) {
        mutableStateOf<List<UUID>>(modal?.budget?.categoryIds?.map { it.value } ?: emptyList())
    }
    var accountIds by remember(modal) {
        mutableStateOf<List<UUID>>(modal?.budget?.accountIds?.map { it.value } ?: emptyList())
    }

    var amountModalVisible by remember(modal) { mutableStateOf(false) }
    var deleteModalVisible by remember(modal) { mutableStateOf(false) }

    IvyFormSheet(
        visible = modal != null,
        title = if (modal?.budget != null) {
            stringResource(
                R.string.edit_budget
            )
        } else {
            stringResource(R.string.create_budget)
        },
        confirmText = if (modal?.budget != null) stringResource(R.string.save) else stringResource(R.string.add),
        confirmEnabled = nameTextFieldValue.text.isNotNullOrBlank() && amount > 0.0,
        dismiss = dismiss,
        onConfirm = {
            val name = NotBlankTrimmedString.from(nameTextFieldValue.text).getOrNull()
            val positiveAmount = PositiveDouble.from(amount).getOrNull()
            if (name != null && positiveAmount != null) {
                val budgetCategoryIds = categoryIds.map(::CategoryId)
                val budgetAccountIds = accountIds.map(::AccountId)
                if (initialBudget != null) {
                    onEdit(
                        initialBudget.copy(
                            name = name,
                            amount = positiveAmount,
                            categoryIds = budgetCategoryIds,
                            accountIds = budgetAccountIds,
                        )
                    )
                } else {
                    onCreate(
                        CreateBudgetData(
                            name = name,
                            amount = positiveAmount,
                            categoryIds = budgetCategoryIds,
                            accountIds = budgetAccountIds,
                        )
                    )
                }
            }

            dismiss()
        },
        extraActions = {
            if (initialBudget != null) {
                IconButton(
                    modifier = Modifier.testTag("modal_delete"),
                    onClick = { deleteModalVisible = true },
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_delete),
                        contentDescription = stringResource(R.string.delete),
                        tint = IvyTheme.extraColors.expense,
                    )
                }
            }
        },
    ) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .testTag("budget_name_input"),
            value = nameTextFieldValue,
            onValueChange = { nameTextFieldValue = it },
            label = { Text(stringResource(R.string.budget_name)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
        )

        Spacer(Modifier.height(24.dp))

        CategoriesRow(
            categories = modal?.categories ?: emptyList(),
            budgetCategoryIds = categoryIds,
            onSetBudgetCategoryIds = {
                categoryIds = it
            }
        )

        Spacer(Modifier.height(24.dp))

        ModalAmountSection(
            label = stringResource(R.string.budget_amount_uppercase),
            currency = modal?.baseCurrency ?: "",
            amount = amount,
            amountPaddingTop = 24.dp,
            amountPaddingBottom = 0.dp
        ) {
            amountModalVisible = true
        }
    }

    AmountModal(
        visible = amountModalVisible,
        currency = modal?.baseCurrency ?: "",
        initialAmount = amount,
        dismiss = { amountModalVisible = false }
    ) {
        amount = it
    }

    DeleteDialog(
        visible = deleteModalVisible,
        title = stringResource(R.string.confirm_deletion),
        description = stringResource(
            R.string.confirm_budget_deletion_warning,
            nameTextFieldValue.text
        ),
        dismiss = { deleteModalVisible = false }
    ) {
        if (initialBudget != null) {
            onDelete(initialBudget)
        }
        deleteModalVisible = false
        dismiss()
    }
}

@Composable
private fun CategoriesRow(
    categories: List<Category>,
    budgetCategoryIds: List<UUID>,

    onSetBudgetCategoryIds: (List<UUID>) -> Unit,
) {
    Text(
        modifier = Modifier.padding(start = 32.dp),
        text = determineBudgetType(budgetCategoryIds.size),
        style = MaterialTheme.typography.titleLarge.copy(
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )
    )

    Spacer(Modifier.height(16.dp))

    LazyRow(
        modifier = Modifier.testTag("budget_categories_row")
    ) {
        item {
            Spacer(Modifier.width(24.dp))
        }

        items(items = categories) { category ->
            SelectableChip(
                modifier = Modifier.padding(end = 12.dp),
                leadingIcon = { tint ->
                    ItemIconSDefaultIcon(
                        iconName = category.icon?.id,
                        defaultIcon = R.drawable.ic_custom_category_s,
                        tint = tint
                    )
                },
                text = category.name.value,
                selectedColor = category.color.value.toComposeColor().takeIf {
                    budgetCategoryIds.contains(category.id.value)
                }
            ) { selected ->
                if (selected) {
                    // remove category
                    onSetBudgetCategoryIds(budgetCategoryIds.filter { it != category.id.value })
                } else {
                    // add category
                    onSetBudgetCategoryIds(budgetCategoryIds.plus(category.id.value))
                }
            }
        }

        item {
            Spacer(Modifier.width(24.dp))
        }
    }
}

@Preview
@Composable
private fun Preview_create() {
    IvyWalletPreview {
        val cat1 = Category(
            name = NotBlankTrimmedString.unsafe("Science"),
            color = ColorInt(Purple1Dark.toArgb()),
            icon = IconAsset.unsafe("atom"),
            id = CategoryId(UUID.randomUUID()),
            orderNum = 0.0,
        )

        BudgetModal(
            modal = BudgetModalData(
                budget = null,
                baseCurrency = "BGN",
                categories = listOf(
                    cat1,
                    Category(
                        name = NotBlankTrimmedString.unsafe("Pet"),
                        color = ColorInt(Red3Light.toArgb()),
                        icon = IconAsset.unsafe("pet"),
                        id = CategoryId(UUID.randomUUID()),
                        orderNum = 0.0,
                    ),
                    Category(
                        name = NotBlankTrimmedString.unsafe("Home"),
                        color = ColorInt(Green.toArgb()),
                        icon = null,
                        id = CategoryId(UUID.randomUUID()),
                        orderNum = 0.0,
                    ),
                ),
                accounts = emptyList()
            ),
            onCreate = {},
            onEdit = {},
            onDelete = {}
        ) {
        }
    }
}

@Preview
@Composable
@Suppress("MagicNumber")
private fun Preview_edit() {
    IvyWalletPreview {
        val cat1 = Category(
            name = NotBlankTrimmedString.unsafe("Science"),
            color = ColorInt(Purple1Dark.toArgb()),
            icon = IconAsset.unsafe("atom"),
            id = CategoryId(UUID.randomUUID()),
            orderNum = 0.0,
        )

        BudgetModal(
            modal = BudgetModalData(
                budget = Budget(
                    id = BudgetId(UUID.randomUUID()),
                    name = NotBlankTrimmedString.unsafe("Shopping"),
                    amount = PositiveDouble.unsafe(1250.0),
                    categoryIds = emptyList(),
                    accountIds = emptyList(),
                    orderNum = 0.0,
                ),
                baseCurrency = "BGN",
                categories = listOf(
                    cat1,
                    Category(
                        name = NotBlankTrimmedString.unsafe("Pet"),
                        color = ColorInt(Red3Light.toArgb()),
                        icon = IconAsset.unsafe("pet"),
                        id = CategoryId(UUID.randomUUID()),
                        orderNum = 0.0,
                    ),
                    Category(
                        name = NotBlankTrimmedString.unsafe("Home"),
                        color = ColorInt(Green.toArgb()),
                        icon = null,
                        id = CategoryId(UUID.randomUUID()),
                        orderNum = 0.0,
                    ),
                ),
                accounts = emptyList()
            ),
            onCreate = {},
            onEdit = {},
            onDelete = {}
        ) {
        }
    }
}
