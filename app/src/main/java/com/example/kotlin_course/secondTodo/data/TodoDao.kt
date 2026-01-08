package com.example.kotlin_course.secondTodo.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface  TodoDao {
    @Query("SELECT * FROM todo_table ORDER BY id ASC")
    fun getallTODO() : Flow<List<TodoDataClass>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTodo(todo: TodoDataClass)

    @Delete
    suspend fun deleteTodo(todo: TodoDataClass)




}