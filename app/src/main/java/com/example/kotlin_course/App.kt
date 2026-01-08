package com.example.kotlin_course

import android.app.Application
import androidx.room.Room
import com.example.kotlin_course.todo.DB.todoDb

class App: Application() {
    companion object{
        lateinit var db :todoDb
    }

    override fun onCreate() {
        super.onCreate()
       db = Room.databaseBuilder(
           applicationContext,
           todoDb::class.java,
           todoDb.NAME
       ).build()
}}