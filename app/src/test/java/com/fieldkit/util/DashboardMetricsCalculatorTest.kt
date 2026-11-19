package com.fieldkit.util

import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionRoom
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
import com.fieldkit.domain.model.SyncOperation
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class DashboardMetricsCalculatorTest {

    private lateinit var calculator: DashboardMetricsCalculator

    @Before
    fun setUp() {
        calculator = DashboardMetricsCalculator()
    }

    @Test
    fun calculate_aggregatesMetricsCorrectly() {
        val inspections = listOf(
            Inspection(
                id = "insp-1",
                title = "Vistoria 1",
                address = "Rua 1",
                clientName = "Cliente 1",
                type = InspectionType.ENTRADA,
                status = InspectionStatus.CONCLUIDA,
                scheduledDate = "01/01/2026",
                rooms = listOf(InspectionRoom(id = "r1", name = "Sala", totalItems = 5, completedItems = 5, hasIssues = true))
            ),
            Inspection(
                id = "insp-2",
                title = "Vistoria 2",
                address = "Rua 2",
                clientName = "Cliente 2",
                type = InspectionType.SAIDA,
                status = InspectionStatus.PENDENTE,
                scheduledDate = "02/01/2026"
            )
        )

        val syncOps = listOf(
            SyncOperation(id = "op-1", inspectionId = "insp-1", operationType = "UPLOAD", idempotencyKey = "key-1")
        )

        val metrics = calculator.calculate(inspections, syncOps)

        assertEquals(2, metrics.totalInspections)
        assertEquals(1, metrics.completedCount)
        assertEquals(1, metrics.pendingSyncCount)
        assertEquals(1, metrics.totalIssuesFound)
    }
}
