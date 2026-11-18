package com.fieldkit.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.fieldkit.data.local.entity.ChecklistItemEntity
import com.fieldkit.data.local.entity.InspectionSectionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ChecklistDao {
    @Query("SELECT * FROM inspection_sections WHERE inspectionId = :inspectionId ORDER BY `order` ASC")
    fun getSectionsForInspection(inspectionId: String): Flow<List<InspectionSectionEntity>>

    @Query("SELECT * FROM checklist_items WHERE sectionId = :sectionId")
    fun getItemsForSection(sectionId: String): Flow<List<ChecklistItemEntity>>

    @Query("SELECT * FROM checklist_items WHERE inspectionId = :inspectionId")
    fun getItemsForInspection(inspectionId: String): Flow<List<ChecklistItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSections(sections: List<InspectionSectionEntity>): List<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItems(items: List<ChecklistItemEntity>): List<Long>

    @Update
    suspend fun updateItem(item: ChecklistItemEntity): Int
}
