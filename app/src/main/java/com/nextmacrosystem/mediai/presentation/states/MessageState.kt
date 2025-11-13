package com.nextmacrosystem.mediai.presentation.states

import com.nextmacrosystem.mediai.domain.models.ChatMessage

sealed class MessageState {
    object Typing : MessageState()
    data class Received(val chatMessage: ChatMessage) : MessageState()
    data class Error(val message: String) : MessageState()
}