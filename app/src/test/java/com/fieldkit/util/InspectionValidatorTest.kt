package com.fieldkit.util

import com.fieldkit.domain.model.ChecklistItem
import com.fieldkit.domain.model.ChecklistItemType
import com.fieldkit.domain.model.Evidence
import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
import com.fieldkit.domain.model.Signature
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class InspectionValidatorTest {

    private lateinit var validator: InspectionValidator
    private lateinit var sampleInspection: Inspection

    @Before
    fun setUp() {
        validator = InspectionValidator()
        sampleInspection = Inspection(
            id = "insp-val-1",
            title = "Vistoria Teste",
            address = "Rua X",
            clientName = "Cliente Y",
            type = InspectionType.ENTRADA,
            status = InspectionStatus.EM_ANDAMENTO,
            scheduledDate = "01/01/2026"
        )
    }

    @Test
    fun validateForCompletion_blocks_whenSignatureMissing() {
        val item = ChecklistItem(id = "item-1", sectionId = "sec-1", inspectionId = "insp-val-1", label = "Piso", type = ChecklistItemType.TEXTO, value = "OK")
        val result = validator.validateForCompletion(sampleInspection, listOf(item), emptyList(), emptyList())

        assertFalse(result.isValid)
        assertTrue(result.errors.any { it.contains("assinatura") })
    }

    @Test
    fun validateForCompletion_succeeds_whenAllCriteriaMet() {
        val item = ChecklistItem(id = "item-1", sectionId = "sec-1", inspectionId = "insp-val-1", label = "Piso", type = ChecklistItemType.TEXTO, value = "OK")
        val sig = Signature(id = "sig-1", inspectionId = "insp-val-1", signerName = "Nome", signerRole = "Vistoriador", signerDocument = "123", signaturePath = "/path")

        val result = validator.validateForCompletion(sampleInspection, listOf(item), emptyList(), listOf(sig))

        assertTrue(result.isValid)
        assertTrue(result.errors.isEmpty())
    }
}
