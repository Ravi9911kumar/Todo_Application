package com.example.kotlin_course.todo.DB

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.kotlin_course.todo.simple
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {
    @Query("SELECT * FROM table_name ORDER BY createat DESC")
    fun getalltodo(): Flow<List<simple>>

    @Query("DELETE FROM table_name WHERE id = :id")
    suspend fun delete(id: Long)


    @Insert
    suspend fun addtod(title: simple)


}