package com.fieldkit.di

import android.content.Context
import androidx.room.Room
import com.fieldkit.data.local.FieldKitDatabase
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
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideFieldKitDatabase(
        @ApplicationContext context: Context
    ): FieldKitDatabase {
        return Room.databaseBuilder(
            context,
            FieldKitDatabase::class.java,
            "fieldkit_db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    fun provideInspectionDao(database: FieldKitDatabase): InspectionDao {
        return database.inspectionDao()
    }

    @Provides
    fun provideChecklistDao(database: FieldKitDatabase): ChecklistDao {
        return database.checklistDao()
    }

    @Provides
    fun provideEvidenceDao(database: FieldKitDatabase): EvidenceDao {
        return database.evidenceDao()
    }

    @Provides
    fun provideSignatureDao(database: FieldKitDatabase): SignatureDao {
        return database.signatureDao()
    }

    @Provides
    fun provideSyncOperationDao(database: FieldKitDatabase): SyncOperationDao {
        return database.syncOperationDao()
    }

    @Provides
    fun providePhotoAnnotationDao(database: FieldKitDatabase): PhotoAnnotationDao {
        return database.photoAnnotationDao()
    }

    @Provides
    fun provideMeterReadingDao(database: FieldKitDatabase): MeterReadingDao {
        return database.meterReadingDao()
    }

    @Provides
    fun provideIncidentDao(database: FieldKitDatabase): IncidentDao {
        return database.incidentDao()
    }

    @Provides
    fun provideVoiceNoteDao(database: FieldKitDatabase): VoiceNoteDao {
        return database.voiceNoteDao()
    }

    @Provides
    fun provideReinspectionDao(database: FieldKitDatabase): ReinspectionDao {
        return database.reinspectionDao()
    }

    @Provides
    fun provideReportRevisionDao(database: FieldKitDatabase): ReportRevisionDao {
        return database.reportRevisionDao()
    }

    @Provides
    fun provideAuditLogDao(database: FieldKitDatabase): AuditLogDao {
        return database.auditLogDao()
    }
}
