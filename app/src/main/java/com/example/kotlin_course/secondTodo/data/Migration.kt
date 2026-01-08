package com.example.kotlin_course.secondTodo.data

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(database: SupportSQLiteDatabase) {

        database.execSQL(
            """
    UPDATE todo_table
    SET createdAt = strftime('%s','now') * 1000
    WHERE createdAt = 0
    """
        )
    }
}
