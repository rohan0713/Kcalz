package com.social.kcalz.domain.repository

import com.social.kcalz.domain.model.ChatMessage
import com.social.kcalz.domain.model.GroupItem
import com.social.kcalz.domain.model.SuggestedGroup
import kotlinx.coroutines.flow.Flow

interface GroupsRepository {
    fun getMyGroups(): Flow<List<GroupItem>>
    fun getSuggestedGroups(): Flow<List<SuggestedGroup>>
    fun getGroupChatMessages(groupId: String): Flow<List<ChatMessage>>
    fun sendMessage(groupId: String, text: String)
    fun joinGroup(groupId: String)
}
