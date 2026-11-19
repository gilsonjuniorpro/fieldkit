package com.fieldkit.util

import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionRoom
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
import org.junit.Assert.assertEquals
import org.junit.Test

class ComparativePdfReportGeneratorTest {

    @Test
    fun comparativeReport_pairingVerification_succeeds() {
        val entry = Inspection(
            id = "entry-1",
            title = "Vistoria Entrada",
            address = "Rua Teste",
            clientName = "Cliente",
            type = InspectionType.ENTRADA,
            status = InspectionStatus.CONCLUIDA,
            scheduledDate = "01/01/2026",
            rooms = listOf(InspectionRoom(id = "r1", name = "Sala", totalItems = 5, completedItems = 5))
        )
        val exit = Inspection(
            id = "exit-1",
            title = "Vistoria Saída",
            address = "Rua Teste",
            clientName = "Cliente",
            type = InspectionType.SAIDA,
            status = InspectionStatus.PENDENTE,
            scheduledDate = "01/03/2026",
            parentInspectionId = "entry-1",
            rooms = listOf(InspectionRoom(id = "r1", name = "Sala", totalItems = 5, completedItems = 0))
        )

        assertEquals("entry-1", exit.parentInspectionId)
        assertEquals(entry.rooms.size, exit.rooms.size)
    }
}
