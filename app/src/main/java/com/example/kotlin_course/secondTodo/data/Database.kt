package com.example.kotlin_course.secondTodo.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [TodoDataClass::class], version = 2, exportSchema = true)
 abstract class Database: RoomDatabase()  {
    abstract fun tododao(): TodoDao



}