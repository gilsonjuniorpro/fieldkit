package com.fieldkit.fakes

import com.fieldkit.data.local.dao.ReportRevisionDao
import com.fieldkit.data.local.entity.ReportRevisionEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeReportRevisionDao : ReportRevisionDao {
    private val state = MutableStateFlow<List<ReportRevisionEntity>>(emptyList())

    override fun getRevisionsForInspection(inspectionId: String): Flow<List<ReportRevisionEntity>> {
        return state.map { list -> list.filter { it.inspectionId == inspectionId } }
    }

    override suspend fun insertRevision(revision: ReportRevisionEntity): Long {
        val current = state.value.toMutableList()
        current.removeAll { it.id == revision.id }
        current.add(revision)
        state.value = current
        return 1L
    }
}
