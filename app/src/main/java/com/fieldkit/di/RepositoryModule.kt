package com.fieldkit.di

import com.fieldkit.data.repository.AssetRepositoryImpl
import com.fieldkit.data.repository.AuditRepositoryImpl
import com.fieldkit.data.repository.AuthRepositoryImpl
import com.fieldkit.data.repository.ChecklistRepositoryImpl
import com.fieldkit.data.repository.EvidenceRepositoryImpl
import com.fieldkit.data.repository.IncidentRepositoryImpl
import com.fieldkit.data.repository.InspectionRepositoryImpl
import com.fieldkit.data.repository.MeterReadingRepositoryImpl
import com.fieldkit.data.repository.PhotoAnnotationRepositoryImpl
import com.fieldkit.data.repository.ReinspectionRepositoryImpl
import com.fieldkit.data.repository.ReportRevisionRepositoryImpl
import com.fieldkit.data.repository.SignatureRepositoryImpl
import com.fieldkit.data.repository.SyncPreferencesRepositoryImpl
import com.fieldkit.data.repository.SyncRepositoryImpl
import com.fieldkit.data.repository.VoiceNoteRepositoryImpl
import com.fieldkit.domain.repository.AssetRepository
import com.fieldkit.domain.repository.AuditRepository
import com.fieldkit.domain.repository.AuthRepository
import com.fieldkit.domain.repository.ChecklistRepository
import com.fieldkit.domain.repository.EvidenceRepository
import com.fieldkit.domain.repository.IncidentRepository
import com.fieldkit.domain.repository.InspectionRepository
import com.fieldkit.domain.repository.MeterReadingRepository
import com.fieldkit.domain.repository.PhotoAnnotationRepository
import com.fieldkit.domain.repository.ReinspectionRepository
import com.fieldkit.domain.repository.ReportRevisionRepository
import com.fieldkit.domain.repository.SignatureRepository
import com.fieldkit.domain.repository.SyncPreferencesRepository
import com.fieldkit.domain.repository.SyncRepository
import com.fieldkit.domain.repository.VoiceNoteRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindInspectionRepository(
        impl: InspectionRepositoryImpl
    ): InspectionRepository

    @Binds
    @Singleton
    abstract fun bindChecklistRepository(
        impl: ChecklistRepositoryImpl
    ): ChecklistRepository

    @Binds
    @Singleton
    abstract fun bindEvidenceRepository(
        impl: EvidenceRepositoryImpl
    ): EvidenceRepository

    @Binds
    @Singleton
    abstract fun bindSignatureRepository(
        impl: SignatureRepositoryImpl
    ): SignatureRepository

    @Binds
    @Singleton
    abstract fun bindSyncRepository(
        impl: SyncRepositoryImpl
    ): SyncRepository

    @Binds
    @Singleton
    abstract fun bindPhotoAnnotationRepository(
        impl: PhotoAnnotationRepositoryImpl
    ): PhotoAnnotationRepository

    @Binds
    @Singleton
    abstract fun bindMeterReadingRepository(
        impl: MeterReadingRepositoryImpl
    ): MeterReadingRepository

    @Binds
    @Singleton
    abstract fun bindIncidentRepository(
        impl: IncidentRepositoryImpl
    ): IncidentRepository

    @Binds
    @Singleton
    abstract fun bindVoiceNoteRepository(
        impl: VoiceNoteRepositoryImpl
    ): VoiceNoteRepository

    @Binds
    @Singleton
    abstract fun bindAssetRepository(
        impl: AssetRepositoryImpl
    ): AssetRepository

    @Binds
    @Singleton
    abstract fun bindReinspectionRepository(
        impl: ReinspectionRepositoryImpl
    ): ReinspectionRepository

    @Binds
    @Singleton
    abstract fun bindSyncPreferencesRepository(
        impl: SyncPreferencesRepositoryImpl
    ): SyncPreferencesRepository

    @Binds
    @Singleton
    abstract fun bindReportRevisionRepository(
        impl: ReportRevisionRepositoryImpl
    ): ReportRevisionRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindAuditRepository(
        impl: AuditRepositoryImpl
    ): AuditRepository
}
