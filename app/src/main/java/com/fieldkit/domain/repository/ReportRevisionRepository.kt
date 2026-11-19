package com.fieldkit.domain.repository

import com.fieldkit.domain.model.ReportRevision
import kotlinx.coroutines.flow.Flow

interface ReportRevisionRepository {
    fun getRevisionsForInspection(inspectionId: String): Flow<List<ReportRevision>>
    suspend fun addRevision(revision: ReportRevision)
}
