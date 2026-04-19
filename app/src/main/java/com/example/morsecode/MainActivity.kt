package com.example.morsecode

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.morsecode.ui.screens.HomeScreen
import com.example.morsecode.ui.screens.LearnScreen
import com.example.morsecode.ui.screens.PracticeScreen
import com.example.morsecode.ui.screens.QuizScreen
import com.example.morsecode.ui.theme.MorseCodeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MorseCodeTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MorseCodeApp()
                }
            }
        }
    }
}

@Composable
fun MorseCodeApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("learn") { LearnScreen(navController) }
        composable("practice") { PracticeScreen(navController) }
        composable("quiz") { QuizScreen(navController) }
    }
}
