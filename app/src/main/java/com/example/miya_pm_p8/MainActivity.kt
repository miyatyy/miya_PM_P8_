package com.example.miya_pm_p8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.miya_pm_p8.ui.NavGraph
import com.example.miya_pm_p8.ui.theme.MultimediaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MultimediaTheme {
                val navController = rememberNavController()
                NavGraph(navController)
            }
        }
    }
}
