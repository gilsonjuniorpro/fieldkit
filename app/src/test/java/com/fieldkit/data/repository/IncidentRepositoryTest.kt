package com.fieldkit.data.repository

import com.fieldkit.domain.model.Incident
import com.fieldkit.fakes.FakeIncidentDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class IncidentRepositoryTest {

    private lateinit var dao: FakeIncidentDao
    private lateinit var repository: IncidentRepositoryImpl

    @Before
    fun setUp() {
        dao = FakeIncidentDao()
        repository = IncidentRepositoryImpl(dao)
    }

    @Test
    fun addIncident_storesIncidentInDao() = runTest {
        val incident = Incident(
            id = "inc-1",
            inspectionId = "insp-100",
            roomId = "r1",
            title = "Vazamento Pia",
            description = "Torneira gotejando",
            severity = "GRAVE",
            estimatedCost = 200.0
        )

        repository.addIncident(incident)

        val list = repository.getIncidentsForInspection("insp-100").first()
        assertEquals(1, list.size)
        assertEquals("Vazamento Pia", list[0].title)
        assertEquals(200.0, list[0].estimatedCost, 0.01)
    }
}
