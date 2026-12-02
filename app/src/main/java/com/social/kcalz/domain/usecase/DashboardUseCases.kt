package com.social.kcalz.domain.usecase

import com.social.kcalz.domain.model.DailyFuel
import com.social.kcalz.domain.model.HydrationData
import com.social.kcalz.domain.model.KazeRecommendation
import com.social.kcalz.domain.model.MealItem
import com.social.kcalz.domain.model.UserProfile
import com.social.kcalz.domain.repository.DashboardRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

data class DashboardDataBundle(
    val userProfile: UserProfile,
    val dailyFuel: DailyFuel,
    val hydration: HydrationData,
    val loggedMeals: List<MealItem>,
    val kazeRecommendation: KazeRecommendation
)

class GetDashboardDataUseCase(
    private val repository: DashboardRepository
) {
    operator fun invoke(): Flow<DashboardDataBundle> {
        return combine(
            repository.getUserProfile(),
            repository.getDailyFuel(),
            repository.getHydrationData(),
            repository.getLoggedMeals(),
            repository.getKazeRecommendation()
        ) { profile, fuel, hydration, meals, kaze ->
            DashboardDataBundle(
                userProfile = profile,
                dailyFuel = fuel,
                hydration = hydration,
                loggedMeals = meals,
                kazeRecommendation = kaze
            )
        }
    }
}

class IncrementWaterUseCase(
    private val repository: DashboardRepository
) {
    operator fun invoke() = repository.incrementWater()
}

class UpdateKazeVibeUseCase(
    private val repository: DashboardRepository
) {
    operator fun invoke(vibeId: String) = repository.updateVibe(vibeId)
}

class LogMealUseCase(
    private val repository: DashboardRepository
) {
    operator fun invoke(meal: MealItem) = repository.logMeal(meal)
}
