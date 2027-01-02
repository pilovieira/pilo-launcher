package br.com.pilovieira.launcher

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK
}

/**
 * The launcher's black and white palette. Backed by snapshot state, so composables and
 * Canvas drawing that read a color are redrawn when the theme changes.
 */
object Palette {
    var isDark by mutableStateOf(true)

    private fun pick(dark: Long, light: Long) = Color(if (isDark) dark else light)

    val background: Color get() = pick(0xFF000000, 0xFFFFFFFF)
    val foreground: Color get() = pick(0xFFFFFFFF, 0xFF000000)
    val gray: Color get() = pick(0xFF888888, 0xFF6B6B6B)
    val surface: Color get() = pick(0xFF111111, 0xFFF5F5F5)
    val surfaceRaised: Color get() = pick(0xFF1E1E1E, 0xFFEEEEEE)
    val divider: Color get() = pick(0xFF222222, 0xFFE0E0E0)
    val outline: Color get() = pick(0xFF333333, 0xFFCCCCCC)
    val faint: Color get() = pick(0xFF555555, 0xFFAAAAAA)
    val dim: Color get() = pick(0xFF777777, 0xFF777777)
    val secondary: Color get() = pick(0xFFAAAAAA, 0xFF555555)
}
