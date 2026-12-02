package com.social.kcalz.data.repository

import com.social.kcalz.R
import com.social.kcalz.data.model.DailyFuel
import com.social.kcalz.data.model.HydrationData
import com.social.kcalz.data.model.KazeRecommendation
import com.social.kcalz.data.model.MacroNutrient
import com.social.kcalz.data.model.MealItem
import com.social.kcalz.data.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

interface DashboardRepository {
    fun getUserProfile(): Flow<UserProfile>
    fun getDailyFuel(): Flow<DailyFuel>
    fun getHydrationData(): Flow<HydrationData>
    fun getLoggedMeals(): Flow<List<MealItem>>
    fun getKazeRecommendation(): Flow<KazeRecommendation>

    fun incrementWater()
    fun logMeal(meal: MealItem)
    fun updateVibe(vibeId: String)
}

class DashboardRepositoryImpl : DashboardRepository {

    private val userProfileState = MutableStateFlow(
        UserProfile(
            name = "Maya",
            greetingDateText = "MONDAY, 12 OCTOBER",
            streakDays = 12,
            selectedVibeId = "millennial"
        )
    )

    private val dailyFuelState = MutableStateFlow(
        DailyFuel(
            consumedKcal = 1340,
            targetKcal = 2100,
            protein = MacroNutrient("PROTEIN", 92, 140),
            carbs = MacroNutrient("CARBS", 152, 240),
            fats = MacroNutrient("FATS", 40, 65)
        )
    )

    private val hydrationState = MutableStateFlow(
        HydrationData(consumedGlasses = 5, targetGlasses = 8)
    )

    private val loggedMealsState = MutableStateFlow(
        listOf(
            MealItem("1", "Overnight oats", "Breakfast · 08:15", "420", 420, R.drawable.ic_bowl_spoon),
            MealItem("2", "Chicken rice bowl", "Lunch · 12:42", "610", 610, R.drawable.ic_bowl),
            MealItem("3", "Yogurt & berries", "Snack · 15:10", "310", 310, R.drawable.ic_cherry)
        )
    )

    private val kazeRecommendationState = MutableStateFlow(
        KazeRecommendation(
            tagLine = "KAZE SAYS · DINNER SORTED",
            suggestion = "Salmon bowl · 560 kcal · 38g protein"
        )
    )

    override fun getUserProfile(): Flow<UserProfile> = userProfileState.asStateFlow()

    override fun getDailyFuel(): Flow<DailyFuel> = dailyFuelState.asStateFlow()

    override fun getHydrationData(): Flow<HydrationData> = hydrationState.asStateFlow()

    override fun getLoggedMeals(): Flow<List<MealItem>> = loggedMealsState.asStateFlow()

    override fun getKazeRecommendation(): Flow<KazeRecommendation> = kazeRecommendationState.asStateFlow()

    override fun incrementWater() {
        hydrationState.update { current ->
            if (current.consumedGlasses < current.targetGlasses) {
                current.copy(consumedGlasses = current.consumedGlasses + 1)
            } else current
        }
    }

    override fun logMeal(meal: MealItem) {
        loggedMealsState.update { current -> current + meal }
        dailyFuelState.update { current ->
            current.copy(consumedKcal = current.consumedKcal + meal.kcal)
        }
    }

    override fun updateVibe(vibeId: String) {
        userProfileState.update { current -> current.copy(selectedVibeId = vibeId) }
    }
}
