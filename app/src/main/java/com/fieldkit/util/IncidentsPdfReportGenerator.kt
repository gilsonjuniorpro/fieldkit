package com.fieldkit.util

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import com.fieldkit.domain.model.Incident
import com.fieldkit.domain.model.Inspection
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import java.io.FileOutputStream
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class IncidentsPdfReportGenerator @Inject constructor(
    @ApplicationContext private val context: Context,
    private val fileManager: FileManager
) {
    fun generateIncidentsReport(inspection: Inspection, incidents: List<Incident>): File {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = pdfDocument.startPage(pageInfo)
        val canvas: Canvas = page.canvas

        val titlePaint = Paint().apply {
            color = Color.RED
            textSize = 16f
            isFakeBoldText = true
        }

        val bodyPaint = Paint().apply {
            color = Color.DKGRAY
            textSize = 11f
        }

        var y = 40f

        canvas.drawText("RELATÓRIO DE OCORRÊNCIAS E AVARIAS", 40f, y, titlePaint)
        y += 30f

        canvas.drawText("Vistoria ID: ${inspection.id} | Imóvel: ${inspection.address}", 40f, y, bodyPaint)
        y += 25f

        incidents.forEach { incident ->
            canvas.drawText("• [${incident.severity}] ${incident.title} (R$ ${incident.estimatedCost})", 50f, y, bodyPaint)
            y += 18f
            canvas.drawText("  Descrição: ${incident.description}", 50f, y, bodyPaint)
            y += 24f
        }

        pdfDocument.finishPage(page)

        val outputFile = File(fileManager.getEvidencesDirectory(), "Relatorio_Ocorrencias_${inspection.id}.pdf")
        FileOutputStream(outputFile).use { out ->
            pdfDocument.writeTo(out)
        }
        pdfDocument.close()

        return outputFile
    }
}
