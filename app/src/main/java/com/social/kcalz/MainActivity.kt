package com.social.kcalz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.social.kcalz.ui.chat.KazeChatScreen
import com.social.kcalz.ui.dashboard.HomeScreen
import com.social.kcalz.ui.login.LoginScreen
import com.social.kcalz.ui.meallog.MealLogManualScreen
import com.social.kcalz.ui.meallog.MealLogSnapScreen
import com.social.kcalz.ui.navigation.ScreenRoute
import com.social.kcalz.ui.onboarding.OnboardingScreen
import com.social.kcalz.ui.signup.BodyMetricsScreen
import com.social.kcalz.ui.signup.GoalSetupScreen
import com.social.kcalz.ui.signup.KazeVibePickerScreen
import com.social.kcalz.ui.signup.SignUpScreen
import com.social.kcalz.ui.splash.SplashScreen
import com.social.kcalz.ui.theme.KcalzTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KcalzTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = ScreenRoute.Splash.route
                ) {
                    composable(ScreenRoute.Splash.route) {
                        SplashScreen()
                        LaunchedEffect(Unit) {
                            delay(2000.milliseconds)
                            navController.navigate(ScreenRoute.Onboarding.route) {
                                popUpTo(ScreenRoute.Splash.route) { inclusive = true }
                            }
                        }
                    }

                    composable(ScreenRoute.Onboarding.route) {
                        OnboardingScreen(
                            onFinishOnboarding = {
                                navController.navigate(ScreenRoute.Login.route) {
                                    popUpTo(ScreenRoute.Onboarding.route) { inclusive = true }
                                }
                            }
                        )
                    }

                    composable(ScreenRoute.Login.route) {
                        LoginScreen(
                            onLoginSuccess = {
                                navController.navigate(ScreenRoute.Dashboard.route) {
                                    popUpTo(ScreenRoute.Login.route) { inclusive = true }
                                }
                            },
                            onSignUpClick = {
                                navController.navigate(ScreenRoute.SignUp.route)
                            }
                        )
                    }

                    composable(ScreenRoute.SignUp.route) {
                        SignUpScreen(
                            onContinue = { navController.navigate(ScreenRoute.GoalSetup.route) },
                            onLoginClick = { navController.navigate(ScreenRoute.Login.route) },
                            onBackClick = { navController.popBackStack() },
                        )
                    }

                    composable(ScreenRoute.GoalSetup.route) {
                        GoalSetupScreen(
                            onContinue = { navController.navigate(ScreenRoute.BodyMetrics.route) },
                            onBackClick = { navController.popBackStack() }
                        )
                    }

                    composable(ScreenRoute.BodyMetrics.route) {
                        BodyMetricsScreen(
                            onContinue = { navController.navigate(ScreenRoute.KazeVibePicker.route) },
                            onBackClick = { navController.popBackStack() }
                        )
                    }

                    composable(ScreenRoute.KazeVibePicker.route) {
                        KazeVibePickerScreen(
                            onFinishSetup = {
                                navController.navigate(ScreenRoute.Dashboard.route) {
                                    popUpTo(ScreenRoute.Splash.route) { inclusive = true }
                                }
                            },
                            onBackClick = { navController.popBackStack() }
                        )
                    }

                    composable(ScreenRoute.Dashboard.route) {
                        HomeScreen(
                            onLogMealClick = { navController.navigate(ScreenRoute.MealLogSnap.route) },
                            onAskKazeClick = { navController.navigate(ScreenRoute.KazeChat.route) }
                        )
                    }

                    composable(ScreenRoute.KazeChat.route) {
                        KazeChatScreen(
                            onBackClick = { navController.popBackStack() },
                            onOpenSnapScreen = { navController.navigate(ScreenRoute.MealLogSnap.route) }
                        )
                    }

                    composable(ScreenRoute.MealLogSnap.route) {
                        MealLogSnapScreen(
                            onBackClick = { navController.popBackStack() },
                            onSwitchToManual = { navController.navigate(ScreenRoute.MealLogManual.route) },
                            onMealLoggedSuccess = { navController.popBackStack() }
                        )
                    }

                    composable(ScreenRoute.MealLogManual.route) {
                        MealLogManualScreen(
                            onBackClick = { navController.popBackStack() },
                            onSwitchToSnap = { navController.navigate(ScreenRoute.MealLogSnap.route) },
                            onMealLoggedSuccess = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
