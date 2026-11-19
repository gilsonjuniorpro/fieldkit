package com.fieldkit.util

import com.fieldkit.domain.model.ChecklistItem
import com.fieldkit.domain.model.ChecklistItemType
import com.fieldkit.domain.model.Incident
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class InspectionScorerTest {

    private lateinit var scorer: InspectionScorer

    @Before
    fun setUp() {
        scorer = InspectionScorer()
    }

    @Test
    fun calculateScore_returnsFullScore_whenNoIssues() {
        val item = ChecklistItem(id = "item-1", sectionId = "sec-1", inspectionId = "insp-1", label = "Paredes", type = ChecklistItemType.TEXTO, value = "Bom")
        val score = scorer.calculateScore(listOf(item), emptyList())

        assertEquals(100.0, score.score, 0.01)
        assertTrue(score.isApproved)
    }

    @Test
    fun calculateScore_disapproves_whenCriticalIncidentPresent() {
        val item = ChecklistItem(id = "item-1", sectionId = "sec-1", inspectionId = "insp-1", label = "Paredes", type = ChecklistItemType.TEXTO, value = "Bom")
        val incident = Incident(id = "inc-1", inspectionId = "insp-1", roomId = "r1", title = "Vazamento Grave", description = "Infiltração", severity = "GRAVE")

        val score = scorer.calculateScore(listOf(item), listOf(incident))

        assertEquals(75.0, score.score, 0.01)
        assertFalse(score.isApproved)
    }
}
