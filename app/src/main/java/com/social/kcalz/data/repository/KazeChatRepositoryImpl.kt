package com.social.kcalz.data.repository

import com.social.kcalz.domain.model.KazeChatMessage
import com.social.kcalz.domain.model.MealSnapResult
import com.social.kcalz.domain.repository.KazeChatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class KazeChatRepositoryImpl : KazeChatRepository {

    private val messagesState = MutableStateFlow(
        listOf(
            KazeChatMessage(
                id = "1",
                sender = "Kaze",
                time = "12:30",
                text = "Hey Maya! I'm Kaze, your AI nutrition partner. What's on your mind today? Looking for meal ideas, macro breakdowns, or quick logging?",
                isKaze = true,
                suggestedPrompts = listOf(
                    "Suggest dinner for tonight",
                    "Check my macro balance",
                    "How much protein left?"
                )
            )
        )
    )

    override fun getKazeChatMessages(): Flow<List<KazeChatMessage>> = messagesState.asStateFlow()

    override fun sendKazeMessage(text: String) {
        if (text.isBlank()) return
        val userMsg = KazeChatMessage(
            id = System.currentTimeMillis().toString(),
            sender = "Maya",
            time = "12:45",
            text = text,
            isKaze = false
        )
        val kazeReply = KazeChatMessage(
            id = (System.currentTimeMillis() + 1).toString(),
            sender = "Kaze",
            time = "12:45",
            text = "Great question! Based on your target of 2,100 kcal and 140g protein, you have 760 kcal and 48g protein remaining. I recommend a grilled salmon bowl with quinoa for dinner!",
            isKaze = true
        )
        messagesState.update { current -> current + userMsg + kazeReply }
    }

    override fun analyzeMealSnap(): Flow<MealSnapResult> {
        return MutableStateFlow(
            MealSnapResult(
                foodName = "Grilled Salmon Salad Bowl",
                estimatedKcal = 540,
                protein = 42,
                carbs = 22,
                fats = 18,
                confidenceScore = 0.94f,
                category = "Dinner"
            )
        ).asStateFlow()
    }

    override fun logManualMeal(
        name: String,
        category: String,
        kcal: Int,
        protein: Int,
        carbs: Int,
        fats: Int
    ) {
    }
}
