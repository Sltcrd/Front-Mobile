package com.aplicacionesmoviles.equipo4.eventify.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.aplicacionesmoviles.equipo4.eventify.iam.presentation.SignUpScreen
import com.aplicacionesmoviles.equipo4.eventify.iam.presentation.RoleSelectionScreen
import com.aplicacionesmoviles.equipo4.eventify.iam.presentation.SignInScreen
import com.aplicacionesmoviles.equipo4.eventify.planning.presentation.HostDashboardScreen
import com.aplicacionesmoviles.equipo4.eventify.planning.presentation.EventDetailScreen
import com.aplicacionesmoviles.equipo4.eventify.planning.presentation.FinancialStatusScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.SignIn.route
    ) {
        composable(Screen.SignIn.route) {
            SignInScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.SignIn.route) { inclusive = true }
                    }
                },
                onNavigateToSignUp = {
                    navController.navigate(Screen.RoleSelection.route)
                }
            )
        }
        composable(Screen.RoleSelection.route) {
            RoleSelectionScreen(
                onRoleSelected = { role ->
                    navController.navigate("${Screen.SignUp.route}/$role")
                },
                onContinueLater = {
                    navController.popBackStack()
                }
            )
        }
        composable("${Screen.SignUp.route}/{role}") { backStackEntry ->
            val role = backStackEntry.arguments?.getString("role") ?: "HOST"
            SignUpScreen(
                role = role,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.SignIn.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Home.route) {
            HostDashboardScreen(
                onNavigateToDetail = { eventId ->
                    navController.navigate("${Screen.EventDetail.route}/$eventId")
                },
                onNavigateToFinancial = {
                    navController.navigate(Screen.FinancialStatus.route)
                }
            )
        }
        composable("${Screen.EventDetail.route}/{eventId}") { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("eventId")?.toInt() ?: 0
            EventDetailScreen(
                eventId = eventId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.FinancialStatus.route) {
            FinancialStatusScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
