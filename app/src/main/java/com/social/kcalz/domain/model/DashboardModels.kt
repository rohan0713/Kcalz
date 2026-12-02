package com.social.kcalz.domain.model

data class MacroNutrient(
    val name: String,
    val consumed: Int,
    val target: Int,
    val unit: String = "g"
)

data class DailyFuel(
    val consumedKcal: Int,
    val targetKcal: Int,
    val protein: MacroNutrient,
    val carbs: MacroNutrient,
    val fats: MacroNutrient
) {
    val remainingKcal: Int
        get() = (targetKcal - consumedKcal).coerceAtLeast(0)

    val progressPercentage: Float
        get() = if (targetKcal > 0) (consumedKcal.toFloat() / targetKcal.toFloat()).coerceIn(0f, 1f) else 0f
}

data class MealItem(
    val id: String,
    val name: String,
    val category: String,
    val time: String,
    val kcal: Int,
    val iconResId: Int
)

data class HydrationData(
    val consumedGlasses: Int,
    val targetGlasses: Int = 8
)

data class KazeRecommendation(
    val tagLine: String,
    val suggestion: String
)

data class UserProfile(
    val name: String,
    val greetingDateText: String,
    val streakDays: Int,
    val selectedVibeId: String
)

data class KazePersona(
    val id: String,
    val name: String,
    val tag: String,
    val quote: String
)

val defaultKazePersonas = listOf(
    KazePersona(
        id = "gen_z",
        name = "Gen Z bestie",
        tag = "Under 24",
        quote = "bro your macros today are actually elite fr fr"
    ),
    KazePersona(
        id = "diva",
        name = "Diva / savage queen",
        tag = "Under 24 · female",
        quote = "not you logging that cookie sis, we talked about this"
    ),
    KazePersona(
        id = "millennial",
        name = "Millennial friend",
        tag = "25–35 · your match",
        quote = "solid lunch, macros looking really balanced today"
    ),
    KazePersona(
        id = "mentor",
        name = "Wise mentor",
        tag = "35+",
        quote = "consistency over perfection. you're doing great."
    )
)
