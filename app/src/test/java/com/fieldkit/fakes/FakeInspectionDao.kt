package com.fieldkit.fakes

import com.fieldkit.data.local.dao.InspectionDao
import com.fieldkit.data.local.entity.InspectionEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeInspectionDao : InspectionDao {
    private val entitiesState = MutableStateFlow<List<InspectionEntity>>(emptyList())

    override fun getInspections(): Flow<List<InspectionEntity>> = entitiesState

    override fun getInspectionById(id: String): Flow<InspectionEntity?> {
        return entitiesState.map { list -> list.find { it.id == id } }
    }

    override suspend fun getCount(): Int = entitiesState.value.size

    override suspend fun insertInspection(inspection: InspectionEntity): Long {
        val current = entitiesState.value.toMutableList()
        current.removeAll { it.id == inspection.id }
        current.add(inspection)
        entitiesState.value = current
        return 1L
    }

    override suspend fun insertInspections(inspections: List<InspectionEntity>): List<Long> {
        val current = entitiesState.value.toMutableList()
        inspections.forEach { newEntity ->
            current.removeAll { it.id == newEntity.id }
            current.add(newEntity)
        }
        entitiesState.value = current
        return inspections.map { 1L }
    }

    override suspend fun updateInspection(inspection: InspectionEntity): Int {
        insertInspection(inspection)
        return 1
    }

    override suspend fun deleteInspection(id: String): Int {
        val current = entitiesState.value.toMutableList()
        val removed = current.removeAll { it.id == id }
        entitiesState.value = current
        return if (removed) 1 else 0
    }
}
