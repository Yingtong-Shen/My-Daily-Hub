package com.example.mydailyhub

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mydailyhub.ui.theme.MyDailyHubTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val viewModel = MainViewModel()

            Scaffold(
                bottomBar = { BottomNavigationBar(navController) }
            ) { padding ->
                NavHost(
                    navController = navController,
                    startDestination = Routes.Notes.route,
                    modifier = Modifier.padding(padding)
                ) {
                    composable(Routes.Notes.route) {
                        NotesScreen(navController, viewModel)
                    }
                    composable(Routes.Tasks.route) {
                        TasksScreen(navController, viewModel)
                    }
                    composable(Routes.Calendar.route) {
                        CalendarScreen(navController)
                    }
                }
            }
        }
    }
}
