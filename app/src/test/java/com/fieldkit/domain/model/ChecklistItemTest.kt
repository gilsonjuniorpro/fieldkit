package com.fieldkit.domain.model

import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import com.fieldkit.fakes.FakeChecklistDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ChecklistItemTest {

    @Test
    fun checklistItem_mappingToEntityAndDomain_preservesAllFields() {
        val item = ChecklistItem(
            id = "item-1",
            sectionId = "sec-1",
            inspectionId = "insp-1",
            label = "Pintura das Paredes",
            type = ChecklistItemType.SELECAO,
            value = "Bom",
            isRequired = true,
            hasIssue = true,
            issueDescription = "Mancha de umidade no canto superior",
            requiresPhotoOnIssue = true
        )

        val entity = item.toEntity()
        val mappedDomain = entity.toDomainModel()

        assertEquals(item.id, mappedDomain.id)
        assertEquals(item.label, mappedDomain.label)
        assertEquals(item.type, mappedDomain.type)
        assertEquals(item.value, mappedDomain.value)
        assertTrue(mappedDomain.hasIssue)
        assertEquals("Mancha de umidade no canto superior", mappedDomain.issueDescription)
    }

    @Test
    fun fakeChecklistDao_storesAndRetrievesSectionsAndItems() = runTest {
        val dao = FakeChecklistDao()

        val section = InspectionSection(
            id = "sec-101",
            inspectionId = "insp-100",
            name = "Sala de Estar",
            order = 1
        )
        val item = ChecklistItem(
            id = "item-101",
            sectionId = "sec-101",
            inspectionId = "insp-100",
            label = "Tomadas e Interruptores",
            type = ChecklistItemType.SIM_NAO,
            value = "Sim"
        )

        dao.insertSections(listOf(section.toEntity()))
        dao.insertItems(listOf(item.toEntity()))

        val retrievedSections = dao.getSectionsForInspection("insp-100").first()
        val retrievedItems = dao.getItemsForSection("sec-101").first()

        assertEquals(1, retrievedSections.size)
        assertEquals("Sala de Estar", retrievedSections[0].name)
        assertEquals(1, retrievedItems.size)
        assertEquals("Tomadas e Interruptores", retrievedItems[0].label)
    }
}
