package com.fieldkit.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.fieldkit.ui.inspection.detail.InspectionDetailScreen
import com.fieldkit.ui.inspection.detail.InspectionDetailViewModel
import com.fieldkit.ui.inspection.list.InspectionListScreen
import com.fieldkit.ui.inspection.list.InspectionListViewModel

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
            InspectionDetailScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
