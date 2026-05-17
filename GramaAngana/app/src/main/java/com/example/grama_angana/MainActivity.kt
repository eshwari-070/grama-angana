package com.example.grama_angana

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.grama_angana.presentation.navigation.Screen
import com.example.grama_angana.presentation.screens.ai.AiAssistantScreen
import com.example.grama_angana.presentation.screens.analytics.AnalyticsScreen
import com.example.grama_angana.presentation.screens.auth.LoginScreen
import com.example.grama_angana.presentation.screens.auth.SignupScreen
import com.example.grama_angana.presentation.screens.booking.BookingDetailsScreen
import com.example.grama_angana.presentation.screens.booking.BookingRequestScreen
import com.example.grama_angana.presentation.screens.calendar.CalendarScreen
import com.example.grama_angana.presentation.screens.dashboard.DashboardScreen
import com.example.grama_angana.presentation.screens.events.EventBoardScreen
import com.example.grama_angana.presentation.screens.maintenance.MaintenanceJarScreen
import com.example.grama_angana.presentation.screens.onboarding.OnboardingScreen
import com.example.grama_angana.presentation.screens.settings.SettingsScreen
import com.example.grama_angana.presentation.screens.splash.SplashScreen
import com.example.grama_angana.presentation.viewmodel.AuthViewModel
import com.example.grama_angana.ui.theme.GramaAnganaTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GramaAnganaTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation(authViewModel: AuthViewModel = hiltViewModel()) {
    val navController = rememberNavController()
    val currentUser by authViewModel.currentUser.collectAsState(initial = null)

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(onNextScreen = {
                val destination = if (currentUser == null) Screen.Onboarding.route else Screen.Dashboard.route
                navController.navigate(destination) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen(onFinish = {
                navController.navigate(Screen.Login.route) {
                    popUpTo(Screen.Onboarding.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToSignup = { navController.navigate(Screen.Signup.route) }
            )
        }
        composable(Screen.Signup.route) {
            SignupScreen(
                onSignupSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Signup.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.navigate(Screen.Login.route) }
            )
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigateToCalendar = { navController.navigate(Screen.Calendar.route) },
                onNavigateToBooking = { navController.navigate(Screen.BookingRequest.route) },
                onNavigateToMaintenance = { navController.navigate(Screen.MaintenanceJar.route) },
                onNavigateToEvents = { navController.navigate(Screen.EventBoard.route) },
                onNavigateToAi = { navController.navigate(Screen.AiAssistant.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) }
            )
        }
        composable(Screen.Calendar.route) {
            CalendarScreen(onNavigateBack = { navController.popBackStack() })
        }
        composable(Screen.BookingRequest.route) {
            BookingRequestScreen(onNavigateBack = { navController.popBackStack() })
        }
        composable(
            route = Screen.BookingDetails.route,
            arguments = listOf(navArgument("bookingId") { type = NavType.StringType })
        ) { backStackEntry ->
            val bookingId = backStackEntry.arguments?.getString("bookingId") ?: ""
            BookingDetailsScreen(
                bookingId = bookingId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.MaintenanceJar.route) {
            MaintenanceJarScreen(onNavigateBack = { navController.popBackStack() })
        }
        composable(Screen.EventBoard.route) {
            EventBoardScreen(onNavigateBack = { navController.popBackStack() })
        }
        composable(Screen.AiAssistant.route) {
            AiAssistantScreen(onNavigateBack = { navController.popBackStack() })
        }
        composable(Screen.Settings.route) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Dashboard.route) { inclusive = true }
                    }
                },
                onNavigateToAnalytics = { navController.navigate(Screen.Analytics.route) }
            )
        }
        composable(Screen.Analytics.route) {
            AnalyticsScreen(onNavigateBack = { navController.popBackStack() })
        }
    }
}
