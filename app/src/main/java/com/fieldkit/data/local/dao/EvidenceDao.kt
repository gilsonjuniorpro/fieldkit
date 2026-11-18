package com.fieldkit.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.fieldkit.data.local.entity.EvidenceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EvidenceDao {
    @Query("SELECT * FROM evidences WHERE inspectionId = :inspectionId ORDER BY createdAt DESC")
    fun getEvidencesForInspection(inspectionId: String): Flow<List<EvidenceEntity>>

    @Query("SELECT * FROM evidences WHERE roomId = :roomId ORDER BY createdAt DESC")
    fun getEvidencesForRoom(roomId: String): Flow<List<EvidenceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvidence(evidence: EvidenceEntity): Long

    @Query("DELETE FROM evidences WHERE id = :id")
    suspend fun deleteEvidence(id: String): Int
}
