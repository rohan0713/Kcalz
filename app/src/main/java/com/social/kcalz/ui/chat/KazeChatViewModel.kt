package com.social.kcalz.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.social.kcalz.data.repository.KazeChatRepositoryImpl
import com.social.kcalz.domain.model.KazeChatMessage
import com.social.kcalz.domain.repository.KazeChatRepository
import com.social.kcalz.domain.usecase.GetKazeChatMessagesUseCase
import com.social.kcalz.domain.usecase.SendKazeMessageUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class KazeChatViewModel(
    repository: KazeChatRepository = KazeChatRepositoryImpl(),
    getKazeChatMessagesUseCase: GetKazeChatMessagesUseCase = GetKazeChatMessagesUseCase(repository),
    private val sendKazeMessageUseCase: SendKazeMessageUseCase = SendKazeMessageUseCase(repository)
) : ViewModel() {

    val chatMessages: StateFlow<List<KazeChatMessage>> = getKazeChatMessagesUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun onSendMessage(text: String) {
        sendKazeMessageUseCase(text)
    }
}
