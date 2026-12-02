package com.social.kcalz.domain.repository

import com.social.kcalz.domain.model.DailyFuel
import com.social.kcalz.domain.model.HydrationData
import com.social.kcalz.domain.model.KazeRecommendation
import com.social.kcalz.domain.model.MealItem
import com.social.kcalz.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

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
