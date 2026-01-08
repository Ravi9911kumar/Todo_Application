package com.example.kotlin_course.secondTodo.data




import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatDate(timestamp: Long): String {
    return if (timestamp == 0L) {
        "earliar added"
    } else {
        val date = Date(timestamp) // milliseconds
        val formatter = SimpleDateFormat(
            "dd MMM yyyy, hh:mm a",
            Locale.getDefault()
        )
        formatter.format(date)
    }
}
