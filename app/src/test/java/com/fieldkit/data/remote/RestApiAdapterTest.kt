package com.fieldkit.data.remote

import com.fieldkit.data.remote.dto.InspectionDto
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class RestApiAdapterTest {

    private lateinit var adapter: RestApiAdapter

    @Before
    fun setUp() {
        adapter = RestApiAdapter()
    }

    @Test
    fun syncInspection_returnsSuccessfulResponse() = runTest {
        val dto = InspectionDto(
            id = "insp-rest-1",
            title = "Vistoria REST",
            address = "Rua REST 100",
            clientName = "Cliente REST",
            type = "ENTRADA",
            status = "PENDENTE",
            scheduledDate = "05/03/2026",
            templateVersion = 1
        )

        val response = adapter.syncInspection(dto, "idem-rest-key-1")

        assertTrue(response.success)
        assertEquals("idem-rest-key-1", response.idempotencyKey)
    }
}
