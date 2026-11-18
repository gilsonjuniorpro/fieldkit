package com.fieldkit.data.repository

import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
import com.fieldkit.fakes.FakeInspectionDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class InspectionRepositoryTest {

    private lateinit var dao: FakeInspectionDao
    private lateinit var repository: InspectionRepositoryImpl

    @Before
    fun setUp() {
        dao = FakeInspectionDao()
        repository = InspectionRepositoryImpl(dao)
    }

    @Test
    fun seedInitialData_populatesDatabase_whenEmpty() = runTest {
        assertEquals(0, dao.getCount())
        repository.seedInitialData()
        
        val inspections = repository.getInspections().first()
        assertEquals(3, inspections.size)
        assertEquals("insp-001", inspections[0].id)
    }

    @Test
    fun insertInspection_addsItemToRepository() = runTest {
        val inspection = Inspection(
            id = "test-1",
            title = "Vistoria Teste",
            address = "Rua Teste 123",
            clientName = "Cliente Teste",
            type = InspectionType.ENTRADA,
            status = InspectionStatus.PENDENTE,
            scheduledDate = "01/01/2026"
        )

        repository.insertInspection(inspection)

        val retrieved = repository.getInspectionById("test-1").first()
        assertNotNull(retrieved)
        assertEquals("Vistoria Teste", retrieved?.title)
    }

    @Test
    fun deleteInspection_removesItemFromRepository() = runTest {
        val inspection = Inspection(
            id = "test-2",
            title = "Vistoria Para Deletar",
            address = "Rua B",
            clientName = "Cliente B",
            type = InspectionType.SAIDA,
            status = InspectionStatus.CANCELADA,
            scheduledDate = "02/01/2026"
        )
        repository.insertInspection(inspection)

        repository.deleteInspection("test-2")

        val retrieved = repository.getInspectionById("test-2").first()
        assertNull(retrieved)
    }
}
