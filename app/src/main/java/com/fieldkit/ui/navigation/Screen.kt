package com.fieldkit.ui.navigation

sealed class Screen(val route: String) {
    object InspectionList : Screen("inspection_list")
    object InspectionDetail : Screen("inspection_detail/{inspectionId}") {
        fun createRoute(inspectionId: String) = "inspection_detail/$inspectionId"
    }
    object Checklist : Screen("checklist/{inspectionId}") {
        fun createRoute(inspectionId: String) = "checklist/$inspectionId"
    }
    object Evidences : Screen("evidences/{inspectionId}") {
        fun createRoute(inspectionId: String) = "evidences/$inspectionId"
    }
    object Signature : Screen("signature/{inspectionId}") {
        fun createRoute(inspectionId: String) = "signature/$inspectionId"
    }
    object SyncCenter : Screen("sync_center")
    object PhotoAnnotation : Screen("annotation/{evidenceId}") {
        fun createRoute(evidenceId: String) = "annotation/$evidenceId"
    }
    object MeterReading : Screen("meter_reading/{inspectionId}") {
        fun createRoute(inspectionId: String) = "meter_reading/$inspectionId"
    }
    object IncidentList : Screen("incidents/{inspectionId}") {
        fun createRoute(inspectionId: String) = "incidents/$inspectionId"
    }
    object AssetScanner : Screen("asset_scanner")
    object SideBySidePhoto : Screen("side_by_side_photo")
}
