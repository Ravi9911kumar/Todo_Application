package com.example.kotlin_course.todo.DB

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.kotlin_course.todo.simple

@Database(entities = [simple::class], version = 1, exportSchema = false)
abstract class todoDb : RoomDatabase(){

    companion object{
        const val NAME = "todo.db"

    }
    abstract fun dao():TodoDao

}