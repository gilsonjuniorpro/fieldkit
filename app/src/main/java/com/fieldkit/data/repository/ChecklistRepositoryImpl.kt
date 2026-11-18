package com.fieldkit.data.repository

import com.fieldkit.data.local.dao.ChecklistDao
import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import com.fieldkit.domain.model.ChecklistItem
import com.fieldkit.domain.model.ChecklistItemType
import com.fieldkit.domain.model.InspectionSection
import com.fieldkit.domain.repository.ChecklistRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChecklistRepositoryImpl @Inject constructor(
    private val checklistDao: ChecklistDao
) : ChecklistRepository {

    override fun getSectionsForInspection(inspectionId: String): Flow<List<InspectionSection>> {
        return checklistDao.getSectionsForInspection(inspectionId).map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override fun getItemsForSection(sectionId: String): Flow<List<ChecklistItem>> {
        return checklistDao.getItemsForSection(sectionId).map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override suspend fun updateChecklistItem(item: ChecklistItem) {
        checklistDao.updateItem(item.toEntity())
    }

    override suspend fun seedChecklistForInspection(inspectionId: String) {
        val section1 = InspectionSection(id = "sec-$inspectionId-1", inspectionId = inspectionId, name = "Estrutura & Paredes", order = 1)
        val section2 = InspectionSection(id = "sec-$inspectionId-2", inspectionId = inspectionId, name = "Instalações Elétricas", order = 2)

        val items = listOf(
            ChecklistItem(id = "item-$inspectionId-1", sectionId = section1.id, inspectionId = inspectionId, label = "Estado de Conservação da Pintura", type = ChecklistItemType.SELECAO, value = "BOM"),
            ChecklistItem(id = "item-$inspectionId-2", sectionId = section1.id, inspectionId = inspectionId, label = "Presença de Infiltração/Fissuras", type = ChecklistItemType.SIM_NAO, value = "NÃO"),
            ChecklistItem(id = "item-$inspectionId-3", sectionId = section2.id, inspectionId = inspectionId, label = "Funcionamento das Interruptores e Tomadas", type = ChecklistItemType.SIM_NAO, value = "SIM"),
            ChecklistItem(id = "item-$inspectionId-4", sectionId = section2.id, inspectionId = inspectionId, label = "Leitura do Medidor Elétrico (kWh)", type = ChecklistItemType.NUMERO, value = "12450")
        )

        checklistDao.insertSections(listOf(section1.toEntity(), section2.toEntity()))
        checklistDao.insertItems(items.map { it.toEntity() })
    }
}
