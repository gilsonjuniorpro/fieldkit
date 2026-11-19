package com.fieldkit.data.repository

import com.fieldkit.domain.model.PhotoAnnotation
import com.fieldkit.fakes.FakePhotoAnnotationDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class PhotoAnnotationRepositoryTest {

    private lateinit var dao: FakePhotoAnnotationDao
    private lateinit var repository: PhotoAnnotationRepositoryImpl

    @Before
    fun setUp() {
        dao = FakePhotoAnnotationDao()
        repository = PhotoAnnotationRepositoryImpl(dao)
    }

    @Test
    fun saveAnnotation_storesAnnotationInDao() = runTest {
        val ann = PhotoAnnotation(
            id = "ann-1",
            evidenceId = "ev-100",
            annotatedFilePath = "/path/ann.jpg",
            notes = "Dano na pintura"
        )

        repository.saveAnnotation(ann)

        val list = repository.getAnnotationsForEvidence("ev-100").first()
        assertEquals(1, list.size)
        assertEquals("Dano na pintura", list[0].notes)
    }
}
