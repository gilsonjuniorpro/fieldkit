package com.fieldkit.data.repository

import com.fieldkit.data.local.dao.IncidentDao
import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import com.fieldkit.domain.model.Incident
import com.fieldkit.domain.repository.IncidentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class IncidentRepositoryImpl @Inject constructor(
    private val dao: IncidentDao
) : IncidentRepository {

    override fun getIncidentsForInspection(inspectionId: String): Flow<List<Incident>> {
        return dao.getIncidentsForInspection(inspectionId).map { list ->
            list.map { entity -> entity.toDomainModel() }
        }
    }

    override suspend fun addIncident(incident: Incident) {
        dao.insertIncident(incident.toEntity())
    }
}
