package com.fieldkit.util

import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class NotificationAlertManagerTest {

    private lateinit var manager: NotificationAlertManager

    @Before
    fun setUp() {
        manager = NotificationAlertManager()
    }

    @Test
    fun generateAlerts_createsAlert_forPendingInspection() {
        val pendingInspection = Inspection(
            id = "insp-p-1",
            title = "Vistoria Pendente Teste",
            address = "Rua Teste",
            clientName = "Cliente",
            type = InspectionType.ENTRADA,
            status = InspectionStatus.PENDENTE,
            scheduledDate = "01/03/2026"
        )

        val alerts = manager.generateAlerts(listOf(pendingInspection))

        assertEquals(1, alerts.size)
        assertEquals("Vistoria Pendente", alerts[0].title)
    }
}
