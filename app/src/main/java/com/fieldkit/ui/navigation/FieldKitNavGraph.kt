package com.fieldkit.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.fieldkit.ui.annotation.PhotoAnnotationScreen
import com.fieldkit.ui.annotation.PhotoAnnotationViewModel
import com.fieldkit.ui.asset.AssetScannerScreen
import com.fieldkit.ui.asset.AssetScannerViewModel
import com.fieldkit.ui.checklist.ChecklistScreen
import com.fieldkit.ui.checklist.ChecklistViewModel
import com.fieldkit.ui.comparator.SideBySidePhotoScreen
import com.fieldkit.ui.comparator.SideBySidePhotoViewModel
import com.fieldkit.ui.evidence.EvidenceListScreen
import com.fieldkit.ui.evidence.EvidenceListViewModel
import com.fieldkit.ui.incident.IncidentListScreen
import com.fieldkit.ui.incident.IncidentListViewModel
import com.fieldkit.ui.inspection.detail.InspectionDetailScreen
import com.fieldkit.ui.inspection.detail.InspectionDetailViewModel
import com.fieldkit.ui.inspection.list.InspectionListScreen
import com.fieldkit.ui.inspection.list.InspectionListViewModel
import com.fieldkit.ui.meter.MeterReadingScreen
import com.fieldkit.ui.meter.MeterReadingViewModel
import com.fieldkit.ui.signature.SignatureScreen
import com.fieldkit.ui.signature.SignatureViewModel
import com.fieldkit.ui.sync.SyncCenterScreen
import com.fieldkit.ui.sync.SyncCenterViewModel

@Composable
fun FieldKitNavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.InspectionList.route
    ) {
        composable(Screen.InspectionList.route) {
            val viewModel: InspectionListViewModel = hiltViewModel()
            InspectionListScreen(
                viewModel = viewModel,
                onInspectionClick = { inspectionId ->
                    navController.navigate(Screen.InspectionDetail.createRoute(inspectionId))
                },
                onOpenSyncCenter = {
                    navController.navigate(Screen.SyncCenter.route)
                }
            )
        }

        composable(
            route = Screen.InspectionDetail.route,
            arguments = listOf(
                navArgument("inspectionId") { type = NavType.StringType }
            )
        ) {
            val viewModel: InspectionDetailViewModel = hiltViewModel()
            val inspectionId = it.arguments?.getString("inspectionId") ?: ""
            InspectionDetailScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onOpenChecklist = {
                    navController.navigate(Screen.Checklist.createRoute(inspectionId))
                },
                onOpenEvidences = {
                    navController.navigate(Screen.Evidences.createRoute(inspectionId))
                },
                onOpenSignature = {
                    navController.navigate(Screen.Signature.createRoute(inspectionId))
                }
            )
        }

        composable(
            route = Screen.Checklist.route,
            arguments = listOf(
                navArgument("inspectionId") { type = NavType.StringType }
            )
        ) {
            val viewModel: ChecklistViewModel = hiltViewModel()
            ChecklistScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.Evidences.route,
            arguments = listOf(
                navArgument("inspectionId") { type = NavType.StringType }
            )
        ) {
            val viewModel: EvidenceListViewModel = hiltViewModel()
            EvidenceListScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.Signature.route,
            arguments = listOf(
                navArgument("inspectionId") { type = NavType.StringType }
            )
        ) {
            val viewModel: SignatureViewModel = hiltViewModel()
            SignatureScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.SyncCenter.route) {
            val viewModel: SyncCenterViewModel = hiltViewModel()
            SyncCenterScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.PhotoAnnotation.route,
            arguments = listOf(
                navArgument("evidenceId") { type = NavType.StringType }
            )
        ) {
            val viewModel: PhotoAnnotationViewModel = hiltViewModel()
            PhotoAnnotationScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.MeterReading.route,
            arguments = listOf(
                navArgument("inspectionId") { type = NavType.StringType }
            )
        ) {
            val viewModel: MeterReadingViewModel = hiltViewModel()
            MeterReadingScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.IncidentList.route,
            arguments = listOf(
                navArgument("inspectionId") { type = NavType.StringType }
            )
        ) {
            val viewModel: IncidentListViewModel = hiltViewModel()
            IncidentListScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.AssetScanner.route) {
            val viewModel: AssetScannerViewModel = hiltViewModel()
            AssetScannerScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.SideBySidePhoto.route) {
            val viewModel: SideBySidePhotoViewModel = hiltViewModel()
            SideBySidePhotoScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
