package com.example.mydailyhub

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    val notes = mutableStateListOf<String>()
    val tasks = mutableStateListOf<Pair<String, Boolean>>()

    fun addNote(note: String) {
        if (note.isNotBlank()) notes.add(note)
    }

    fun addTask(task: String) {
        if (task.isNotBlank()) tasks.add(Pair(task, false))
    }

    fun toggleTask(index: Int) {
        tasks[index] = tasks[index].copy(second = !tasks[index].second)
    }
}
