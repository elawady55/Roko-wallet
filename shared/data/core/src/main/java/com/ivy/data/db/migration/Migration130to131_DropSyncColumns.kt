package com.ivy.data.db.migration

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/**
 * Removes what was left of cloud sync:
 * - drops rows still flagged `isDeleted = 1`, then the `isSynced`, `isDeleted` and `lastSyncedTime` columns;
 * - drops the `users` table.
 *
 * The `settings` table is kept on purpose: `DataStoreSettingsStore` copies it to DataStore and then drops it.
 *
 * SQLite on older Android versions can't drop columns, so each table is recreated.
 */
@Suppress("MagicNumber", "ClassNaming")
class Migration130to131_DropSyncColumns : Migration(130, 131) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.recreate(
            table = "accounts",
            columnsSql = "`name` TEXT NOT NULL, `currency` TEXT, `color` INTEGER NOT NULL, " +
                "`icon` TEXT, `orderNum` REAL NOT NULL, `includeInBalance` INTEGER NOT NULL, " +
                "`id` TEXT NOT NULL, PRIMARY KEY(`id`)",
            columns = "name, currency, color, icon, orderNum, includeInBalance, id",
        )
        db.recreate(
            table = "transactions",
            columnsSql = "`accountId` TEXT NOT NULL, `type` TEXT NOT NULL, `amount` REAL NOT NULL, " +
                "`toAccountId` TEXT, `toAmount` REAL, `title` TEXT, `description` TEXT, " +
                "`dateTime` INTEGER, `categoryId` TEXT, `dueDate` INTEGER, `recurringRuleId` TEXT, " +
                "`paidForDateTime` INTEGER, `attachmentUrl` TEXT, `loanId` TEXT, `loanRecordId` TEXT, " +
                "`id` TEXT NOT NULL, PRIMARY KEY(`id`)",
            columns = "accountId, type, amount, toAccountId, toAmount, title, description, " +
                "dateTime, categoryId, dueDate, recurringRuleId, paidForDateTime, attachmentUrl, " +
                "loanId, loanRecordId, id",
        )
        db.recreate(
            table = "categories",
            columnsSql = "`name` TEXT NOT NULL, `color` INTEGER NOT NULL, `icon` TEXT, " +
                "`orderNum` REAL NOT NULL, `id` TEXT NOT NULL, PRIMARY KEY(`id`)",
            columns = "name, color, icon, orderNum, id",
        )
        db.recreate(
            table = "planned_payment_rules",
            columnsSql = "`startDate` INTEGER, `intervalN` INTEGER, `intervalType` TEXT, " +
                "`oneTime` INTEGER NOT NULL, `type` TEXT NOT NULL, `accountId` TEXT NOT NULL, " +
                "`amount` REAL NOT NULL, `categoryId` TEXT, `title` TEXT, `description` TEXT, " +
                "`id` TEXT NOT NULL, PRIMARY KEY(`id`)",
            columns = "startDate, intervalN, intervalType, oneTime, type, accountId, amount, " +
                "categoryId, title, description, id",
        )
        db.recreate(
            table = "budgets",
            columnsSql = "`name` TEXT NOT NULL, `amount` REAL NOT NULL, `categoryIdsSerialized` TEXT, " +
                "`accountIdsSerialized` TEXT, `orderId` REAL NOT NULL, `id` TEXT NOT NULL, " +
                "PRIMARY KEY(`id`)",
            columns = "name, amount, categoryIdsSerialized, accountIdsSerialized, orderId, id",
        )
        db.recreate(
            table = "loans",
            columnsSql = "`name` TEXT NOT NULL, `amount` REAL NOT NULL, `type` TEXT NOT NULL, " +
                "`color` INTEGER NOT NULL, `icon` TEXT, `orderNum` REAL NOT NULL, `accountId` TEXT, " +
                "`note` TEXT, `dateTime` INTEGER, `id` TEXT NOT NULL, PRIMARY KEY(`id`)",
            columns = "name, amount, type, color, icon, orderNum, accountId, note, dateTime, id",
        )
        db.recreate(
            table = "loan_records",
            columnsSql = "`loanId` TEXT NOT NULL, `amount` REAL NOT NULL, `note` TEXT, " +
                "`dateTime` INTEGER NOT NULL, `interest` INTEGER NOT NULL, `accountId` TEXT, " +
                "`convertedAmount` REAL, `loanRecordType` TEXT NOT NULL, `id` TEXT NOT NULL, " +
                "PRIMARY KEY(`id`)",
            columns = "loanId, amount, note, dateTime, interest, accountId, convertedAmount, " +
                "loanRecordType, id",
        )
        db.recreate(
            table = "tags",
            columnsSql = "`id` TEXT NOT NULL, `name` TEXT NOT NULL, `description` TEXT, " +
                "`color` INTEGER NOT NULL, `icon` TEXT, `orderNum` REAL NOT NULL, " +
                "`dateTime` INTEGER NOT NULL, PRIMARY KEY(`id`)",
            columns = "id, name, description, color, icon, orderNum, dateTime",
        )
        db.recreate(
            table = "tags_association",
            columnsSql = "`tagId` TEXT NOT NULL, `associatedId` TEXT NOT NULL, " +
                "PRIMARY KEY(`tagId`, `associatedId`)",
            columns = "tagId, associatedId",
        )
        db.execSQL("DROP TABLE IF EXISTS users")
    }

    private fun SupportSQLiteDatabase.recreate(
        table: String,
        columnsSql: String,
        columns: String,
    ) {
        val newTable = "${table}_new"
        execSQL("CREATE TABLE `$newTable` ($columnsSql)")
        execSQL("INSERT INTO `$newTable` ($columns) SELECT $columns FROM `$table` WHERE isDeleted = 0")
        execSQL("DROP TABLE `$table`")
        execSQL("ALTER TABLE `$newTable` RENAME TO `$table`")
    }
}
