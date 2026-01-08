package com.example.kotlin_course.todo

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.sql.Date

@Entity(tableName = "table_name")
data class simple(
    @PrimaryKey(autoGenerate = true)
    val id : Long = 0L,
    val title : String?=null,
    val createat: Long
)


