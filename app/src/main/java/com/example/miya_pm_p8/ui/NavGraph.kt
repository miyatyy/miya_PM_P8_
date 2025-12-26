package com.example.miya_pm_p8.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.miya_pm_p8.ui.audio.AudioListScreen
import com.example.miya_pm_p8.ui.gallery.CameraGalleryScreen
import com.example.miya_pm_p8.ui.home.HomeScreen
import com.example.miya_pm_p8.ui.recorder.AudioRecorderScreen
import com.example.miya_pm_p8.ui.recorder.VideoRecorderScreen
import com.example.miya_pm_p8.ui.video.VideoListScreen
import com.example.miya_pm_p8.ui.video.VideoPlayerScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) { HomeScreen(navController) }
        composable(Screen.AudioRecorder.route) { AudioRecorderScreen(navController) }
        composable(Screen.AudioList.route) { AudioListScreen(navController) }
        composable(Screen.VideoRecorder.route) { VideoRecorderScreen(navController) }
        composable(Screen.VideoList.route) { VideoListScreen(navController) }
        composable(Screen.VideoPlayer.route,
            arguments = listOf(navArgument("uri"){ type = NavType.StringType })) { backStackEntry ->
            val uri = backStackEntry.arguments?.getString("uri")!!
            VideoPlayerScreen(uri)
        }
        composable(Screen.CameraGallery.route) { CameraGalleryScreen(navController) }
    }
}
