package com.example.miya_pm_p8.ui

sealed class Screen(val route: String) {

    object Home : Screen("home")

    // 🎤 AUDIO
    object AudioRecorder : Screen("audio_recorder")
    object AudioList : Screen("audio_list")

    // 🎥 VIDEO
    object VideoRecorder : Screen("video_recorder")
    object VideoList : Screen("video_list")

    object VideoPlayer : Screen("video_player/{uri}") {
        fun create(uri: String) = "video_player/$uri"
    }

    // 📷 CAMERA
    object CameraGallery : Screen("camera_gallery")
}
