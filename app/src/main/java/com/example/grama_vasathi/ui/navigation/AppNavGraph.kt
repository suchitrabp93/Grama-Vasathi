package com.example.grama_vasathi.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.grama_vasathi.ui.guest.booking.BookingConfirmationScreen
import com.example.grama_vasathi.ui.guest.booking.BookingScreen
import com.example.grama_vasathi.ui.guest.detail.FarmDetailScreen
import com.example.grama_vasathi.ui.guest.home.GuestHomeScreen
import com.example.grama_vasathi.ui.host.profile.HostProfileScreen
import com.example.grama_vasathi.ui.host.summary.HostSummaryScreen
import com.example.grama_vasathi.ui.host.training.TrainingWizardScreen
import com.example.grama_vasathi.ui.role.RoleSelectorScreen
import com.example.grama_vasathi.ui.splash.SplashScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        enterTransition = { slideInHorizontally(tween(300)) { it } + fadeIn(tween(300)) },
        exitTransition = { slideOutHorizontally(tween(300)) { -it } + fadeOut(tween(300)) },
        popEnterTransition = { slideInHorizontally(tween(300)) { -it } + fadeIn(tween(300)) },
        popExitTransition = { slideOutHorizontally(tween(300)) { it } + fadeOut(tween(300)) }
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(Screen.RoleSelector.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.RoleSelector.route) {
            RoleSelectorScreen(
                onHostSelected = {
                    navController.navigate(Screen.HostTraining.route) {
                        popUpTo(Screen.RoleSelector.route) { inclusive = true }
                    }
                },
                onGuestSelected = {
                    navController.navigate(Screen.GuestHome.route) {
                        popUpTo(Screen.RoleSelector.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.HostTraining.route) {
            TrainingWizardScreen(
                onFinished = {
                    navController.navigate(Screen.HostSummary.route)
                },
                onBack = {
                    navController.navigate(Screen.RoleSelector.route) {
                        popUpTo(Screen.HostTraining.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.HostSummary.route) {
            HostSummaryScreen(
                onBackToWizard = { navController.popBackStack() },
                onBackToRoles = {
                    navController.navigate(Screen.RoleSelector.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onPublishFarmStay = {
                    navController.navigate(Screen.HostProfile.route)
                }
            )
        }

        composable(Screen.HostProfile.route) {
            HostProfileScreen(
                onPublished = {
                    // After publishing, go back to role selector so user can switch to Guest
                    navController.navigate(Screen.RoleSelector.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.GuestHome.route) {
            GuestHomeScreen(
                onFarmStayClick = { farmStayId ->
                    navController.navigate(Screen.FarmDetail.createRoute(farmStayId))
                },
                onBackToRoles = {
                    navController.navigate(Screen.RoleSelector.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Screen.FarmDetail.route,
            arguments = listOf(navArgument("farmStayId") { type = NavType.StringType })
        ) { backStackEntry ->
            val farmStayId = backStackEntry.arguments?.getString("farmStayId") ?: ""
            FarmDetailScreen(
                farmStayId = farmStayId,
                onBack = { navController.popBackStack() },
                onBookNow = {
                    navController.navigate(Screen.Booking.createRoute(farmStayId))
                }
            )
        }

        composable(
            route = Screen.Booking.route,
            arguments = listOf(navArgument("farmStayId") { type = NavType.StringType })
        ) { backStackEntry ->
            val farmStayId = backStackEntry.arguments?.getString("farmStayId") ?: ""
            BookingScreen(
                farmStayId = farmStayId,
                onBack = { navController.popBackStack() },
                onBookingConfirmed = { bookingId ->
                    navController.navigate(Screen.BookingConfirmation.createRoute(bookingId)) {
                        popUpTo(Screen.GuestHome.route)
                    }
                }
            )
        }

        composable(
            route = Screen.BookingConfirmation.route,
            arguments = listOf(navArgument("bookingId") { type = NavType.StringType })
        ) { backStackEntry ->
            val bookingId = backStackEntry.arguments?.getString("bookingId") ?: ""
            BookingConfirmationScreen(
                bookingId = bookingId,
                onDone = {
                    navController.navigate(Screen.GuestHome.route) {
                        popUpTo(0) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}
