package com.fieldkit.data.repository

import com.fieldkit.data.local.dao.ReportRevisionDao
import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import com.fieldkit.domain.model.ReportRevision
import com.fieldkit.domain.repository.ReportRevisionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReportRevisionRepositoryImpl @Inject constructor(
    private val dao: ReportRevisionDao
) : ReportRevisionRepository {

    override fun getRevisionsForInspection(inspectionId: String): Flow<List<ReportRevision>> {
        return dao.getRevisionsForInspection(inspectionId).map { list ->
            list.map { entity -> entity.toDomainModel() }
        }
    }

    override suspend fun addRevision(revision: ReportRevision) {
        dao.insertRevision(revision.toEntity())
    }
}
