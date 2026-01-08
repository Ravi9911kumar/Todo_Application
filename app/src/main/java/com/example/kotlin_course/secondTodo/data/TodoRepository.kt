package com.example.kotlin_course.secondTodo.data

import kotlinx.coroutines.flow.Flow

class TodoRepository(private val dao: TodoDao) {
    val todos : Flow<List<TodoDataClass>> = dao.getallTODO()

    suspend fun addTodo(todo: TodoDataClass) = dao.insertTodo(todo)
    suspend fun deleteTodo(todo: TodoDataClass) = dao.deleteTodo(todo)
    suspend fun updateTodo(todo:TodoDataClass) = dao.insertTodo(todo)


}