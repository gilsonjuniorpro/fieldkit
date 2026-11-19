package com.fieldkit.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class ConflictResolverTest {

    private lateinit var resolver: ConflictResolver

    @Before
    fun setUp() {
        resolver = ConflictResolver()
    }

    @Test
    fun resolveFieldConflict_autoMerges_whenValuesAreEqual() {
        val result = resolver.resolveFieldConflict("item-1", "Bom", "Bom")
        assertFalse(result.hasConflict)
        assertEquals("Bom", result.resolvedValue)
    }

    @Test
    fun resolveFieldConflict_autoMerges_whenLocalIsBlank() {
        val result = resolver.resolveFieldConflict("item-2", "", "Novo Valor Remote")
        assertFalse(result.hasConflict)
        assertEquals("Novo Valor Remote", result.resolvedValue)
    }

    @Test
    fun resolveFieldConflict_flagsConflict_whenValuesDiverge() {
        val result = resolver.resolveFieldConflict("item-3", "Local Editado", "Remoto Alterado")
        assertTrue(result.hasConflict)
    }
}
