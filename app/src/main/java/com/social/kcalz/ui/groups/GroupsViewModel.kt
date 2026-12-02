package com.social.kcalz.ui.groups

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.social.kcalz.data.repository.GroupsRepositoryImpl
import com.social.kcalz.domain.model.ChatMessage
import com.social.kcalz.domain.model.GroupItem
import com.social.kcalz.domain.repository.GroupsRepository
import com.social.kcalz.domain.usecase.GetGroupChatUseCase
import com.social.kcalz.domain.usecase.GetGroupsOverviewUseCase
import com.social.kcalz.domain.usecase.GroupsOverviewBundle
import com.social.kcalz.domain.usecase.JoinGroupUseCase
import com.social.kcalz.domain.usecase.SendGroupMessageUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn

@OptIn(ExperimentalCoroutinesApi::class)
class GroupsViewModel(
    repository: GroupsRepository = GroupsRepositoryImpl(),
    getGroupsOverviewUseCase: GetGroupsOverviewUseCase = GetGroupsOverviewUseCase(repository),
    private val getGroupChatUseCase: GetGroupChatUseCase = GetGroupChatUseCase(repository),
    private val sendGroupMessageUseCase: SendGroupMessageUseCase = SendGroupMessageUseCase(repository),
    private val joinGroupUseCase: JoinGroupUseCase = JoinGroupUseCase(repository)
) : ViewModel() {

    val overviewState: StateFlow<GroupsOverviewBundle?> = getGroupsOverviewUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    private val _selectedGroup = MutableStateFlow<GroupItem?>(null)
    val selectedGroup: StateFlow<GroupItem?> = _selectedGroup.asStateFlow()

    val chatMessages: StateFlow<List<ChatMessage>> = _selectedGroup
        .flatMapLatest { group ->
            if (group != null) getGroupChatUseCase(group.id) else flowOf(emptyList())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun onSelectGroup(group: GroupItem) {
        _selectedGroup.value = group
    }

    fun onClearSelectedGroup() {
        _selectedGroup.value = null
    }

    fun onSendMessage(text: String) {
        val currentGroup = _selectedGroup.value ?: return
        sendGroupMessageUseCase(currentGroup.id, text)
    }

    fun onJoinGroup(groupId: String) {
        joinGroupUseCase(groupId)
    }
}
