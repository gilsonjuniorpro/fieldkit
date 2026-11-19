package com.fieldkit.util

import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
import com.fieldkit.domain.model.RecurringSchedule
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RecurringScheduler @Inject constructor() {

    fun generateNextInspection(schedule: RecurringSchedule): Inspection {
        return Inspection(
            id = "rec-${System.currentTimeMillis()}",
            title = "Vistoria Periódica (${schedule.frequencyDays} dias)",
            address = schedule.propertyAddress,
            clientName = "Proprietário",
            type = InspectionType.ENTRADA,
            status = InspectionStatus.PENDENTE,
            scheduledDate = schedule.nextDueDate
        )
    }
}
