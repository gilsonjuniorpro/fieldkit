package com.fieldkit.util

import com.fieldkit.domain.model.Evidence
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OrphanFileReconciler @Inject constructor(
    private val fileManager: FileManager
) {
    fun cleanupOrphanFiles(validEvidences: List<Evidence>): Int {
        val dir = fileManager.getEvidencesDirectory()
        val validPaths = validEvidences.map { it.filePath }.toSet()

        var deletedCount = 0
        dir.listFiles()?.forEach { file ->
            if (!validPaths.contains(file.absolutePath) && !file.name.endsWith(".pdf") && !file.name.endsWith(".zip")) {
                if (file.delete()) {
                    deletedCount++
                }
            }
        }
        return deletedCount
    }
}
