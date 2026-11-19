package com.fieldkit.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.fieldkit.data.local.dao.AuditLogDao
import com.fieldkit.data.local.dao.ChecklistDao
import com.fieldkit.data.local.dao.EvidenceDao
import com.fieldkit.data.local.dao.IncidentDao
import com.fieldkit.data.local.dao.InspectionDao
import com.fieldkit.data.local.dao.MeterReadingDao
import com.fieldkit.data.local.dao.PhotoAnnotationDao
import com.fieldkit.data.local.dao.ReinspectionDao
import com.fieldkit.data.local.dao.ReportRevisionDao
import com.fieldkit.data.local.dao.SignatureDao
import com.fieldkit.data.local.dao.SyncOperationDao
import com.fieldkit.data.local.dao.VoiceNoteDao
import com.fieldkit.data.local.entity.AuditLogEntity
import com.fieldkit.data.local.entity.ChecklistItemEntity
import com.fieldkit.data.local.entity.EvidenceEntity
import com.fieldkit.data.local.entity.IncidentEntity
import com.fieldkit.data.local.entity.InspectionEntity
import com.fieldkit.data.local.entity.InspectionSectionEntity
import com.fieldkit.data.local.entity.MeterReadingEntity
import com.fieldkit.data.local.entity.PhotoAnnotationEntity
import com.fieldkit.data.local.entity.ReinspectionEntity
import com.fieldkit.data.local.entity.ReportRevisionEntity
import com.fieldkit.data.local.entity.SignatureEntity
import com.fieldkit.data.local.entity.SyncOperationEntity
import com.fieldkit.data.local.entity.VoiceNoteEntity

@Database(
    entities = [
        InspectionEntity::class,
        InspectionSectionEntity::class,
        ChecklistItemEntity::class,
        EvidenceEntity::class,
        SignatureEntity::class,
        SyncOperationEntity::class,
        PhotoAnnotationEntity::class,
        MeterReadingEntity::class,
        IncidentEntity::class,
        VoiceNoteEntity::class,
        ReinspectionEntity::class,
        ReportRevisionEntity::class,
        AuditLogEntity::class
    ],
    version = 12,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class FieldKitDatabase : RoomDatabase() {
    abstract fun inspectionDao(): InspectionDao
    abstract fun checklistDao(): ChecklistDao
    abstract fun evidenceDao(): EvidenceDao
    abstract fun signatureDao(): SignatureDao
    abstract fun syncOperationDao(): SyncOperationDao
    abstract fun photoAnnotationDao(): PhotoAnnotationDao
    abstract fun meterReadingDao(): MeterReadingDao
    abstract fun incidentDao(): IncidentDao
    abstract fun voiceNoteDao(): VoiceNoteDao
    abstract fun reinspectionDao(): ReinspectionDao
    abstract fun reportRevisionDao(): ReportRevisionDao
    abstract fun auditLogDao(): AuditLogDao
}
