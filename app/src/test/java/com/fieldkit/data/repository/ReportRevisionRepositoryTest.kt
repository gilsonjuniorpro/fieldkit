package com.fieldkit.data.repository

import com.fieldkit.domain.model.ReportRevision
import com.fieldkit.fakes.FakeReportRevisionDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class ReportRevisionRepositoryTest {

    private lateinit var dao: FakeReportRevisionDao
    private lateinit var repository: ReportRevisionRepositoryImpl

    @Before
    fun setUp() {
        dao = FakeReportRevisionDao()
        repository = ReportRevisionRepositoryImpl(dao)
    }

    @Test
    fun addRevision_storesRevisionInDao() = runTest {
        val rev = ReportRevision(
            id = "rev-1",
            inspectionId = "insp-100",
            revisionNumber = 1,
            pdfPath = "/path/rev1.pdf",
            signedBy = "Carlos Silva"
        )

        repository.addRevision(rev)

        val list = repository.getRevisionsForInspection("insp-100").first()
        assertEquals(1, list.size)
        assertEquals(1, list[0].revisionNumber)
    }
}
