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
class PdfReportGenerator @Inject constructor(
    @ApplicationContext private val context: Context,
    private val fileManager: FileManager
) {
    fun generatePdfReport(inspection: Inspection): File {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // A4 Size in points
        val page = pdfDocument.startPage(pageInfo)
        val canvas: Canvas = page.canvas

        val titlePaint = Paint().apply {
            color = Color.BLACK
            textSize = 18f
            isFakeBoldText = true
        }

        val bodyPaint = Paint().apply {
            color = Color.DKGRAY
            textSize = 12f
        }

        val headerPaint = Paint().apply {
            color = Color.BLUE
            textSize = 14f
            isFakeBoldText = true
        }

        var y = 40f

        canvas.drawText("RELATÓRIO DE VISTORIA — FIELDKIT", 40f, y, titlePaint)
        y += 30f

        canvas.drawText("Título: ${inspection.title}", 40f, y, bodyPaint)
        y += 20f
        canvas.drawText("Endereço: ${inspection.address}", 40f, y, bodyPaint)
        y += 20f
        canvas.drawText("Cliente: ${inspection.clientName}", 40f, y, bodyPaint)
        y += 20f
        canvas.drawText("Tipo: ${inspection.type.name} | Status: ${inspection.status.name}", 40f, y, bodyPaint)
        y += 20f
        canvas.drawText("Data: ${inspection.scheduledDate} | Versão Template: ${inspection.templateVersion}", 40f, y, bodyPaint)
        y += 35f

        canvas.drawText("RESUMO DOS CÔMODOS", 40f, y, headerPaint)
        y += 25f

        inspection.rooms.forEach { room ->
            canvas.drawText("• ${room.name} — Itens: ${room.completedItems}/${room.totalItems}", 50f, y, bodyPaint)
            y += 20f
        }

        if (inspection.notes.isNotBlank()) {
            y += 15f
            canvas.drawText("OBSERVAÇÕES", 40f, y, headerPaint)
            y += 25f
            canvas.drawText(inspection.notes, 50f, y, bodyPaint)
            y += 20f
        }

        pdfDocument.finishPage(page)

        val outputFile = File(fileManager.getEvidencesDirectory(), "Relatorio_${inspection.id}.pdf")
        FileOutputStream(outputFile).use { out ->
            pdfDocument.writeTo(out)
        }
        pdfDocument.close()

        return outputFile
    }
}
