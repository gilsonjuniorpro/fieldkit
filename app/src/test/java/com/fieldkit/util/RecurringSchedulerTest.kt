package com.fieldkit.util

import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.RecurringSchedule
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class RecurringSchedulerTest {

    private lateinit var scheduler: RecurringScheduler

    @Before
    fun setUp() {
        scheduler = RecurringScheduler()
    }

    @Test
    fun generateNextInspection_createsPendingInspectionWithScheduleAddress() {
        val schedule = RecurringSchedule(id = "sch-1", propertyAddress = "Av. Paulista 1000", frequencyDays = 180, nextDueDate = "01/09/2026")
        val inspection = scheduler.generateNextInspection(schedule)

        assertEquals("Av. Paulista 1000", inspection.address)
        assertEquals(InspectionStatus.PENDENTE, inspection.status)
        assertEquals("01/09/2026", inspection.scheduledDate)
    }
}
