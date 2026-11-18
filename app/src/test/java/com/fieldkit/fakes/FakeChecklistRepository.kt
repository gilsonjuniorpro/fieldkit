package com.fieldkit.fakes

import com.fieldkit.domain.model.ChecklistItem
import com.fieldkit.domain.model.ChecklistItemType
import com.fieldkit.domain.model.InspectionSection
import com.fieldkit.domain.repository.ChecklistRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeChecklistRepository : ChecklistRepository {
    private val sectionsState = MutableStateFlow<List<InspectionSection>>(emptyList())
    private val itemsState = MutableStateFlow<List<ChecklistItem>>(emptyList())

    override fun getSectionsForInspection(inspectionId: String): Flow<List<InspectionSection>> {
        return sectionsState.map { list -> list.filter { it.inspectionId == inspectionId } }
    }

    override fun getItemsForSection(sectionId: String): Flow<List<ChecklistItem>> {
        return itemsState.map { list -> list.filter { it.sectionId == sectionId } }
    }

    override suspend fun updateChecklistItem(item: ChecklistItem) {
        val current = itemsState.value.toMutableList()
        current.removeAll { it.id == item.id }
        current.add(item)
        itemsState.value = current
    }

    override suspend fun seedChecklistForInspection(inspectionId: String) {
        val sec = InspectionSection(id = "sec-1", inspectionId = inspectionId, name = "Pintura", order = 1)
        val item = ChecklistItem(id = "item-1", sectionId = "sec-1", inspectionId = inspectionId, label = "Estado da Parede", type = ChecklistItemType.TEXTO, value = "Bom")
        sectionsState.value = listOf(sec)
        itemsState.value = listOf(item)
    }
}
