package com.example.grama_vasathi.ui.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object RoleSelector : Screen("role_selector")
    data object HostTraining : Screen("host_training")
    data object HostSummary : Screen("host_summary")
    data object HostProfile : Screen("host_profile")
    data object GuestHome : Screen("guest_home")
    data object FarmDetail : Screen("farm_detail/{farmStayId}") {
        fun createRoute(farmStayId: String) = "farm_detail/$farmStayId"
    }
    data object Booking : Screen("booking/{farmStayId}") {
        fun createRoute(farmStayId: String) = "booking/$farmStayId"
    }
    data object BookingConfirmation : Screen("booking_confirmation/{bookingId}") {
        fun createRoute(bookingId: String) = "booking_confirmation/$bookingId"
    }
}
