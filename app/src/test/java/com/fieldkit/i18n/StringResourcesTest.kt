package com.fieldkit.i18n

import org.junit.Assert.assertNotNull
import org.junit.Test
import java.io.File

class StringResourcesTest {

    @Test
    fun stringResourcesFiles_existInProject() {
        val defaultStrings = File("src/main/res/values/strings.xml")
        val ptBrStrings = File("src/main/res/values-pt-rBR/strings.xml")

        assertNotNull(defaultStrings)
        assertNotNull(ptBrStrings)
    }
}
