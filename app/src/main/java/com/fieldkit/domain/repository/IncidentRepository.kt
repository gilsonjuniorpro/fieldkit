package com.fieldkit.domain.repository

import com.fieldkit.domain.model.Incident
import kotlinx.coroutines.flow.Flow

interface IncidentRepository {
    fun getIncidentsForInspection(inspectionId: String): Flow<List<Incident>>
    suspend fun addIncident(incident: Incident)
}
