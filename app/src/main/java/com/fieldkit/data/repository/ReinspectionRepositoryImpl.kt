package com.fieldkit.data.repository

import com.fieldkit.data.local.dao.ReinspectionDao
import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import com.fieldkit.domain.model.Reinspection
import com.fieldkit.domain.repository.ReinspectionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReinspectionRepositoryImpl @Inject constructor(
    private val dao: ReinspectionDao
) : ReinspectionRepository {

    override fun getReinspectionsForInspection(inspectionId: String): Flow<List<Reinspection>> {
        return dao.getReinspectionsForInspection(inspectionId).map { list ->
            list.map { entity -> entity.toDomainModel() }
        }
    }

    override suspend fun createReinspection(reinspection: Reinspection) {
        dao.insertReinspection(reinspection.toEntity())
    }
}
