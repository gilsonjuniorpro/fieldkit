package com.fieldkit.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.fieldkit.data.local.entity.PhotoAnnotationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PhotoAnnotationDao {
    @Query("SELECT * FROM photo_annotations WHERE evidenceId = :evidenceId")
    fun getAnnotationsForEvidence(evidenceId: String): Flow<List<PhotoAnnotationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnnotation(annotation: PhotoAnnotationEntity): Long
}
