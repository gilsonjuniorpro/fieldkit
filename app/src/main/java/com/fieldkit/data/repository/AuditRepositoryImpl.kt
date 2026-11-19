package com.fieldkit.data.repository

import com.fieldkit.data.local.dao.AuditLogDao
import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import com.fieldkit.domain.model.AuditLogEntry
import com.fieldkit.domain.repository.AuditRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuditRepositoryImpl @Inject constructor(
    private val dao: AuditLogDao
) : AuditRepository {

    override fun getAuditLogsForInspection(inspectionId: String): Flow<List<AuditLogEntry>> {
        return dao.getAuditLogsForInspection(inspectionId).map { list ->
            list.map { entity -> entity.toDomainModel() }
        }
    }

    override suspend fun recordLog(entry: AuditLogEntry) {
        dao.insertLog(entry.toEntity())
    }
}
