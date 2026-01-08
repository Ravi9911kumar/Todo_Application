package com.example.kotlin_course.secondTodo.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlin_course.secondTodo.data.TodoDataClass
import com.example.kotlin_course.secondTodo.data.formatDate
import com.example.kotlin_course.secondTodo.viewmodel.TodoViewModel
import java.text.SimpleDateFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoScreen(viewmodel: TodoViewModel) {

    val todos = viewmodel.todos.collectAsState()

    val value = remember { mutableStateOf("") }
    Scaffold(
        modifier = Modifier.fillMaxWidth(),
        containerColor = Color.LightGray,
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Todo App", fontSize = 25.sp, fontWeight = FontWeight.Bold)
                }
            )
        }


    ) {padding->

        Column(modifier = Modifier.padding(padding)) {
            Spacer(modifier = Modifier.height(20.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp)
            ) {

                OutlinedTextField(
                    value = value.value,
                    onValueChange = {
                        value.value = it
                    },
                    label = {
                        Text(text = "Enter Todo")
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(2.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Black,
                        unfocusedBorderColor = Color.Black,
                        focusedLabelColor = Color.Black,
                        unfocusedLabelColor = Color.Black,
                        cursorColor = Color.Black
                    )

                )
                Spacer(modifier = Modifier.width(10.dp))

                TextButton(
                    onClick = {
                        viewmodel.addTodo(value.value)
                        value.value = ""

                    },
                    modifier = Modifier.padding(top = 14.dp).background(color = Color.Green),
                    enabled = value.value.isNotEmpty()


                ) {
                    Text(text = "Add", fontSize = 20.sp, fontWeight = FontWeight.Bold,
                        color = Color.Black)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
            ) {
                items(todos.value) { item ->
                    Column(modifier = Modifier.fillMaxHeight()) {
                        simple(
                            todo = item,
                            onDelete = {
                                viewmodel.deleteTodo(it)
                            },
                            onToggle = {
                                viewmodel.updateTodo(it.copy(isDone = !it.isDone))
                            }

                        )

                    }


                }

            }

        }
    }
}


@Composable
fun simple(todo: TodoDataClass,onDelete :(TodoDataClass)->Unit,onToggle :(TodoDataClass)-> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp).clip(RoundedCornerShape(20.dp))
            .background(color = Color.Gray).padding(15.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.padding(3.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = todo.isDone,
                        onCheckedChange = {
                            onToggle(todo)
                        }, modifier = Modifier.padding(3.dp)

                    )
                    Text(
                        text = todo.title,
                        modifier = Modifier.padding(3.dp).weight(1f),
                        color = Color.Black,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.SansSerif,
                        style = if (todo.isDone) MaterialTheme.typography.bodyLarge.copy(
                            textDecoration = TextDecoration.LineThrough
                        )
                        else
                            MaterialTheme.typography.bodyLarge.copy(
                                textDecoration = TextDecoration.None
                            )
                    )
                    IconButton(
                        onClick = {
                            onDelete(todo)

                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete, contentDescription = "Delete",
                            tint = Color.Red, modifier = Modifier.size(40.dp)
                        )
                    }


                }


            }
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = formatDate(todo.createdAt),
                fontSize = 18.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(10.dp).padding(start = 15.dp)

            )

        }

    }
}






