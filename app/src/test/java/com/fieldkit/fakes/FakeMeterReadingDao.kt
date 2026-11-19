package com.fieldkit.fakes

import com.fieldkit.data.local.dao.MeterReadingDao
import com.fieldkit.data.local.entity.MeterReadingEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeMeterReadingDao : MeterReadingDao {
    private val state = MutableStateFlow<List<MeterReadingEntity>>(emptyList())

    override fun getReadingsForInspection(inspectionId: String): Flow<List<MeterReadingEntity>> {
        return state.map { list -> list.filter { it.inspectionId == inspectionId } }
    }

    override suspend fun insertReading(reading: MeterReadingEntity): Long {
        val current = state.value.toMutableList()
        current.removeAll { it.id == reading.id }
        current.add(reading)
        state.value = current
        return 1L
    }
}
