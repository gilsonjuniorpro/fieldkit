package com.fieldkit.fakes

import com.fieldkit.data.local.dao.IncidentDao
import com.fieldkit.data.local.entity.IncidentEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeIncidentDao : IncidentDao {
    private val state = MutableStateFlow<List<IncidentEntity>>(emptyList())

    override fun getIncidentsForInspection(inspectionId: String): Flow<List<IncidentEntity>> {
        return state.map { list -> list.filter { it.inspectionId == inspectionId } }
    }

    override suspend fun insertIncident(incident: IncidentEntity): Long {
        val current = state.value.toMutableList()
        current.removeAll { it.id == incident.id }
        current.add(incident)
        state.value = current
        return 1L
    }
}
