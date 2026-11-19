package com.fieldkit.util

import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.NotificationAlert
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationAlertManager @Inject constructor() {

    fun generateAlerts(inspections: List<Inspection>): List<NotificationAlert> {
        val alerts = mutableListOf<NotificationAlert>()

        inspections.forEach { inspection ->
            if (inspection.status == InspectionStatus.PENDENTE) {
                alerts.add(
                    NotificationAlert(
                        id = "alert-${inspection.id}",
                        title = "Vistoria Pendente",
                        message = "A vistoria '${inspection.title}' aguarda preenchimento.",
                        type = "ALERTA_PRAZO"
                    )
                )
            }
        }
        return alerts
    }
}
