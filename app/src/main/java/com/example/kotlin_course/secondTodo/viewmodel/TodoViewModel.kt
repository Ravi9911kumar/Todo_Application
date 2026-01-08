package com.example.kotlin_course.secondTodo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlin_course.secondTodo.data.TodoDataClass
import com.example.kotlin_course.secondTodo.data.TodoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TodoViewModel(private val repository: TodoRepository): ViewModel() {

    val todos: StateFlow<List<TodoDataClass>> = repository.todos.map {
        it.sortedByDescending { todo-> todo.id }

    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()

    )



    fun addTodo(title :String) = viewModelScope.launch {
        repository.addTodo(TodoDataClass(title = title,
            createdAt = System.currentTimeMillis()))
    }

    fun deleteTodo(todo: TodoDataClass) = viewModelScope.launch {
        repository.deleteTodo(todo)
    }

    fun updateTodo(todo : TodoDataClass) = viewModelScope.launch {
        repository.updateTodo(todo)

    }




}