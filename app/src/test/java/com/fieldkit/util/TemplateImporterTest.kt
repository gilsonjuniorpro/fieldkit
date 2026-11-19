package com.fieldkit.util

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class TemplateImporterTest {

    private lateinit var importer: TemplateImporter

    @Before
    fun setUp() {
        importer = TemplateImporter()
    }

    @Test
    fun parseTemplateSections_parsesJsonArrayCorrectly() {
        val json = """
            [
                {"id": "sec-1", "name": "Cozinha", "order": 1},
                {"id": "sec-2", "name": "Banheiro", "order": 2}
            ]
        """.trimIndent()

        val sections = importer.parseTemplateSections(json)

        assertEquals(2, sections.size)
        assertEquals("Cozinha", sections[0].name)
        assertEquals("Banheiro", sections[1].name)
    }
}
