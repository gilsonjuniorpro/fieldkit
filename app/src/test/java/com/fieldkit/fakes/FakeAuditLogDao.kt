package com.fieldkit.fakes

import com.fieldkit.data.local.dao.AuditLogDao
import com.fieldkit.data.local.entity.AuditLogEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeAuditLogDao : AuditLogDao {
    private val state = MutableStateFlow<List<AuditLogEntity>>(emptyList())

    override fun getAuditLogsForInspection(inspectionId: String): Flow<List<AuditLogEntity>> {
        return state.map { list -> list.filter { it.inspectionId == inspectionId } }
    }

    override suspend fun insertLog(log: AuditLogEntity): Long {
        val current = state.value.toMutableList()
        current.removeAll { it.id == log.id }
        current.add(log)
        state.value = current
        return 1L
    }
}
