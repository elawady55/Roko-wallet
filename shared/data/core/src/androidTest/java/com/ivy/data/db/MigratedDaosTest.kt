package com.ivy.data.db

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.ivy.base.model.TransactionType
import com.ivy.data.db.entity.BudgetEntity
import com.ivy.data.db.entity.LoanEntity
import com.ivy.data.db.entity.LoanRecordEntity
import com.ivy.data.db.entity.PlannedPaymentRuleEntity
import com.ivy.data.db.entity.TagAssociationEntity
import com.ivy.data.db.entity.TagEntity
import com.ivy.data.model.LoanType
import io.kotest.matchers.shouldBe
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.time.Instant
import java.util.UUID

/** Queries changed when the sync columns (`isDeleted`, `isSynced`) were dropped in v131. */
@RunWith(AndroidJUnit4::class)
class MigratedDaosTest {
    private lateinit var db: IvyRoomDatabase

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, IvyRoomDatabase::class.java).build()
    }

    @After
    fun tearDown() {
        db.close()
    }

    private fun rule(accountId: UUID, amount: Double, oneTime: Boolean, startDate: Instant) =
        PlannedPaymentRuleEntity(
            startDate = startDate,
            intervalN = if (oneTime) null else 1,
            intervalType = null,
            oneTime = oneTime,
            type = TransactionType.EXPENSE,
            accountId = accountId,
            amount = amount,
        )

    @Test
    fun plannedPaymentRulesAreOrderedFilteredCountedAndDeletedByAccount() = runTest {
        // Given
        val account = UUID.randomUUID()
        val other = UUID.randomUUID()
        val small = rule(account, 10.0, oneTime = true, startDate = Instant.parse("2024-01-01T00:00:00Z"))
        val bigLate = rule(account, 50.0, oneTime = false, startDate = Instant.parse("2024-03-01T00:00:00Z"))
        val bigEarly = rule(other, 50.0, oneTime = false, startDate = Instant.parse("2024-02-01T00:00:00Z"))
        db.writePlannedPaymentRuleDao.saveMany(listOf(small, bigLate, bigEarly))

        // When / Then
        db.plannedPaymentRuleDao.findAll().map { it.id } shouldBe listOf(bigEarly.id, bigLate.id, small.id)
        db.plannedPaymentRuleDao.findAllByOneTime(true).map { it.id } shouldBe listOf(small.id)
        db.plannedPaymentRuleDao.countPlannedPayments() shouldBe 3L

        // When: deleting an account's rules removes the rows (no soft delete anymore)
        db.writePlannedPaymentRuleDao.deleteByAccountId(account)

        // Then
        db.plannedPaymentRuleDao.findAll().map { it.id } shouldBe listOf(bigEarly.id)
        db.plannedPaymentRuleDao.findById(small.id) shouldBe null
    }

    @Test
    fun loanRecordsAreNewestFirstPerLoan() = runTest {
        // Given
        val loan = LoanEntity(name = "Car", amount = 100.0, type = LoanType.BORROW, color = 0, orderNum = 0.0)
        db.writeLoanDao.save(loan)
        val older = LoanRecordEntity(loanId = loan.id, amount = 10.0, dateTime = Instant.parse("2024-01-01T00:00:00Z"))
        val newer = LoanRecordEntity(loanId = loan.id, amount = 20.0, dateTime = Instant.parse("2024-02-01T00:00:00Z"))
        val otherLoan = LoanRecordEntity(
            loanId = UUID.randomUUID(),
            amount = 5.0,
            dateTime = Instant.parse("2024-03-01T00:00:00Z"),
        )
        db.writeLoanRecordDao.saveMany(listOf(older, newer, otherLoan))

        // When / Then
        db.loanRecordDao.findAllByLoanId(loan.id).map { it.id } shouldBe listOf(newer.id, older.id)
        db.loanRecordDao.findAll().size shouldBe 3
        db.loanDao.findAll().single().id shouldBe loan.id
        db.loanDao.findMaxOrderNum() shouldBe 0.0
    }

    @Test
    fun budgetsAreOrderedAndMaxOrderIsNullWhenEmpty() = runTest {
        // Given
        db.budgetDao.findMaxOrderNum() shouldBe null
        val second = BudgetEntity(
            name = "Rent",
            amount = 500.0,
            categoryIdsSerialized = null,
            accountIdsSerialized = null,
            orderId = 2.0
        )
        val first = BudgetEntity(
            name = "Food",
            amount = 200.0,
            categoryIdsSerialized = null,
            accountIdsSerialized = null,
            orderId = 1.0
        )
        db.writeBudgetDao.saveMany(listOf(second, first))

        // When / Then
        db.budgetDao.findAll().map { it.name } shouldBe listOf("Food", "Rent")
        db.budgetDao.findMaxOrderNum() shouldBe 2.0
    }

    @Test
    fun tagsAreFoundByTheTransactionsTheyAreAttachedTo() = runTest {
        // Given
        val food = TagEntity(
            id = UUID.randomUUID(),
            name = "Food",
            description = null,
            color = 1,
            icon = null,
            orderNum = 1.0,
            dateTime = Instant.parse("2024-01-01T00:00:00Z"),
        )
        val work = TagEntity(
            id = UUID.randomUUID(),
            name = "Work",
            description = null,
            color = 2,
            icon = null,
            orderNum = 2.0,
            dateTime = Instant.parse("2024-01-01T00:00:00Z"),
        )
        db.writeTagDao.save(listOf(food, work))
        val trn1 = UUID.randomUUID()
        val trn2 = UUID.randomUUID()
        db.writeTagAssociationDao.save(
            listOf(
                TagAssociationEntity(tagId = food.id, associatedId = trn1),
                TagAssociationEntity(tagId = work.id, associatedId = trn1),
                TagAssociationEntity(tagId = food.id, associatedId = trn2),
            )
        )

        // When
        val byTransaction = db.tagDao.findTagsByAssociatedIds(listOf(trn1, trn2))
        val byTag = db.tagAssociationDao.findByAllAssociatedIdForTagId(listOf(food.id))

        // Then
        byTransaction[trn1].orEmpty().map { it.name }.sorted() shouldBe listOf("Food", "Work")
        byTransaction[trn2].orEmpty().map { it.name } shouldBe listOf("Food")
        byTag[food.id].orEmpty().map { it.associatedId }.toSet() shouldBe setOf(trn1, trn2)
    }
}
