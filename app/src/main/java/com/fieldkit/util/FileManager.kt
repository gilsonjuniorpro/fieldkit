package com.fieldkit.util

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FileManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun getEvidencesDirectory(): File {
        val dir = File(context.filesDir, "evidences")
        if (!dir.exists()) {
            dir.mkdirs()
        }
        return dir
    }

    fun createEvidenceFile(filename: String): File {
        return File(getEvidencesDirectory(), filename)
    }

    fun deleteFile(path: String): Boolean {
        val file = File(path)
        return if (file.exists()) file.delete() else false
    }
}
