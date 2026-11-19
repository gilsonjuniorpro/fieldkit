package com.fieldkit.data.repository

import com.fieldkit.domain.model.Reinspection
import com.fieldkit.fakes.FakeReinspectionDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class ReinspectionRepositoryTest {

    private lateinit var dao: FakeReinspectionDao
    private lateinit var repository: ReinspectionRepositoryImpl

    @Before
    fun setUp() {
        dao = FakeReinspectionDao()
        repository = ReinspectionRepositoryImpl(dao)
    }

    @Test
    fun createReinspection_storesReinspectionInDao() = runTest {
        val reinspection = Reinspection(
            id = "reinsp-1",
            originalInspectionId = "insp-100",
            pendingItemIds = listOf("item-1", "item-2"),
            notes = "Verificação de conserto da pintura"
        )

        repository.createReinspection(reinspection)

        val list = repository.getReinspectionsForInspection("insp-100").first()
        assertEquals(1, list.size)
        assertEquals(2, list[0].pendingItemIds.size)
        assertEquals("reinsp-1", list[0].id)
    }
}
