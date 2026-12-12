package com.ivy.legacy.domain.deprecated.logic

import com.ivy.data.model.Budget
import com.ivy.data.model.BudgetId
import com.ivy.data.repository.BudgetRepository
import com.ivy.wallet.domain.deprecated.logic.model.CreateBudgetData
import com.ivy.wallet.domain.pure.util.nextOrderNum
import java.util.UUID
import javax.inject.Inject

class BudgetCreator @Inject constructor(
    private val budgetRepository: BudgetRepository,
) {
    suspend fun createBudget(
        data: CreateBudgetData,
        onRefreshUI: suspend (Budget) -> Unit
    ) {
        val budget = Budget(
            id = BudgetId(UUID.randomUUID()),
            name = data.name,
            amount = data.amount,
            categoryIds = data.categoryIds,
            accountIds = data.accountIds,
            orderNum = budgetRepository.findMaxOrderNum().nextOrderNum(),
        )
        budgetRepository.save(budget)
        onRefreshUI(budget)
    }

    suspend fun editBudget(
        updatedBudget: Budget,
        onRefreshUI: suspend (Budget) -> Unit
    ) {
        budgetRepository.save(updatedBudget)
        onRefreshUI(updatedBudget)
    }

    suspend fun deleteBudget(
        budget: Budget,
        onRefreshUI: suspend () -> Unit
    ) {
        budgetRepository.deleteById(budget.id)
        onRefreshUI()
    }
}
