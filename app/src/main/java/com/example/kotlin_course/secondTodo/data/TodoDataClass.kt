package com.example.kotlin_course.secondTodo.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "todo_table")
data class TodoDataClass(
    @PrimaryKey(autoGenerate = true)
    val id:Int = 0,
    val title:String,
    val isDone : Boolean = false,
    @ColumnInfo(
        name = "createdAt",
        defaultValue = "0"
    )
    val createdAt: Long = 0L
)



