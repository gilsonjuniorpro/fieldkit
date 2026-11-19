package com.fieldkit.fakes

import com.fieldkit.data.local.dao.PhotoAnnotationDao
import com.fieldkit.data.local.entity.PhotoAnnotationEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakePhotoAnnotationDao : PhotoAnnotationDao {
    private val state = MutableStateFlow<List<PhotoAnnotationEntity>>(emptyList())

    override fun getAnnotationsForEvidence(evidenceId: String): Flow<List<PhotoAnnotationEntity>> {
        return state.map { list -> list.filter { it.evidenceId == evidenceId } }
    }

    override suspend fun insertAnnotation(annotation: PhotoAnnotationEntity): Long {
        val current = state.value.toMutableList()
        current.removeAll { it.id == annotation.id }
        current.add(annotation)
        state.value = current
        return 1L
    }
}
