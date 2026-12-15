package com.ivy.data.db

import androidx.room.Room
import androidx.room.testing.MigrationTestHelper
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.ivy.data.db.migration.Migration123to124_LoanIncludeDateTime
import com.ivy.data.db.migration.Migration124to125_LoanEditDateTime
import com.ivy.data.db.migration.Migration126to127_LoanRecordType
import com.ivy.data.db.migration.Migration129to130_LoanIncludeNote
import com.ivy.data.db.migration.Migration130to131_DropSyncColumns
import com.ivy.data.model.LoanType
import io.kotest.matchers.shouldBe
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.util.UUID

@RunWith(AndroidJUnit4::class)
class IvyRoomDatabaseMigrationTest {

    @get:Rule
    val helper: MigrationTestHelper = MigrationTestHelper(
        InstrumentationRegistry.getInstrumentation(),
        IvyRoomDatabase::class.java,
        listOf(IvyRoomDatabase.DeleteSEMigration()),
        FrameworkSQLiteOpenHelperFactory()
    )

    @Test
    fun migrate130to131_DropSyncColumns() {
        // given
        val liveAccount = UUID.randomUUID().toString()
        val liveTransaction = UUID.randomUUID().toString()
        val tagId = UUID.randomUUID().toString()
        helper.createDatabase(TestDb, 130).apply {
            execSQL(
                "INSERT INTO accounts (name, currency, color, icon, orderNum, includeInBalance, " +
                    "isSynced, isDeleted, id) VALUES ('Cash', 'EUR', 1, NULL, 1.0, 1, 1, 0, '$liveAccount')"
            )
            execSQL(
                "INSERT INTO accounts (name, currency, color, icon, orderNum, includeInBalance, " +
                    "isSynced, isDeleted, id) VALUES ('Gone', 'EUR', 1, NULL, 2.0, 1, 0, 1, '${UUID.randomUUID()}')"
            )
            execSQL(
                "INSERT INTO transactions (accountId, type, amount, title, dateTime, isSynced, " +
                    "isDeleted, id) VALUES ('$liveAccount', 'EXPENSE', 12.5, 'Coffee', 1700000000000, 1, 0, " +
                    "'$liveTransaction')"
            )
            execSQL(
                "INSERT INTO planned_payment_rules (oneTime, type, accountId, amount, isSynced, " +
                    "isDeleted, id) VALUES (1, 'EXPENSE', '$liveAccount', 5.0, 0, 1, '${UUID.randomUUID()}')"
            )
            execSQL(
                "INSERT INTO tags (id, name, description, color, icon, orderNum, dateTime, " +
                    "isDeleted, lastSyncedTime) VALUES ('$tagId', 'Food', NULL, 2, NULL, 1.0, 1, 0, 0)"
            )
            execSQL(
                "INSERT INTO tags_association (tagId, associatedId, lastSyncedTime, isDeleted) " +
                    "VALUES ('$tagId', '$liveTransaction', 0, 0)"
            )
            execSQL(
                "INSERT INTO users (email, authProviderType, firstName, lastName, profilePicture, " +
                    "color, testUser, id) VALUES ('a@b.c', 'GOOGLE', 'A', NULL, NULL, 1, 0, '${UUID.randomUUID()}')"
            )
            execSQL(
                "INSERT INTO settings (theme, currency, bufferAmount, name, isSynced, isDeleted, id) " +
                    "VALUES ('DARK', 'EUR', 100.0, 'Ivy', 0, 0, '${UUID.randomUUID()}')"
            )
            close()
        }

        // when
        // The settings table is left for DataStoreSettingsStore to copy and drop.
        val newDb = helper.runMigrationsAndValidate(
            TestDb,
            131,
            false,
            Migration130to131_DropSyncColumns()
        )

        // then
        newDb.query("SELECT id, name FROM accounts").use {
            it.count shouldBe 1
            it.moveToFirst()
            it.getString(0) shouldBe liveAccount
            it.getString(1) shouldBe "Cash"
        }
        newDb.query("SELECT id, title, amount FROM transactions").use {
            it.moveToFirst() shouldBe true
            it.getString(0) shouldBe liveTransaction
            it.getString(1) shouldBe "Coffee"
            it.getDouble(2) shouldBe 12.5
        }
        newDb.query("SELECT COUNT(*) FROM planned_payment_rules").use {
            it.moveToFirst()
            it.getInt(0) shouldBe 0
        }
        newDb.query("SELECT tagId, associatedId FROM tags_association").use {
            it.moveToFirst() shouldBe true
            it.getString(0) shouldBe tagId
            it.getString(1) shouldBe liveTransaction
        }
        newDb.query("SELECT name FROM sqlite_master WHERE type = 'table' AND name = 'users'").use {
            it.count shouldBe 0
        }
        newDb.query("SELECT currency FROM settings").use {
            it.moveToFirst() shouldBe true
            it.getString(0) shouldBe "EUR"
        }
        newDb.close()
    }

