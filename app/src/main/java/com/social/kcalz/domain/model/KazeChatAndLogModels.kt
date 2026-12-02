package com.social.kcalz.domain.model

data class KazeChatMessage(
    val id: String,
    val sender: String,
    val time: String,
    val text: String,
    val isKaze: Boolean = false,
    val suggestedPrompts: List<String> = emptyList()
)

data class MealSnapResult(
    val foodName: String,
    val estimatedKcal: Int,
    val protein: Int,
    val carbs: Int,
    val fats: Int,
    val confidenceScore: Float = 0.92f,
    val category: String = "Lunch"
)
