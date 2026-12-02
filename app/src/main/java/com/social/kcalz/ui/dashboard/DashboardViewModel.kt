package com.social.kcalz.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.social.kcalz.data.model.DailyFuel
import com.social.kcalz.data.model.HydrationData
import com.social.kcalz.data.model.KazeRecommendation
import com.social.kcalz.data.model.MealItem
import com.social.kcalz.data.model.UserProfile
import com.social.kcalz.data.repository.DashboardRepository
import com.social.kcalz.data.repository.DashboardRepositoryImpl
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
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
    private val repository: DashboardRepository = DashboardRepositoryImpl()
) : ViewModel() {

    val uiState: StateFlow<DashboardUiState> = combine(
        repository.getUserProfile(),
        repository.getDailyFuel(),
        repository.getHydrationData(),
        repository.getLoggedMeals(),
        repository.getKazeRecommendation()
    ) { profile, fuel, hydration, meals, kaze ->
        DashboardUiState(
            userProfile = profile,
            dailyFuel = fuel,
            hydration = hydration,
            loggedMeals = meals,
            kazeRecommendation = kaze,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DashboardUiState(isLoading = true)
    )

    fun onAddWaterClicked() {
        repository.incrementWater()
    }

    fun onSelectVibe(vibeId: String) {
        repository.updateVibe(vibeId)
    }
}
