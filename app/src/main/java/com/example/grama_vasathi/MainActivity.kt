package com.example.grama_vasathi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.grama_vasathi.ui.navigation.AppNavGraph
import com.example.grama_vasathi.ui.theme.GramaVasathiTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GramaVasathiTheme {
                val navController = rememberNavController()
                AppNavGraph(navController = navController)
            }
        }
    }
}