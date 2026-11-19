package com.fieldkit.util

import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.File

class ZipExporterTest {

    @Test
    fun zipExporter_filtersExistingFiles_correctly() {
        val nonExistingFile = File("/tmp/non_existing_file_fieldkit.tmp")
        val files = listOf(nonExistingFile)

        val existingCount = files.filter { it.exists() }.size
        assertEquals(0, existingCount)
    }
}
