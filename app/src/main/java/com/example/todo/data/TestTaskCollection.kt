package com.example.todo.data

import com.example.todo.model.Task

object TestTaskCollection {
    val tasks = mutableListOf<Task>(
        Task("Homework", false),
        Task("Go for a walk", false)
    )
}