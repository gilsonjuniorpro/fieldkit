package com.fieldkit.util

import com.fieldkit.domain.model.ChecklistItem
import com.fieldkit.domain.model.Incident
import com.fieldkit.domain.model.InspectionScore
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InspectionScorer @Inject constructor() {

    fun calculateScore(
        items: List<ChecklistItem>,
        incidents: List<Incident>
    ): InspectionScore {
        if (items.isEmpty()) return InspectionScore(100.0, true, 0)

        val totalItems = items.size
        val itemsWithIssues = items.count { it.hasIssue }
        val criticalIncidents = incidents.count { it.severity == "GRAVE" }

        val penalty = (itemsWithIssues * 10.0) + (criticalIncidents * 25.0)
        val finalScore = (100.0 - penalty).coerceAtLeast(0.0)
        val isApproved = finalScore >= 70.0 && criticalIncidents == 0

        return InspectionScore(
            score = finalScore,
            isApproved = isApproved,
            criticalIssuesCount = criticalIncidents
        )
    }
}
