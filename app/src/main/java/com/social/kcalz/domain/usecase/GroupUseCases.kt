package com.social.kcalz.domain.usecase

import com.social.kcalz.domain.model.ChatMessage
import com.social.kcalz.domain.model.GroupItem
import com.social.kcalz.domain.model.SuggestedGroup
import com.social.kcalz.domain.repository.GroupsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

data class GroupsOverviewBundle(
    val myGroups: List<GroupItem>,
    val suggestedGroups: List<SuggestedGroup>
)

class GetGroupsOverviewUseCase(
    private val repository: GroupsRepository
) {
    operator fun invoke(): Flow<GroupsOverviewBundle> {
        return combine(
            repository.getMyGroups(),
            repository.getSuggestedGroups()
        ) { myGroups, suggested ->
            GroupsOverviewBundle(
                myGroups = myGroups,
                suggestedGroups = suggested
            )
        }
    }
}

class GetGroupChatUseCase(
    private val repository: GroupsRepository
) {
    operator fun invoke(groupId: String): Flow<List<ChatMessage>> =
        repository.getGroupChatMessages(groupId)
}

class SendGroupMessageUseCase(
    private val repository: GroupsRepository
) {
    operator fun invoke(groupId: String, text: String) =
        repository.sendMessage(groupId, text)
}

class JoinGroupUseCase(
    private val repository: GroupsRepository
) {
    operator fun invoke(groupId: String) =
        repository.joinGroup(groupId)
}
