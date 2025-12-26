package com.example.miya_pm_p8.util

import android.content.Context
import java.io.File

object FileManagerUtility {

    fun getAudioFiles(context: Context): List<File> =
        context.filesDir.listFiles()?.filter {
            it.extension == "mp4"
        } ?: emptyList()

    fun delete(file: File) = file.delete()

    fun rename(file: File, newName: String): Boolean {
        val newFile = File(file.parent, "$newName.mp4")
        return file.renameTo(newFile)
    }
}
