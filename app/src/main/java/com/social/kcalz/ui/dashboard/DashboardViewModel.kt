package com.social.kcalz.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.social.kcalz.data.repository.DashboardRepositoryImpl
import com.social.kcalz.domain.model.DailyFuel
import com.social.kcalz.domain.model.HydrationData
import com.social.kcalz.domain.model.KazeRecommendation
import com.social.kcalz.domain.model.MealItem
import com.social.kcalz.domain.model.UserProfile
import com.social.kcalz.domain.repository.DashboardRepository
import com.social.kcalz.domain.usecase.GetDashboardDataUseCase
import com.social.kcalz.domain.usecase.IncrementWaterUseCase
import com.social.kcalz.domain.usecase.UpdateKazeVibeUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class DashboardUiState(
    val userProfile: UserProfile? = null,
    val dailyFuel: DailyFuel? = null,
    val hydration: HydrationData? = null,
    val loggedMeals: List<MealItem> = emptyList(),
    val kazeRecommendation: KazeRecommendation? = null,
    val isLoading: Boolean = false
)

class DashboardViewModel(
    repository: DashboardRepository = DashboardRepositoryImpl(),
    getDashboardDataUseCase: GetDashboardDataUseCase = GetDashboardDataUseCase(repository),
    private val incrementWaterUseCase: IncrementWaterUseCase = IncrementWaterUseCase(repository),
    private val updateKazeVibeUseCase: UpdateKazeVibeUseCase = UpdateKazeVibeUseCase(repository)
) : ViewModel() {

    val uiState: StateFlow<DashboardUiState> = getDashboardDataUseCase()
        .map { bundle ->
            DashboardUiState(
                userProfile = bundle.userProfile,
                dailyFuel = bundle.dailyFuel,
                hydration = bundle.hydration,
                loggedMeals = bundle.loggedMeals,
                kazeRecommendation = bundle.kazeRecommendation,
                isLoading = false
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DashboardUiState(isLoading = true)
        )

    fun onAddWaterClicked() {
        incrementWaterUseCase()
    }

    fun onSelectVibe(vibeId: String) {
        updateKazeVibeUseCase(vibeId)
    }
}
