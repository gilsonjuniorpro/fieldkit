package com.fieldkit.di

import com.fieldkit.data.repository.ChecklistRepositoryImpl
import com.fieldkit.data.repository.EvidenceRepositoryImpl
import com.fieldkit.data.repository.InspectionRepositoryImpl
import com.fieldkit.domain.repository.ChecklistRepository
import com.fieldkit.domain.repository.EvidenceRepository
import com.fieldkit.domain.repository.InspectionRepository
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
}
