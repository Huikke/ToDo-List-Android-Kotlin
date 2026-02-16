package com.example.todo.model

import androidx.annotation.StringRes

data class Task(
    var taskTitle: String,
    var completed: Boolean = false
)