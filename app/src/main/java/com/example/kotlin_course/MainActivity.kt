package com.example.kotlin_course

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.kotlin_course.secondTodo.data.Database
import com.example.kotlin_course.secondTodo.data.MIGRATION_1_2
import com.example.kotlin_course.secondTodo.data.TodoRepository
import com.example.kotlin_course.secondTodo.screen.TodoScreen
import com.example.kotlin_course.secondTodo.viewmodel.TodoViewModel
import com.example.kotlin_course.secondTodo.viewmodel.TodoViewModelFactory
import com.example.kotlin_course.todo.viewmodel
import kotlin.jvm.java

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       val db =Room.databaseBuilder(
           applicationContext,
           Database::class.java,
           "todo_database"
       ).addMigrations(MIGRATION_1_2).build()
        val repository = TodoRepository(db.tododao())
        val facotry = TodoViewModelFactory(repository)

        setContent {
         val viewmodel: TodoViewModel = viewModel(factory = facotry)
            TodoScreen(viewmodel)

        }
    }
}

