package com.fieldkit.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.fieldkit.data.local.entity.ReportRevisionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReportRevisionDao {
    @Query("SELECT * FROM report_revisions WHERE inspectionId = :inspectionId ORDER BY revisionNumber DESC")
    fun getRevisionsForInspection(inspectionId: String): Flow<List<ReportRevisionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRevision(revision: ReportRevisionEntity): Long
}
