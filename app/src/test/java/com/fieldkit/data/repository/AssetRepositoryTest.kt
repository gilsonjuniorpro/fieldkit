package com.fieldkit.data.repository

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class AssetRepositoryTest {

    private lateinit var repository: AssetRepositoryImpl

    @Before
    fun setUp() {
        repository = AssetRepositoryImpl()
    }

    @Test
    fun findAssetByCode_returnsAsset_whenCodeMatches() = runTest {
        val asset = repository.findAssetByCode("QR-AC-101")
        assertNotNull(asset)
        assertEquals("Ar Condicionado Inverter 12000 BTUs", asset?.assetName)
    }

    @Test
    fun findAssetByCode_returnsNull_whenCodeDoesNotExist() = runTest {
        val asset = repository.findAssetByCode("INVALID-CODE")
        assertNull(asset)
    }
}
