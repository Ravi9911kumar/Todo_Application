package com.example.kotlin_course.todo

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.CheckboxDefaults.colors
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewmodel: viewmodel) {
    val todolist =viewmodel.todo.collectAsState()

    val text = remember { mutableStateOf("") }
    val context = LocalContext.current
    Column {
        Scaffold(
            topBar = {
                TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = Color.Black

                )
                TopAppBar(
                    title = {
                        Text(text = "Todo App", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    }
                )

            }
        ) { padding ->
            Column(modifier = Modifier
                .fillMaxSize()
                .padding(padding)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    OutlinedTextField(
                        value = text.value,
                        onValueChange = { text.value = it },


                        label = {
                            Text(
                                text = "Enter Todo",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            )

                        },
                        modifier = Modifier.padding(10.dp).weight(1f),

                        )
                    TextButton(onClick = {
                        if (text.value.isNotEmpty()) {
                            viewmodel.addtod(text.value)
                            text.value = ""
                        }else{
                            text.value = ""
                            Toast.makeText(context,"Please Enter Todo",Toast.LENGTH_SHORT).show()
                        }


                    }) {
                        Text(
                            text = "Add", fontWeight = FontWeight.Bold, fontSize = 20.sp,
                            modifier = Modifier.padding(top = 17.dp)
                        )

                    }


                }
                Spacer(modifier = Modifier.height(18.dp))


                    LazyColumn(modifier = Modifier.fillMaxWidth()){
                        items(todolist.value){ item->

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(5.dp),
                                    elevation = CardDefaults.cardElevation(

                                    )
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth().padding(8.dp)
                                            .clip(
                                                RoundedCornerShape(16.dp

                                                )
                                            ).
                                            background(MaterialTheme.colorScheme.primary)
                                            .padding(7.dp)
                                    ) {
                                        Column(modifier = Modifier.fillMaxWidth().weight(1f)) {
                                            Text(text = item.title.toString(), fontWeight = FontWeight.Bold, fontSize = 20.sp,
                                                letterSpacing = 1.03.sp)
                                            Text(text = SimpleDateFormat("dd/MM/yyyy, HH:mm").format(item.createat), fontSize = 17.sp)

                                        }
                                        IconButton(
                                            onClick = {
                                                viewmodel.delete(item.id.toInt())



                                            }
                                        ) {
                                            Icon(imageVector = Icons.Default.Delete, contentDescription = "delete")

                                        }






                            }








                        }

                    }
                }


            }


        }


    }
}