    @Test
    fun migrate130to131_DropsSoftDeletedRowsFromEveryTable() {
        // given: one live and one soft-deleted row in each table whose queries lost `isDeleted = 0`
        val loanId = UUID.randomUUID().toString()
        helper.createDatabase(TestDb, 130).apply {
            for ((name, deleted) in listOf("Live" to 0, "Deleted" to 1)) {
                execSQL(
                    "INSERT INTO categories (name, color, icon, orderNum, isSynced, isDeleted, id) " +
                        "VALUES ('$name', 1, NULL, 1.0, 0, $deleted, '${UUID.randomUUID()}')"
                )
                execSQL(
                    "INSERT INTO budgets (name, amount, categoryIdsSerialized, accountIdsSerialized, orderId, " +
                        "isSynced, isDeleted, id) VALUES ('$name', 10.0, NULL, NULL, 1.0, 0, $deleted, " +
                        "'${UUID.randomUUID()}')"
                )
                execSQL(
                    "INSERT INTO loans (name, amount, type, color, icon, orderNum, accountId, isSynced, " +
                        "isDeleted, dateTime, note, id) VALUES ('$name', 10.0, 'BORROW', 1, NULL, 1.0, NULL, 0, " +
                        "$deleted, NULL, NULL, '${if (deleted == 0) loanId else UUID.randomUUID()}')"
                )
                execSQL(
                    "INSERT INTO loan_records (loanId, amount, note, dateTime, interest, accountId, " +
                        "convertedAmount, loanRecordType, isSynced, isDeleted, id) VALUES ('$loanId', 5.0, " +
                        "'$name', 1700000000000, 0, NULL, NULL, 'DECREASE', 0, $deleted, '${UUID.randomUUID()}')"
                )
                execSQL(
                    "INSERT INTO tags (id, name, description, color, icon, orderNum, dateTime, isDeleted, " +
                        "lastSyncedTime) VALUES ('${UUID.randomUUID()}', '$name', NULL, 1, NULL, 1.0, 1, $deleted, 0)"
                )
            }
            close()
        }

        // when
        val newDb = helper.runMigrationsAndValidate(TestDb, 131, false, Migration130to131_DropSyncColumns())

        // then
        for (query in listOf(
            "SELECT name FROM categories",
            "SELECT name FROM budgets",
            "SELECT name FROM loans",
            "SELECT note FROM loan_records",
            "SELECT name FROM tags",
        )) {
            newDb.query(query).use {
                it.count shouldBe 1
                it.moveToFirst()
                it.getString(0) shouldBe "Live"
            }
        }
        newDb.close()
    }

    @Test
    fun migrate129to130_LoanIncludeNote() {
        helper.createDatabase(TestDb, 129).apply {
            val insertSql = """
                INSERT INTO loans (name, amount, type, color, icon, orderNum, accountId, isSynced, isDeleted, dateTime, id) 
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);
            """.trimIndent()

            val preparedStatement = compileStatement(insertSql).apply {
                // Bind values
                bindString(1, "Loan 1")
                bindDouble(2, 123.50)
                bindString(3, LoanType.BORROW.name) // Assuming you store enum as name
                bindLong(4, 13)
                bindString(5, "ic")
                bindDouble(6, 3.14)
                bindString(7, UUID.randomUUID().toString())
                bindLong(8, 1)
                bindLong(9, 0)
                bindString(10, "")
                bindString(11, UUID.randomUUID().toString())
            }
            preparedStatement.executeInsert()
            close()
        }

        val newDb = helper.runMigrationsAndValidate(
            TestDb,
            130,
            true,
            Migration129to130_LoanIncludeNote()
        )

        newDb.query("SELECT * FROM loans").apply {
            moveToFirst() shouldBe true
            getString(0) shouldBe "Loan 1"
            getDouble(1) shouldBe 123.50
            getString(2) shouldBe LoanType.BORROW.name
        }
        newDb.close()
    }

