package com.example.mydailyhub

sealed class Routes(val route: String) {
    object Notes : Routes("notes")
    object Tasks : Routes("tasks")
    object Calendar : Routes("calendar")
}
