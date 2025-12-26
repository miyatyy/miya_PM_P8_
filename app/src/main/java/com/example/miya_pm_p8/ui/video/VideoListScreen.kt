package com.example.miya_pm_p8.ui.video

import android.content.ContentUris
import android.content.Intent
import android.net.Uri
import android.provider.MediaStore
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.miya_pm_p8.ui.theme.CamorYellow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VideoListScreen(navController: NavController) {
    val context = LocalContext.current
    var videos by remember { mutableStateOf<List<Uri>>(emptyList()) }
    var deleteTarget by remember { mutableStateOf<Uri?>(null) }

    LaunchedEffect(Unit) {
        val list = mutableListOf<Uri>()
        context.contentResolver.query(
            MediaStore.Video.Media.EXTERNAL_CONTENT_URI,
            arrayOf(MediaStore.Video.Media._ID),
            null,
            null,
            "${MediaStore.Video.Media.DATE_ADDED} DESC"
        )?.use { cursor ->
            val idCol = cursor.getColumnIndexOrThrow(MediaStore.Video.Media._ID)
            while (cursor.moveToNext()) {
                val id = cursor.getLong(idCol)
                list.add(ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, id))
            }
        }
        videos = list
    }

    deleteTarget?.let { uri ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            confirmButton = {
                TextButton(onClick = {
                    context.contentResolver.delete(uri, null, null)
                    videos = videos.filterNot { it == uri }
                    deleteTarget = null
                }) { Text("Hapus") }
            },
            dismissButton = {
                TextButton(onClick = { deleteTarget = null }) { Text("Batal") }
            },
            title = { Text("Hapus Video") },
            text = { Text("Yakin ingin menghapus video ini?") }
        )
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("📂 Daftar Video") }) }
    ) { padding ->
        if (videos.isEmpty()) {
            Box(
                Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) { Text("Belum ada video 🎥") }
        } else {
            LazyColumn(
                Modifier.padding(padding).padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(videos) { uri ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = CamorYellow.copy(alpha = 0.1f)),
                        elevation = CardDefaults.cardElevation(6.dp)
                    ) {
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = rememberAsyncImagePainter(uri),
                                contentDescription = "Thumbnail",
                                modifier = Modifier.size(64.dp).clickable {
                                    navController.navigate("video_player/${uri}")
                                }
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(uri.lastPathSegment ?: "Video", style = MaterialTheme.typography.titleMedium)
                                Text("Tap thumbnail untuk play", style = MaterialTheme.typography.bodySmall)
                            }
                            IconButton(onClick = { deleteTarget = uri }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete")
                            }
                            IconButton(onClick = {
                                val shareIntent = Intent().apply {
                                    action = Intent.ACTION_SEND
                                    putExtra(Intent.EXTRA_STREAM, uri)
                                    type = "video/*"
                                }
                                context.startActivity(Intent.createChooser(shareIntent, "Share Video"))
                            }) {
                                Icon(Icons.Default.Share, contentDescription = "Share")
                            }
                        }
                    }
                }
            }
        }
    }
}
