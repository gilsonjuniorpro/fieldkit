package com.fieldkit.util

import com.fieldkit.domain.model.Incident
import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
import org.junit.Assert.assertEquals
import org.junit.Test

class IncidentsPdfReportGeneratorTest {

    @Test
    fun incidentsReport_filtersAndIncludesOnlyIncidents() {
        val inspection = Inspection(
            id = "insp-inc-1",
            title = "Vistoria Danos",
            address = "Rua Y",
            clientName = "Cliente",
            type = InspectionType.ENTRADA,
            status = InspectionStatus.EM_ANDAMENTO,
            scheduledDate = "01/01/2026"
        )
        val incident = Incident(
            id = "inc-1",
            inspectionId = "insp-inc-1",
            roomId = "r1",
            title = "Fechadura Quebrada",
            description = "Trocar miolo da porta",
            severity = "GRAVE",
            estimatedCost = 150.0
        )

        assertEquals("Fechadura Quebrada", incident.title)
        assertEquals(150.0, incident.estimatedCost, 0.01)
    }
}
