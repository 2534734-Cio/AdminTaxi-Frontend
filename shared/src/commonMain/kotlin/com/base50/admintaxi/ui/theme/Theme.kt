package com.base50.admintaxi.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Paleta exacta de ADMIN TAXI Web (W-01 a W-06)
val WebFondoPrincipal = Color(0xFF0D0E11)     // Fondo negro carbón de la web
val WebTarjetaFondo = Color(0xFF16181D)       // Fondo de tarjetas y contenedores
val WebInputFondo = Color(0xFF111216)         // Fondo de campos de texto
val WebBordeSutil = Color(0xFF2A2D35)         // Borde fino de tarjetas e inputs
val WebAmarillo = Color(0xFFFACC15)           // Amarillo vibrante #50 y botones
val WebAmarilloTexto = Color(0xFF0D0E11)      // Texto oscuro sobre botón amarillo

val WebTextoBlanco = Color(0xFFF8FAFC)        // Títulos y texto principal
val WebTextoGris = Color(0xFF94A3B8)          // Subtítulos y etiquetas

// Estados semánticos idénticos a W-02 y W-06
val WebVerde = Color(0xFF22C55E)              // DISPONIBLE / COMPLETADO / Asignado
val WebAzul = Color(0xFF3B82F6)               // EN SERVICIO / EN CAMINO
val WebRojo = Color(0xFFEF4444)               // AVERIADO / Cancelado / Error
val WebGrisBadge = Color(0xFF64748B)          // AUSENTE

private val Base50DarkColorScheme = darkColorScheme(
    primary = WebAmarillo,
    onPrimary = WebAmarilloTexto,
    secondary = WebAmarillo,
    onSecondary = WebAmarilloTexto,
    background = WebFondoPrincipal,
    onBackground = WebTextoBlanco,
    surface = WebTarjetaFondo,
    onSurface = WebTextoBlanco,
    error = WebRojo,
    onError = WebTextoBlanco
)

@Composable
fun Base50Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = Base50DarkColorScheme,
        content = content
    )
}