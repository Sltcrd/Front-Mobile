package com.aplicacionesmoviles.equipo4.eventify.navigation

sealed class Screen(val route: String) {
    object SignIn : Screen("sign_in")
    object SignUp : Screen("sign_up")
    object RoleSelection : Screen("role_selection")
    object Home : Screen("home")
    object EventDetail : Screen("event_detail")
    object FinancialStatus : Screen("financial_status")
}
