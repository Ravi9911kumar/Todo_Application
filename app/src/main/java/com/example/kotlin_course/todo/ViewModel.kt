package com.example.kotlin_course.todo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlin_course.App
import com.example.kotlin_course.secondTodo.viewmodel.TodoViewModelFactory
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


 class viewmodel(facotry: TodoViewModelFactory) : ViewModel(){
    val tododao = App.db.dao()
    val todo: StateFlow<List<simple>> = tododao.getalltodo().stateIn(
        scope = viewModelScope,
        started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()

    )


    fun addtod(title:String){
        viewModelScope.launch {
            tododao.addtod(simple(
                title = title,
                createat = System.currentTimeMillis()
            ))
        }






    }
    fun delete(id:Int){
        viewModelScope.launch {
            tododao.delete(id.toLong())
        }







    }





}


