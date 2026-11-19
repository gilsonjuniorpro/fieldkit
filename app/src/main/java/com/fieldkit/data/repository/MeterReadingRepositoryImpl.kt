package com.fieldkit.data.repository

import com.fieldkit.data.local.dao.MeterReadingDao
import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import com.fieldkit.domain.model.MeterReading
import com.fieldkit.domain.repository.MeterReadingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MeterReadingRepositoryImpl @Inject constructor(
    private val dao: MeterReadingDao
) : MeterReadingRepository {

    override fun getReadingsForInspection(inspectionId: String): Flow<List<MeterReading>> {
        return dao.getReadingsForInspection(inspectionId).map { list ->
            list.map { entity -> entity.toDomainModel() }
        }
    }

    override suspend fun addReading(reading: MeterReading) {
        dao.insertReading(reading.toEntity())
    }
}
