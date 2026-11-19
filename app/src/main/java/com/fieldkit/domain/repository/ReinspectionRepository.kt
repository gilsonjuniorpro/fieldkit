package com.fieldkit.domain.repository

import com.fieldkit.domain.model.Reinspection
import kotlinx.coroutines.flow.Flow

interface ReinspectionRepository {
    fun getReinspectionsForInspection(inspectionId: String): Flow<List<Reinspection>>
    suspend fun createReinspection(reinspection: Reinspection)
}
