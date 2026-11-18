package com.fieldkit.data.remote

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class MockRemoteDataSourceTest {

    private lateinit var remoteDataSource: MockRemoteDataSource

    @Before
    fun setUp() {
        remoteDataSource = MockRemoteDataSource()
    }

    @Test
    fun sendInspection_returnsTrue_idempotently() = runTest {
        val key = "idem-key-123"
        val result1 = remoteDataSource.sendInspection(key, "insp-1")
        val result2 = remoteDataSource.sendInspection(key, "insp-1")

        assertTrue(result1)
        assertTrue(result2)
    }

    @Test
    fun uploadEvidence_returnsTrue_idempotently() = runTest {
        val key = "idem-key-456"
        val result1 = remoteDataSource.uploadEvidence(key, "/file.jpg")
        val result2 = remoteDataSource.uploadEvidence(key, "/file.jpg")

        assertTrue(result1)
        assertTrue(result2)
    }
}
