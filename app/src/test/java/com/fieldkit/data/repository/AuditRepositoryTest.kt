package com.fieldkit.data.repository

import com.fieldkit.domain.model.AuditLogEntry
import com.fieldkit.fakes.FakeAuditLogDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class AuditRepositoryTest {

    private lateinit var dao: FakeAuditLogDao
    private lateinit var repository: AuditRepositoryImpl

    @Before
    fun setUp() {
        dao = FakeAuditLogDao()
        repository = AuditRepositoryImpl(dao)
    }

    @Test
    fun recordLog_storesAuditEntryInDao() = runTest {
        val entry = AuditLogEntry(
            id = "log-1",
            inspectionId = "insp-100",
            action = "CHECKLIST_UPDATED",
            performedBy = "Técnico Silva"
        )

        repository.recordLog(entry)

        val list = repository.getAuditLogsForInspection("insp-100").first()
        assertEquals(1, list.size)
        assertEquals("CHECKLIST_UPDATED", list[0].action)
        assertEquals("Técnico Silva", list[0].performedBy)
    }
}
