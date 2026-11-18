package com.fieldkit.fakes

import com.fieldkit.data.local.dao.ChecklistDao
import com.fieldkit.data.local.entity.ChecklistItemEntity
import com.fieldkit.data.local.entity.InspectionSectionEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeChecklistDao : ChecklistDao {
    private val sectionsState = MutableStateFlow<List<InspectionSectionEntity>>(emptyList())
    private val itemsState = MutableStateFlow<List<ChecklistItemEntity>>(emptyList())

    override fun getSectionsForInspection(inspectionId: String): Flow<List<InspectionSectionEntity>> {
        return sectionsState.map { list -> list.filter { it.inspectionId == inspectionId } }
    }

    override fun getItemsForSection(sectionId: String): Flow<List<ChecklistItemEntity>> {
        return itemsState.map { list -> list.filter { it.sectionId == sectionId } }
    }

    override fun getItemsForInspection(inspectionId: String): Flow<List<ChecklistItemEntity>> {
        return itemsState.map { list -> list.filter { it.inspectionId == inspectionId } }
    }

    override suspend fun insertSections(sections: List<InspectionSectionEntity>): List<Long> {
        val current = sectionsState.value.toMutableList()
        sections.forEach { newSec ->
            current.removeAll { it.id == newSec.id }
            current.add(newSec)
        }
        sectionsState.value = current
        return sections.map { 1L }
    }

    override suspend fun insertItems(items: List<ChecklistItemEntity>): List<Long> {
        val current = itemsState.value.toMutableList()
        items.forEach { newItem ->
            current.removeAll { it.id == newItem.id }
            current.add(newItem)
        }
        itemsState.value = current
        return items.map { 1L }
    }

    override suspend fun updateItem(item: ChecklistItemEntity): Int {
        val current = itemsState.value.toMutableList()
        current.removeAll { it.id == item.id }
        current.add(item)
        itemsState.value = current
        return 1
    }
}
