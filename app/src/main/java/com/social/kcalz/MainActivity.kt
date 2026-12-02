package com.social.kcalz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.social.kcalz.ui.dashboard.HomeScreen
import com.social.kcalz.ui.login.LoginScreen
import com.social.kcalz.ui.onboarding.OnboardingScreen
import com.social.kcalz.ui.signup.BodyMetricsScreen
import com.social.kcalz.ui.signup.GoalSetupScreen
import com.social.kcalz.ui.signup.KazeVibePickerScreen
import com.social.kcalz.ui.signup.SignUpScreen
import com.social.kcalz.ui.splash.SplashScreen
import com.social.kcalz.ui.theme.KcalzTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

enum class Screen {
    SPLASH,
    ONBOARDING,
    LOGIN,
    SIGN_UP,
    GOAL_SETUP,
    BODY_METRICS,
    KAZE_VIBE_PICKER,
    DASHBOARD
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KcalzTheme {
                var currentScreen by remember { mutableStateOf(Screen.SPLASH) }

                LaunchedEffect(Unit) {
                    delay(2000.milliseconds)
                    if (currentScreen == Screen.SPLASH) {
                        currentScreen = Screen.ONBOARDING
                    }
                }

                when (currentScreen) {
                    Screen.SPLASH -> SplashScreen()
                    Screen.ONBOARDING -> OnboardingScreen(
                        onFinishOnboarding = { currentScreen = Screen.LOGIN }
                    )
                    Screen.LOGIN -> LoginScreen(
                        onLoginSuccess = { currentScreen = Screen.DASHBOARD },
                        onSignUpClick = { currentScreen = Screen.SIGN_UP }
                    )
                    Screen.SIGN_UP -> SignUpScreen(
                        onContinue = { currentScreen = Screen.GOAL_SETUP },
                        onLoginClick = { currentScreen = Screen.LOGIN },
                        onBackClick = { currentScreen = Screen.LOGIN }
                    )
                    Screen.GOAL_SETUP -> GoalSetupScreen(
                        onContinue = { currentScreen = Screen.BODY_METRICS },
                        onBackClick = { currentScreen = Screen.SIGN_UP }
                    )
                    Screen.BODY_METRICS -> BodyMetricsScreen(
                        onContinue = { currentScreen = Screen.KAZE_VIBE_PICKER },
                        onBackClick = { currentScreen = Screen.GOAL_SETUP }
                    )
                    Screen.KAZE_VIBE_PICKER -> KazeVibePickerScreen(
                        onFinishSetup = { currentScreen = Screen.DASHBOARD },
                        onBackClick = { currentScreen = Screen.BODY_METRICS }
                    )
                    Screen.DASHBOARD -> HomeScreen()
                }
            }
        }
    }
}
