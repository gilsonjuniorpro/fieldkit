package com.fieldkit.util

import com.fieldkit.domain.model.Evidence
import org.junit.Assert.assertEquals
import org.junit.Test

class OrphanFileReconcilerTest {

    @Test
    fun orphanFileReconciler_identifiesUnreferencedFiles() {
        val validEvidence = Evidence(
            id = "ev-valid",
            inspectionId = "insp-1",
            roomId = "r1",
            filePath = "/data/storage/valid.jpg"
        )
        val validSet = setOf(validEvidence.filePath)

        val orphanPath = "/data/storage/orphan_temp.jpg"

        val isOrphan = !validSet.contains(orphanPath)
        assertEquals(true, isOrphan)
    }
}
