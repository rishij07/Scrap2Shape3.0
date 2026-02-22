package com.example.scrap2shape

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.scrap2shape.navigation.AppNavGraph
import com.example.scrap2shape.ui.theme.Scrap2ShapeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Scrap2ShapeTheme {
                val navController = rememberNavController()
                AppNavGraph(navController)
            }
        }
    }
}