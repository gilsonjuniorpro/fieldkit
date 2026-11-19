package com.fieldkit.domain.repository

import com.fieldkit.domain.model.MeterReading
import kotlinx.coroutines.flow.Flow

interface MeterReadingRepository {
    fun getReadingsForInspection(inspectionId: String): Flow<List<MeterReading>>
    suspend fun addReading(reading: MeterReading)
}
