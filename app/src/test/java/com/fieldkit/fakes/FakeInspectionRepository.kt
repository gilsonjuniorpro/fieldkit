package com.fieldkit.fakes

import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionRoom
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
import com.fieldkit.domain.repository.InspectionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeInspectionRepository : InspectionRepository {

    private val inspectionsFlow = MutableStateFlow<List<Inspection>>(emptyList())

    override fun getInspections(): Flow<List<Inspection>> = inspectionsFlow

    override fun getInspectionById(id: String): Flow<Inspection?> {
        return inspectionsFlow.map { list -> list.find { it.id == id } }
    }

    override suspend fun insertInspection(inspection: Inspection) {
        val currentList = inspectionsFlow.value.toMutableList()
        currentList.removeAll { it.id == inspection.id }
        currentList.add(inspection)
        inspectionsFlow.value = currentList
    }

    override suspend fun updateInspection(inspection: Inspection) {
        insertInspection(inspection)
    }

    override suspend fun deleteInspection(id: String) {
        val currentList = inspectionsFlow.value.toMutableList()
        currentList.removeAll { it.id == id }
        inspectionsFlow.value = currentList
    }

    override suspend fun seedInitialData() {
        if (inspectionsFlow.value.isEmpty()) {
            val initial = listOf(
                Inspection(
                    id = "insp-001",
                    title = "Vistoria Apto 101",
                    address = "Av Paulista 1000",
                    clientName = "Carlos Silva",
                    type = InspectionType.ENTRADA,
                    status = InspectionStatus.EM_ANDAMENTO,
                    scheduledDate = "24/02/2026",
                    rooms = listOf(InspectionRoom(id = "r1", name = "Sala", totalItems = 5, completedItems = 3))
                ),
                Inspection(
                    id = "insp-002",
                    title = "Vistoria Casa",
                    address = "Rua das Flores 250",
                    clientName = "Mariana Oliveira",
                    type = InspectionType.SAIDA,
                    status = InspectionStatus.PENDENTE,
                    scheduledDate = "25/02/2026"
                )
            )
            inspectionsFlow.value = initial
        }
    }
}
