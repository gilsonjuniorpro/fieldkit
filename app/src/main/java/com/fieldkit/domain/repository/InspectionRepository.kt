package com.fieldkit.domain.repository

import com.fieldkit.domain.model.Inspection
import kotlinx.coroutines.flow.Flow

interface InspectionRepository {
    fun getInspections(): Flow<List<Inspection>>
    fun getInspectionById(id: String): Flow<Inspection?>
    suspend fun insertInspection(inspection: Inspection)
    suspend fun updateInspection(inspection: Inspection)
    suspend fun deleteInspection(id: String)
    suspend fun createExitInspection(entryInspectionId: String): Inspection?
    suspend fun seedInitialData()
}
