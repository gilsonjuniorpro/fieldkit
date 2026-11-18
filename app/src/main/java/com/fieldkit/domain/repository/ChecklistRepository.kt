package com.fieldkit.domain.repository

import com.fieldkit.domain.model.ChecklistItem
import com.fieldkit.domain.model.InspectionSection
import kotlinx.coroutines.flow.Flow

interface ChecklistRepository {
    fun getSectionsForInspection(inspectionId: String): Flow<List<InspectionSection>>
    fun getItemsForSection(sectionId: String): Flow<List<ChecklistItem>>
    suspend fun updateChecklistItem(item: ChecklistItem)
    suspend fun seedChecklistForInspection(inspectionId: String)
}
