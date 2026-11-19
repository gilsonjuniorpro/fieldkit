package com.fieldkit.domain.repository

import com.fieldkit.domain.model.AuditLogEntry
import kotlinx.coroutines.flow.Flow

interface AuditRepository {
    fun getAuditLogsForInspection(inspectionId: String): Flow<List<AuditLogEntry>>
    suspend fun recordLog(entry: AuditLogEntry)
}
