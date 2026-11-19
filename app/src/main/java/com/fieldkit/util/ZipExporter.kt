package com.fieldkit.util

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import java.io.FileOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ZipExporter @Inject constructor(
    @ApplicationContext private val context: Context,
    private val fileManager: FileManager
) {
    fun createInspectionPackage(inspectionId: String, filesToZip: List<File>): File {
        val zipFile = File(fileManager.getEvidencesDirectory(), "Pacote_Vistoria_$inspectionId.zip")
        ZipOutputStream(FileOutputStream(zipFile)).use { out ->
            filesToZip.filter { it.exists() }.forEach { file ->
                val entry = ZipEntry(file.name)
                out.putNextEntry(entry)
                file.inputStream().use { input ->
                    input.copyTo(out)
                }
                out.closeEntry()
            }
        }
        return zipFile
    }
}
