package com.social.kcalz.domain.usecase

import com.social.kcalz.domain.model.KazeChatMessage
import com.social.kcalz.domain.model.MealSnapResult
import com.social.kcalz.domain.repository.KazeChatRepository
import kotlinx.coroutines.flow.Flow

class GetKazeChatMessagesUseCase(
    private val repository: KazeChatRepository
) {
    operator fun invoke(): Flow<List<KazeChatMessage>> = repository.getKazeChatMessages()
}

class SendKazeMessageUseCase(
    private val repository: KazeChatRepository
) {
    operator fun invoke(text: String) = repository.sendKazeMessage(text)
}

class AnalyzeMealSnapUseCase(
    private val repository: KazeChatRepository
) {
    operator fun invoke(): Flow<MealSnapResult> = repository.analyzeMealSnap()
}

class LogManualMealUseCase(
    private val repository: KazeChatRepository
) {
    operator fun invoke(name: String, category: String, kcal: Int, protein: Int, carbs: Int, fats: Int) =
        repository.logManualMeal(name, category, kcal, protein, carbs, fats)
}
