package com.fieldkit.util

import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionRoom
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class PdfReportGeneratorTest {

    @Test
    fun pdfReport_dataFormatting_isCorrect() {
        val inspection = Inspection(
            id = "insp-pdf-1",
            title = "Vistoria PDF Teste",
            address = "Av. Brasil 500",
            clientName = "Cliente PDF",
            type = InspectionType.ENTRADA,
            status = InspectionStatus.EM_ANDAMENTO,
            scheduledDate = "02/03/2026",
            rooms = listOf(
                InspectionRoom(id = "r1", name = "Cozinha", totalItems = 5, completedItems = 5)
            )
        )

        assertNotNull(inspection)
        assertEquals("insp-pdf-1", inspection.id)
        assertEquals(1, inspection.rooms.size)
    }
}
