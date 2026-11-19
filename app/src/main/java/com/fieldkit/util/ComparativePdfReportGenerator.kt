package com.fieldkit.util

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import com.fieldkit.domain.model.Inspection
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import java.io.FileOutputStream
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ComparativePdfReportGenerator @Inject constructor(
    @ApplicationContext private val context: Context,
    private val fileManager: FileManager
) {
    fun generateComparativeReport(entryInspection: Inspection, exitInspection: Inspection): File {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = pdfDocument.startPage(pageInfo)
        val canvas: Canvas = page.canvas

        val titlePaint = Paint().apply {
            color = Color.BLACK
            textSize = 16f
            isFakeBoldText = true
        }

        val bodyPaint = Paint().apply {
            color = Color.DKGRAY
            textSize = 11f
        }

        val headerPaint = Paint().apply {
            color = Color.BLUE
            textSize = 13f
            isFakeBoldText = true
        }

        var y = 40f

        canvas.drawText("RELATÓRIO COMPARATIVO ENTRADA VS SAÍDA", 40f, y, titlePaint)
        y += 30f

        canvas.drawText("Imóvel: ${entryInspection.address}", 40f, y, bodyPaint)
        y += 20f
        canvas.drawText("Cliente: ${entryInspection.clientName}", 40f, y, bodyPaint)
        y += 20f
        canvas.drawText("Vistoria Entrada ID: ${entryInspection.id} (${entryInspection.scheduledDate})", 40f, y, bodyPaint)
        y += 20f
        canvas.drawText("Vistoria Saída ID: ${exitInspection.id} (${exitInspection.scheduledDate})", 40f, y, bodyPaint)
        y += 35f

        canvas.drawText("COMPARATIVO POR CÔMODO E DIVERGÊNCIAS", 40f, y, headerPaint)
        y += 25f

        entryInspection.rooms.forEach { entryRoom ->
            val exitRoom = exitInspection.rooms.find { it.name == entryRoom.name }
            val exitStatus = if (exitRoom != null) "${exitRoom.completedItems}/${exitRoom.totalItems}" else "N/A"
            canvas.drawText("• ${entryRoom.name} | Entrada: ${entryRoom.completedItems}/${entryRoom.totalItems} | Saída: $exitStatus", 50f, y, bodyPaint)
            y += 20f
        }

        pdfDocument.finishPage(page)

        val outputFile = File(fileManager.getEvidencesDirectory(), "Relatorio_Comparativo_${entryInspection.id}_vs_${exitInspection.id}.pdf")
        FileOutputStream(outputFile).use { out ->
            pdfDocument.writeTo(out)
        }
        pdfDocument.close()

        return outputFile
    }
}
