package com.fieldkit.data.repository

import com.fieldkit.data.local.dao.InspectionDao
import com.fieldkit.data.local.entity.toDomainModel
import com.fieldkit.data.local.entity.toEntity
import com.fieldkit.domain.model.Inspection
import com.fieldkit.domain.model.InspectionRoom
import com.fieldkit.domain.model.InspectionStatus
import com.fieldkit.domain.model.InspectionType
import com.fieldkit.domain.repository.InspectionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InspectionRepositoryImpl @Inject constructor(
    private val inspectionDao: InspectionDao
) : InspectionRepository {

    override fun getInspections(): Flow<List<Inspection>> {
        return inspectionDao.getInspections().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override fun getInspectionById(id: String): Flow<Inspection?> {
        return inspectionDao.getInspectionById(id).map { it?.toDomainModel() }
    }

    override suspend fun insertInspection(inspection: Inspection) {
        inspectionDao.insertInspection(inspection.toEntity())
    }

    override suspend fun updateInspection(inspection: Inspection) {
        inspectionDao.updateInspection(inspection.toEntity())
    }

    override suspend fun deleteInspection(id: String) {
        inspectionDao.deleteInspection(id)
    }

    override suspend fun createExitInspection(entryInspectionId: String): Inspection? {
        val entry = getInspectionById(entryInspectionId).first() ?: return null
        val exitInspection = Inspection(
            id = "insp-exit-${UUID.randomUUID().toString().take(6)}",
            title = "Vistoria de Saída - ${entry.title.removePrefix("Vistoria de Entrada - ")}",
            address = entry.address,
            clientName = entry.clientName,
            type = InspectionType.SAIDA,
            status = InspectionStatus.PENDENTE,
            scheduledDate = "30/03/2026",
            templateVersion = entry.templateVersion,
            parentInspectionId = entry.id,
            rooms = entry.rooms.map { it.copy(completedItems = 0, hasIssues = false) },
            notes = "Criada a partir da vistoria de entrada original (${entry.id})."
        )
        insertInspection(exitInspection)
        return exitInspection
    }

    override suspend fun seedInitialData() {
        if (inspectionDao.getCount() == 0) {
            val initialInspections = listOf(
                Inspection(
                    id = "insp-001",
                    title = "Vistoria de Entrada - Apto 101",
                    address = "Av. Paulista, 1000 - Ap 101, São Paulo - SP",
                    clientName = "Carlos Silva",
                    type = InspectionType.ENTRADA,
                    status = InspectionStatus.EM_ANDAMENTO,
                    scheduledDate = "24/02/2026",
                    templateVersion = 1,
                    rooms = listOf(
                        InspectionRoom(id = "r1", name = "Sala de Estar", totalItems = 5, completedItems = 3, hasIssues = false),
                        InspectionRoom(id = "r2", name = "Cozinha", totalItems = 8, completedItems = 4, hasIssues = true),
                        InspectionRoom(id = "r3", name = "Quarto Principal", totalItems = 6, completedItems = 0, hasIssues = false),
                        InspectionRoom(id = "r4", name = "Banheiro Social", totalItems = 4, completedItems = 0, hasIssues = false)
                    ),
                    notes = "Verificar vazamento na pia da cozinha relatado pelo locatário."
                ),
                Inspection(
                    id = "insp-002",
                    title = "Vistoria de Saída - Casa Residencial",
                    address = "Rua das Flores, 250, Campinas - SP",
                    clientName = "Mariana Oliveira",
                    type = InspectionType.SAIDA,
                    status = InspectionStatus.PENDENTE,
                    scheduledDate = "25/02/2026",
                    templateVersion = 1,
                    rooms = listOf(
                        InspectionRoom(id = "r5", name = "Garagem", totalItems = 3, completedItems = 0, hasIssues = false),
                        InspectionRoom(id = "r6", name = "Varanda Gourmet", totalItems = 5, completedItems = 0, hasIssues = false),
                        InspectionRoom(id = "r7", name = "Suíte Master", totalItems = 7, completedItems = 0, hasIssues = false)
                    ),
                    notes = "Comparação obrigatória com a vistoria de entrada de 2024."
                )
            )
            inspectionDao.insertInspections(initialInspections.map { it.toEntity() })
        }
    }
}
