package com.fieldkit.data.repository

import com.fieldkit.domain.model.Evidence
import com.fieldkit.fakes.FakeEvidenceDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class EvidenceRepositoryTest {

    private lateinit var dao: FakeEvidenceDao
    private lateinit var repository: EvidenceRepositoryImpl

    @Before
    fun setUp() {
        dao = FakeEvidenceDao()
        repository = EvidenceRepositoryImpl(dao)
    }

    @Test
    fun addEvidence_storesEvidenceInDao() = runTest {
        val evidence = Evidence(
            id = "ev-1",
            inspectionId = "insp-100",
            roomId = "r-1",
            filePath = "/data/storage/photo1.jpg",
            caption = "Tomada Danificada"
        )

        repository.addEvidence(evidence)

        val list = repository.getEvidencesForInspection("insp-100").first()
        assertEquals(1, list.size)
        assertEquals("ev-1", list[0].id)
        assertEquals("Tomada Danificada", list[0].caption)
    }

    @Test
    fun deleteEvidence_removesEvidenceFromDao() = runTest {
        val evidence = Evidence(
            id = "ev-2",
            inspectionId = "insp-100",
            roomId = "r-1",
            filePath = "/data/storage/photo2.jpg"
        )
        repository.addEvidence(evidence)

        repository.deleteEvidence("ev-2")

        val list = repository.getEvidencesForInspection("insp-100").first()
        assertEquals(0, list.size)
    }
}