    @Test
    fun migrate123to125_LoanDateTime() {
        // given
        helper.createDatabase(TestDb, 123).apply {
            // Database has schema version 1. Insert some data using SQL queries.
            // You can't use DAO classes because they expect the latest schema.
            val insertSql = """
                INSERT INTO loans (name, amount, type, color, icon, orderNum, accountId, isSynced, isDeleted, id) 
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?);
            """.trimIndent()

            // Assuming you have an instance of LoanEntity named loanEntity
            val preparedStatement = compileStatement(insertSql).apply {
                // Bind the values from your LoanEntity instance to the prepared statement
                bindString(1, "Loan 1")
                bindDouble(2, 123.50)
                bindString(3, LoanType.BORROW.name) // Assuming you store enum as name
                bindLong(4, 13)
                bindString(5, "ic")
                bindDouble(6, 3.14)
                bindString(7, UUID.randomUUID().toString())
                bindLong(8, 1)
                bindLong(9, 0)
                bindString(10, UUID.randomUUID().toString())
            }
            preparedStatement.executeInsert()
            close()
        }

        // when
        helper.runMigrationsAndValidate(
            TestDb,
            124,
            true,
            Migration123to124_LoanIncludeDateTime()
        )
        val newDb = helper.runMigrationsAndValidate(
            TestDb,
            125,
            true,
            Migration124to125_LoanEditDateTime()
        )

        // then
        newDb.query("SELECT * FROM loans").apply {
            moveToFirst() shouldBe true
            getString(0) shouldBe "Loan 1"
            getDouble(1) shouldBe 123.50
            getString(2) shouldBe LoanType.BORROW.name
        }
        newDb.close()
    }

    @Test
    fun migrate126to127_LoanRecordType() {
        // given
        val loanId = UUID.randomUUID().toString()
        val noteString = "here is your note"
        helper.createDatabase(TestDb, 126).apply {
            // Database has schema version 1. Insert some data using SQL queries.
            // You can't use DAO classes because they expect the latest schema.
            val insertSql = """
                INSERT INTO loan_records (loanId, amount, note, dateTime, interest, accountId, convertedAmount, isSynced, isDeleted, id) 
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?);
            """.trimIndent()
            // Assuming you have an instance of LoanRecordEntity named loanRecordEntity
            val preparedStatement = compileStatement(insertSql).apply {
                // Bind the values from your LoanRecordEntity instance to the prepared statement
                bindString(1, loanId)
                bindDouble(2, 123.50)
                bindString(3, noteString)
                bindString(4, "this will fail, LocalDateTimeNeeded")
                bindLong(5, 0) // interest
                bindString(6, UUID.randomUUID().toString())
                bindDouble(7, 3.14) // convertedAmount
                bindLong(8, 1)
                bindLong(9, 0)
                bindString(10, UUID.randomUUID().toString())
            }
            preparedStatement.executeInsert()
            close()
        }

        // when
        val newDb = helper.runMigrationsAndValidate(
            TestDb,
            127,
            true,
            Migration126to127_LoanRecordType()
        )

        // then
        newDb.query("SELECT * FROM loan_records").apply {
            moveToFirst() shouldBe true
            getString(0) shouldBe loanId
            getDouble(1) shouldBe 123.50
            getString(2) shouldBe noteString
            getString(10) shouldBe "DECREASE"
        }
        newDb.close()
    }

    @Test
    fun migrateAll() {
        // given:
        // Create earliest version of the database:
        // for Ivy Wallet versions below 106 are broken :/
        helper.createDatabase(TestDb, 106).apply {
            close()
        }

        // then:
        // Open latest version of the database.
        // Room validates and executes all migrations.
        Room.databaseBuilder(
            InstrumentationRegistry.getInstrumentation().targetContext,
            IvyRoomDatabase::class.java,
            TestDb
        ).addMigrations(*IvyRoomDatabase.migrations()).build().apply {
            openHelper.writableDatabase.close()
        }
    }

    companion object {
        private const val TestDb = "migration-test"
    }
}
