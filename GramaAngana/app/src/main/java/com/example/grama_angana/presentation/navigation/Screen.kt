package com.example.grama_angana.presentation.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Signup : Screen("signup")
    object Dashboard : Screen("dashboard")
    object Calendar : Screen("calendar")
    object BookingRequest : Screen("booking_request")
    object BookingDetails : Screen("booking_details/{bookingId}") {
        fun createRoute(bookingId: String) = "booking_details/$bookingId"
    }
    object MaintenanceJar : Screen("maintenance_jar")
    object EventBoard : Screen("event_board")
    object AdminDashboard : Screen("admin_dashboard")
    object Analytics : Screen("analytics")
    object AiAssistant : Screen("ai_assistant")
    object Settings : Screen("settings")
}