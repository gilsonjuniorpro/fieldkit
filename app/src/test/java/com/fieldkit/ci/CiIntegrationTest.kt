package com.fieldkit.ci

import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class CiIntegrationTest {

    @Test
    fun githubActionsWorkflowFile_existsInRepository() {
        val rootFile = File("../.github/workflows/android.yml")
        val localFile = File(".github/workflows/android.yml")

        assertTrue(rootFile.exists() || localFile.exists())
    }
}
