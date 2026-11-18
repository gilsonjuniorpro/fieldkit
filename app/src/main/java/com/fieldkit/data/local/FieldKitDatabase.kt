package com.fieldkit.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.fieldkit.data.local.dao.ChecklistDao
import com.fieldkit.data.local.dao.EvidenceDao
import com.fieldkit.data.local.dao.InspectionDao
import com.fieldkit.data.local.dao.SignatureDao
import com.fieldkit.data.local.entity.ChecklistItemEntity
import com.fieldkit.data.local.entity.EvidenceEntity
import com.fieldkit.data.local.entity.InspectionEntity
import com.fieldkit.data.local.entity.InspectionSectionEntity
import com.fieldkit.data.local.entity.SignatureEntity

@Database(
    entities = [
        InspectionEntity::class,
        InspectionSectionEntity::class,
        ChecklistItemEntity::class,
        EvidenceEntity::class,
        SignatureEntity::class
    ],
    version = 4,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class FieldKitDatabase : RoomDatabase() {
    abstract fun inspectionDao(): InspectionDao
    abstract fun checklistDao(): ChecklistDao
    abstract fun evidenceDao(): EvidenceDao
    abstract fun signatureDao(): SignatureDao
}
