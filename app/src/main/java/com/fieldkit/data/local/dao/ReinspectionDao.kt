package com.fieldkit.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.fieldkit.data.local.entity.ReinspectionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReinspectionDao {
    @Query("SELECT * FROM reinspections WHERE originalInspectionId = :inspectionId")
    fun getReinspectionsForInspection(inspectionId: String): Flow<List<ReinspectionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReinspection(reinspection: ReinspectionEntity): Long
}
