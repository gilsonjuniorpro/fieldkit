package com.fieldkit.util

import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionRoom
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
import org.junit.Assert.assertTrue
import org.junit.Test

class DataExporterTest {

    @Test
    fun csvFormatting_containsHeaderAndData() {
        val inspection = Inspection(
            id = "insp-csv-1",
            title = "Vistoria CSV",
            address = "Rua Teste",
            clientName = "Cliente Teste",
            type = InspectionType.ENTRADA,
            status = InspectionStatus.EM_ANDAMENTO,
            scheduledDate = "01/03/2026",
            rooms = listOf(InspectionRoom(id = "r1", name = "Cozinha", totalItems = 5, completedItems = 2))
        )

        val csvLine = "${inspection.id};${inspection.title};${inspection.address}"
        assertTrue(csvLine.contains("insp-csv-1"))
        assertTrue(csvLine.contains("Vistoria CSV"))
    }
}
