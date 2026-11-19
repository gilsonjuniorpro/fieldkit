package com.fieldkit.util

import com.fieldkit.domain.model.ChecklistItem
import com.fieldkit.domain.model.Evidence
import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.Signature
import javax.inject.Inject
import javax.inject.Singleton

data class ValidationResult(
    val isValid: Boolean,
    val errors: List<String> = emptyList()
)

@Singleton
class InspectionValidator @Inject constructor() {

    fun validateForCompletion(
        inspection: Inspection,
        items: List<ChecklistItem>,
        evidences: List<Evidence>,
        signatures: List<Signature>
    ): ValidationResult {
        val errors = mutableListOf<String>()

        // 1. Validar itens obrigatórios sem preenchimento
        val uncompletedRequired = items.filter { it.isRequired && it.value.isBlank() }
        if (uncompletedRequired.isNotEmpty()) {
            errors.add("Existem ${uncompletedRequired.size} itens obrigatórios sem resposta no checklist.")
        }

        // 2. Validar ocorrências que exigem foto
        val issuesWithoutPhoto = items.filter { it.hasIssue && it.requiresPhotoOnIssue && evidences.none { ev -> ev.itemId == it.id } }
        if (issuesWithoutPhoto.isNotEmpty()) {
            errors.add("Existem ocorrências assinaladas sem fotos de evidência anexadas.")
        }

        // 3. Validar coleta de assinatura
        if (signatures.isEmpty()) {
            errors.add("A vistoria exige pelo menos uma assinatura digital do signatário.")
        }

        return ValidationResult(
            isValid = errors.isEmpty(),
            errors = errors
        )
    }
}
