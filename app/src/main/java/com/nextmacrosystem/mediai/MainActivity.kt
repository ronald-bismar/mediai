package com.nextmacrosystem.mediai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.nextmacrosystem.mediai.presentation.ChatViewModel
import com.nextmacrosystem.mediai.presentation.screens.MediAIChatScreen
import com.nextmacrosystem.mediai.ui.theme.MediAITheme

// Colores personalizados elegantes
val PrimaryBlue = Color(0xFF4E63F5)
val LightBlue = Color(0xFF6B7EFF)
val VeryLightBlue = Color(0xFFE8EBFF)
val BackgroundGray = Color(0xFFF5F7FB)
val DarkText = Color(0xFF1A1D2E)
val LightText = Color(0xFF6B7280)


class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<ChatViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MediAITheme {
                MediAIChatScreen(viewModel)
            }
        }
    }
}

fun getSimulatedResponse(userMessage: String): String {
    val responses = listOf(
        "Entiendo. ¿Desde cuándo experimentas estos síntomas? ¿Han empeorado con el tiempo?",
        "Gracias por compartir esa información. ¿Presentas algún otro síntoma como fiebre, dolor o fatiga?",
        "Esos síntomas podrían tener varias causas. ¿Has notado si empeoran en algún momento específico del día?",
        "Es importante evaluar el contexto completo. ¿Has tenido cambios recientes en tu alimentación o rutina?",
        "Te recomiendo agendar una cita con un médico para una evaluación profesional. ¿Hay algo más que quieras comentarme?"
    )
    return responses.random()
}