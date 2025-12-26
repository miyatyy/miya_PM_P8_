package com.example.miya_pm_p8.ui.gallery

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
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

@Composable
fun CameraGalleryScreen(navController: NavController) {
    val gradientBackground = Brush.verticalGradient(
        colors = listOf(Color(0xFFFFA726), Color(0xFFFFF176))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradientBackground),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .padding(top = 40.dp)
                .size(140.dp)
                .clip(CircleShape)
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.my_photo),
                contentDescription = "Camera & Gallery",
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        val tombolModifier = Modifier
            .fillMaxWidth()
            .weight(1f)
            .padding(horizontal = 16.dp, vertical = 4.dp)

        Button(
            modifier = tombolModifier,
            onClick = { /* Open Camera */ }
        ) { Text("Open Camera") }

        Button(
            modifier = tombolModifier,
            onClick = { /* Open Gallery */ }
        ) { Text("Choose Gallery") }

        Button(
            modifier = tombolModifier,
            onClick = { /* Foto 3 */ }
        ) { Text("Foto 3") }

        Button(
            modifier = tombolModifier,
            onClick = { /* Foto 4 */ }
        ) { Text("Foto 4") }

        Button(
            modifier = tombolModifier,
            onClick = { /* Foto 5 */ }
        ) { Text("Foto 5") }
    }
}
