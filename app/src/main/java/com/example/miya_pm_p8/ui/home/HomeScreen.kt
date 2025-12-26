package com.example.miya_pm_p8.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.miya_pm_p8.R
import com.example.miya_pm_p8.ui.Screen

@Composable
fun HomeScreen(navController: NavController) {
    val gradientBackground = Brush.verticalGradient(
        colors = listOf(Color(0xFFFFA726), Color(0xFFFFF176)) // bisa ubah warna
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradientBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(modifier = Modifier.fillMaxWidth(),
                onClick = { navController.navigate(Screen.AudioRecorder.route) }) {
                Text("🎤 Rekam Audio")
            }
            Button(modifier = Modifier.fillMaxWidth(),
                onClick = { navController.navigate(Screen.AudioList.route) }) {
                Text("🎧 Daftar Audio")
            }
            Button(modifier = Modifier.fillMaxWidth(),
                onClick = { navController.navigate(Screen.VideoRecorder.route) }) {
                Text("🎥 Rekam Video")
            }
            Button(modifier = Modifier.fillMaxWidth(),
                onClick = { navController.navigate(Screen.VideoList.route) }) {
                Text("📂 Daftar Video")
            }
            Button(modifier = Modifier.fillMaxWidth(),
                onClick = { navController.navigate(Screen.CameraGallery.route) }) {
                Text("📷 Camera & Gallery")
            }
        }
    }
}
