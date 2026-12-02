package com.social.kcalz.domain.repository

import com.social.kcalz.domain.model.KazeChatMessage
import com.social.kcalz.domain.model.MealSnapResult
import kotlinx.coroutines.flow.Flow

interface KazeChatRepository {
    fun getKazeChatMessages(): Flow<List<KazeChatMessage>>
    fun sendKazeMessage(text: String)
    fun analyzeMealSnap(): Flow<MealSnapResult>
    fun logManualMeal(name: String, category: String, kcal: Int, protein: Int, carbs: Int, fats: Int)
}
