package com.social.kcalz.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.social.kcalz.ui.dashboard.components.CalorieRingCard
import com.social.kcalz.ui.dashboard.components.GreetingHeader
import com.social.kcalz.ui.dashboard.components.HydrationCard
import com.social.kcalz.ui.dashboard.components.KazeSuggestionCard
import com.social.kcalz.ui.dashboard.components.KcalzBottomBar
import com.social.kcalz.ui.dashboard.components.QuickActionsRow
import com.social.kcalz.ui.dashboard.components.TodaysLogSection
import com.social.kcalz.ui.groups.GroupsScreen
import com.social.kcalz.ui.profile.ProfileScreen
import com.social.kcalz.ui.progress.ProgressScreen
import com.social.kcalz.ui.theme.CreamBg

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onLogMealClick: () -> Unit = {},
    onAskKazeClick: () -> Unit = {},
    viewModel: DashboardViewModel = remember { DashboardViewModel() }
) {
    val uiState by viewModel.uiState.collectAsState()
    var currentTab by remember { mutableStateOf(BottomNavTab.HOME) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBg)
            .statusBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            when (currentTab) {
                BottomNavTab.HOME -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                    ) {
                        uiState.userProfile?.let { profile ->
                            GreetingHeader(userProfile = profile)
                        }

                        Column(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            uiState.dailyFuel?.let { fuel ->
                                CalorieRingCard(dailyFuel = fuel)
                            }

                            QuickActionsRow(
                                onLogMealClick = onLogMealClick,
                                onAskKazeClick = onAskKazeClick
                            )

                            uiState.hydration?.let { hydrationData ->
                                HydrationCard(
                                    hydrationData = hydrationData,
                                    onAddWaterClick = { viewModel.onAddWaterClicked() }
                                )
                            }

                            TodaysLogSection(
                                meals = uiState.loggedMeals,
                                onViewAllClick = { }
                            )

                            uiState.kazeRecommendation?.let { recommendation ->
                                KazeSuggestionCard(
                                    recommendation = recommendation,
                                    onCardClick = onAskKazeClick
                                )
                            }

                            Spacer(modifier = Modifier.height(16.dp))
                        }
                    }
                }

                BottomNavTab.PROGRESS -> {
                    ProgressScreen()
                }

                BottomNavTab.GROUPS -> {
                    GroupsScreen()
                }

                BottomNavTab.PROFILE -> {
                    uiState.userProfile?.let { profile ->
                        ProfileScreen(
                            userProfile = profile,
                            onSelectVibe = { vibeId -> viewModel.onSelectVibe(vibeId) }
                        )
                    }
                }
            }
        }

        KcalzBottomBar(
            currentTab = currentTab,
            onTabSelected = { selectedTab -> currentTab = selectedTab }
        )
    }
}
