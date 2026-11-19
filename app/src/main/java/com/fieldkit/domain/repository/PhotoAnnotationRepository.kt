package com.fieldkit.domain.repository

import com.fieldkit.domain.model.PhotoAnnotation
import kotlinx.coroutines.flow.Flow

interface PhotoAnnotationRepository {
    fun getAnnotationsForEvidence(evidenceId: String): Flow<List<PhotoAnnotation>>
    suspend fun saveAnnotation(annotation: PhotoAnnotation)
}
