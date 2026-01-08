package com.example.kotlin_course.todo.DB

import androidx.room.TypeConverter
import java.sql.Date


class Converter {
    @TypeConverter
    fun fromdate(date:Date): Long {
        return date.time
    }
    @TypeConverter
    fun todate(time:Long):Date{
        return Date(time)


    }
}