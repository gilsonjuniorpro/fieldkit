package com.fieldkit.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.fieldkit.data.local.entity.SyncOperationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SyncOperationDao {
    @Query("SELECT * FROM sync_operations WHERE status = 'PENDENTE' ORDER BY createdAt ASC")
    fun getPendingOperations(): Flow<List<SyncOperationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOperation(operation: SyncOperationEntity): Long

    @Update
    suspend fun updateOperation(operation: SyncOperationEntity): Int

    @Query("DELETE FROM sync_operations WHERE id = :id")
    suspend fun deleteOperation(id: String): Int
}
