package com.gramakhata.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.gramakhata.app.ui.screen.*

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object AddCustomer : Screen("add_customer")
    object CustomerDetail : Screen("customer/{customerId}") {
        fun createRoute(customerId: Long) = "customer/$customerId"
    }
    object Report : Screen("report")
}

@Composable
fun GramaKhataNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToAddCustomer = {
                    navController.navigate(Screen.AddCustomer.route)
                },
                onNavigateToCustomer = { customerId ->
                    navController.navigate(Screen.CustomerDetail.createRoute(customerId))
                },
                onNavigateToReport = {
                    navController.navigate(Screen.Report.route)
                }
            )
        }
        
        composable(Screen.AddCustomer.route) {
            AddCustomerScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(
            route = Screen.CustomerDetail.route,
            arguments = listOf(
                navArgument("customerId") {
                    type = NavType.LongType
                }
            )
        ) {
            CustomerDetailScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.Report.route) {
            ReportScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
