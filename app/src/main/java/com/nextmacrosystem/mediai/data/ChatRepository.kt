package com.nextmacrosystem.mediai.data

import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content

class ChatRepository {
    suspend fun sendMessage(message: String, generativeModel: GenerativeModel): String? {
        return generativeModel.generateContent(
            content {
                text("Eres un asistente medico, y estas hablando con el usuario acerca de mejorar su bienestar o tomar cartas en el asunto para mejorar su salud, si es necesario preguntale mas detalles para ayudarlo de mejor manera:$message, responde en un maximo de 50 palabras por favor")
            }
        ).text
    }
}