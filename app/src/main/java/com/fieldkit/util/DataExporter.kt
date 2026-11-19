package com.fieldkit.util

import com.fieldkit.domain.model.Inspection
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DataExporter @Inject constructor(
    private val fileManager: FileManager
) {
    fun generateCsvReport(inspection: Inspection): File {
        val file = File(fileManager.getEvidencesDirectory(), "Vistoria_${inspection.id}.csv")
        val csvContent = buildString {
            appendLine("ID;Titulo;Endereco;Cliente;Tipo;Status;Data")
            appendLine("${inspection.id};${inspection.title};${inspection.address};${inspection.clientName};${inspection.type};${inspection.status};${inspection.scheduledDate}")
            appendLine()
            appendLine("Comodo;ItensConcluidos;TotalItens;ComOcorrencia")
            inspection.rooms.forEach { room ->
                appendLine("${room.name};${room.completedItems};${room.totalItems};${room.hasIssues}")
            }
        }
        FileOutputStream(file).use { out -> out.write(csvContent.toByteArray()) }
        return file
    }

    fun generateJsonReport(inspection: Inspection): File {
        val file = File(fileManager.getEvidencesDirectory(), "Vistoria_${inspection.id}.json")
        val json = JSONObject().apply {
            put("id", inspection.id)
            put("title", inspection.title)
            put("address", inspection.address)
            put("clientName", inspection.clientName)
            put("type", inspection.type.name)
            put("status", inspection.status.name)
            put("scheduledDate", inspection.scheduledDate)

            val roomsArray = JSONArray()
            inspection.rooms.forEach { r ->
                roomsArray.put(JSONObject().apply {
                    put("name", r.name)
                    put("completedItems", r.completedItems)
                    put("totalItems", r.totalItems)
                    put("hasIssues", r.hasIssues)
                })
            }
            put("rooms", roomsArray)
        }
        FileOutputStream(file).use { out -> out.write(json.toString(2).toByteArray()) }
        return file
    }
}
