package com.nextmacrosystem.mediai.data

import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content

class ChatRepository {
    suspend fun sendMessage(message: String, generativeModel: GenerativeModel): String? {
        return generativeModel.generateContent(
            content {
                text("$message, responde en un maximo de 50 palabras por favor")
            }
        ).text
    }
}