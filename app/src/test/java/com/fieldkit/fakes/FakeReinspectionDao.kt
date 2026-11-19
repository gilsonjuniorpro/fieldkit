package com.fieldkit.fakes

import com.fieldkit.data.local.dao.ReinspectionDao
import com.fieldkit.data.local.entity.ReinspectionEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeReinspectionDao : ReinspectionDao {
    private val state = MutableStateFlow<List<ReinspectionEntity>>(emptyList())

    override fun getReinspectionsForInspection(inspectionId: String): Flow<List<ReinspectionEntity>> {
        return state.map { list -> list.filter { it.originalInspectionId == inspectionId } }
    }

    override suspend fun insertReinspection(reinspection: ReinspectionEntity): Long {
        val current = state.value.toMutableList()
        current.removeAll { it.id == reinspection.id }
        current.add(reinspection)
        state.value = current
        return 1L
    }
}
