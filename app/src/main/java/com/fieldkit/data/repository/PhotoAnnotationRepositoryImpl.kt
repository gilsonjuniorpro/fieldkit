package com.fieldkit.data.repository

import com.fieldkit.data.local.dao.PhotoAnnotationDao
import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import com.fieldkit.domain.model.PhotoAnnotation
import com.fieldkit.domain.repository.PhotoAnnotationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PhotoAnnotationRepositoryImpl @Inject constructor(
    private val dao: PhotoAnnotationDao
) : PhotoAnnotationRepository {

    override fun getAnnotationsForEvidence(evidenceId: String): Flow<List<PhotoAnnotation>> {
        return dao.getAnnotationsForEvidence(evidenceId).map { list ->
            list.map { entity -> entity.toDomainModel() }
        }
    }

    override suspend fun saveAnnotation(annotation: PhotoAnnotation) {
        dao.insertAnnotation(annotation.toEntity())
    }
}
