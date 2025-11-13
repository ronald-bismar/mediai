package com.nextmacrosystem.mediai.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import com.nextmacrosystem.mediai.BuildConfig
import com.nextmacrosystem.mediai.data.ChatRepository
import com.nextmacrosystem.mediai.domain.models.ChatMessage
import com.nextmacrosystem.mediai.presentation.states.MessageState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {

    val repository = ChatRepository()

    val generativeModel = GenerativeModel(
        modelName = "gemini-2.0-flash",
        apiKey = BuildConfig.API_KEY
    )

    val mensajeInicial = ChatMessage(
        text = "👋 ¡Hola! Soy tu asistente médico virtual.\n\nEstoy aquí para ayudarte a comprender tus síntomas. Por favor, describe detalladamente lo que sientes.\n\n⚠️ Recuerda: Esto es solo orientación. En emergencias, contacta al 911.",
        isFromUser = false
    )

    private val _state = MutableStateFlow<MessageState>(MessageState.Received(mensajeInicial))
    var state: StateFlow<MessageState> = _state

    fun sendMessage(message: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {

                _state.value = MessageState.Typing

                val respuesta = repository.sendMessage(message, generativeModel)

                respuesta?.let {
                    val chatMessage = ChatMessage(respuesta, false)

                    _state.value = MessageState.Received(chatMessage)
                }

            }catch (e: Exception){
                _state.value = MessageState.Error(e.message?: "Ocurrió un error")
            }
        }
    }

}