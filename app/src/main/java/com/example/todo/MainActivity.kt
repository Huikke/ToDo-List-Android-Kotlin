package com.example.todo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextFieldDefaults.contentPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todo.data.TestTaskCollection
import com.example.todo.model.Task
import com.example.todo.ui.theme.ToDoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ToDoTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ToDoApp(TestTaskCollection.tasks)
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToDoApp(taskListSource: List<Task>) {
    var newTask by remember { mutableStateOf("") }
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("To Do App") })
        },
        bottomBar = {
            BottomAppBar() {
                TextField(
                    value = newTask,
                    onValueChange = { newTask = it },
                    label = { Text("Enter Task") }
                )
                Button(onClick = { TestTaskCollection.tasks.add(Task(newTask))}) {
                    Icon(
                        imageVector = Icons.Filled.AddCircleOutline,
                        contentDescription = "add"
                    )
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            state = rememberLazyListState()
        ) {
            items(taskListSource) { task ->
                    ToDoEntry(task, modifier = Modifier.padding(4.dp))
                }
        }
    }
}

@Composable
fun ToDoEntry(taskObj: Task, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
    ) {
        Row(modifier = Modifier.padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
            ) {
            Text(
                text = taskObj.taskTitle,
                modifier = Modifier.weight(1f)
            )
            Checkbox(
                checked = taskObj.completed, onCheckedChange = { taskObj.completed = !taskObj.completed }
            )
        }
    }
}


@Preview
@Composable
fun ToDoPreview() {
    ToDoTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            ToDoApp(TestTaskCollection.tasks)
        }
    }
}