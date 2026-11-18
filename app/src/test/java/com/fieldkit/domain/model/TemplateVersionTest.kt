package com.fieldkit.domain.model

import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import org.junit.Assert.assertEquals
import org.junit.Test

class TemplateVersionTest {

    @Test
    fun inspection_preservesTemplateVersion_whenConvertedToEntityAndBack() {
        val inspection = Inspection(
            id = "insp-version-test",
            title = "Vistoria Versão 2",
            address = "Rua Teste 999",
            clientName = "Cliente Versão",
            type = InspectionType.ENTRADA,
            status = InspectionStatus.EM_ANDAMENTO,
            scheduledDate = "01/03/2026",
            templateVersion = 2
        )

        val entity = inspection.toEntity()
        val domain = entity.toDomainModel()

        assertEquals(2, domain.templateVersion)
        assertEquals(inspection.id, domain.id)
    }
}
