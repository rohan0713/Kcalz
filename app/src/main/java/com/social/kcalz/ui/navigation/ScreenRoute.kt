package com.social.kcalz.ui.navigation

sealed class ScreenRoute(val route: String) {
    data object Splash : ScreenRoute("splash")
    data object Onboarding : ScreenRoute("onboarding")
    data object Login : ScreenRoute("login")
    data object SignUp : ScreenRoute("signup")
    data object GoalSetup : ScreenRoute("goal_setup")
    data object BodyMetrics : ScreenRoute("body_metrics")
    data object KazeVibePicker : ScreenRoute("kaze_vibe_picker")
    data object Dashboard : ScreenRoute("dashboard")
    data object KazeChat : ScreenRoute("kaze_chat")
    data object MealLogSnap : ScreenRoute("meal_log_snap")
    data object MealLogManual : ScreenRoute("meal_log_manual")
}
