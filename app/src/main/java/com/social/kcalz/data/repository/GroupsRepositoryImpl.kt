package com.social.kcalz.data.repository

import com.social.kcalz.R
import com.social.kcalz.domain.model.ChatMessage
import com.social.kcalz.domain.model.GroupItem
import com.social.kcalz.domain.model.MealLogData
import com.social.kcalz.domain.model.SuggestedGroup
import com.social.kcalz.domain.repository.GroupsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GroupsRepositoryImpl : GroupsRepository {

    private val myGroupsState = MutableStateFlow(
        listOf(
            GroupItem(
                id = "1",
                name = "The Lunch Club",
                lastMessageTime = "12:48",
                lastMessageText = "Kaze: 4 of 6 logged. Keep it rolling.",
                memberAvatars = listOf("MC", "JL", "AP", "+3"),
                unreadCount = 3,
                iconResId = R.drawable.ic_bowl_spoon
            ),
            GroupItem(
                id = "2",
                name = "6AM Strength",
                lastMessageTime = "12:48",
                lastMessageText = "Jordan: Tomorrow’s session is on 💪",
                memberAvatars = listOf("MC", "JL", "AP", "+3"),
                unreadCount = 8,
                iconResId = R.drawable.ic_barbell
            ),
            GroupItem(
                id = "3",
                name = "Weekend Warriors",
                lastMessageTime = "12:48",
                lastMessageText = "Alex: Big walk, bigger breakfast.",
                memberAvatars = listOf("MC", "JL", "AP", "+3"),
                unreadCount = 0,
                iconResId = R.drawable.ic_mountain
            )
        )
    )

    private val suggestedGroupsState = MutableStateFlow(
        listOf(
            SuggestedGroup(
                id = "s1",
                name = "Protein, please",
                description = "Like you: 140g protein is the mission.",
                membersSummary = "28 members · Active daily"
            ),
            SuggestedGroup(
                id = "s2",
                name = "Steady Deficit",
                description = "Shared goals. Sustainable weight loss.",
                membersSummary = "42 members · 12 near you"
            )
        )
    )

    private val chatMessagesState = MutableStateFlow(
        mutableMapOf(
            "1" to listOf(
                ChatMessage(
                    id = "m1",
                    senderName = "Jordan",
                    time = "12:43",
                    text = "Lunch break = fuel break. Who’s logging with me?",
                    avatarText = "JL"
                ),
                ChatMessage(
                    id = "m2",
                    senderName = "Maya",
                    time = "12:42",
                    mealLog = MealLogData(
                        user = "Maya",
                        mealType = "Lunch",
                        time = "12:42",
                        foodName = "Chicken rice bowl",
                        kcal = 610,
                        protein = "47g protein",
                        carbs = "64g carbs",
                        fats = "18g fats"
                    ),
                    reactions = "🔥 3    💪 2    + React"
                ),
                ChatMessage(
                    id = "m3",
                    senderName = "Kaze · Squad update",
                    time = "12:45",
                    text = "solid lunch, macros looking really balanced today. Squad’s at 67% logged — Alex and Sam, you’re up next.",
                    isKaze = true
                ),
                ChatMessage(
                    id = "m4",
                    senderName = "Alex",
                    time = "12:48",
                    text = "On it. Chicken bowl is looking elite 🔥",
                    avatarText = "AP"
                )
            )
        )
    )

    override fun getMyGroups(): Flow<List<GroupItem>> = myGroupsState.asStateFlow()

    override fun getSuggestedGroups(): Flow<List<SuggestedGroup>> = suggestedGroupsState.asStateFlow()

    override fun getGroupChatMessages(groupId: String): Flow<List<ChatMessage>> {
        val list = chatMessagesState.value[groupId] ?: emptyList()
        return MutableStateFlow(list).asStateFlow()
    }

    override fun sendMessage(groupId: String, text: String) {
        if (text.isBlank()) return
        val newMessage = ChatMessage(
            id = System.currentTimeMillis().toString(),
            senderName = "You",
            time = "Just now",
            text = text,
            avatarText = "MC"
        )
        chatMessagesState.update { currentMap ->
            val updatedList = (currentMap[groupId] ?: emptyList()) + newMessage
            currentMap.toMutableMap().apply { put(groupId, updatedList) }
        }
    }

    override fun joinGroup(groupId: String) {
        suggestedGroupsState.update { current ->
            current.map { group ->
                if (group.id == groupId) group.copy(isJoined = true) else group
            }
        }
    }
}
