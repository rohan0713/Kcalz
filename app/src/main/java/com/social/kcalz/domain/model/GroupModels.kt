package com.social.kcalz.domain.model

data class GroupItem(
    val id: String,
    val name: String,
    val lastMessageTime: String,
    val lastMessageText: String,
    val memberAvatars: List<String>,
    val unreadCount: Int = 0,
    val iconResId: Int
)

data class SuggestedGroup(
    val id: String,
    val name: String,
    val description: String,
    val membersSummary: String,
    val isJoined: Boolean = false
)

data class MealLogData(
    val user: String,
    val mealType: String,
    val time: String,
    val foodName: String,
    val kcal: Int,
    val protein: String,
    val carbs: String,
    val fats: String
)

data class ChatMessage(
    val id: String,
    val senderName: String,
    val time: String,
    val text: String? = null,
    val isKaze: Boolean = false,
    val mealLog: MealLogData? = null,
    val avatarText: String = "",
    val reactions: String? = null
)
