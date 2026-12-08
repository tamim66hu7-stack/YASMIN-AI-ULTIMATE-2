package com.yasmin.ultimate.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

/**
 * Yasmin is always dark. The holographic look depends on a dark base,
 * so the light theme is ignored on purpose.
 */
@Composable
fun YasminTheme(content: @Composable () -> Unit) {
    val scheme = darkColorScheme(
        primary = YasminPink,
        secondary = YasminPurple,
        tertiary = YasminGlow,
        background = YasminDeepSpace,
        surface = YasminDeepSpace,
        onPrimary = YasminDeepSpace,
        onBackground = YasminText,
        onSurface = YasminText
    )
    MaterialTheme(
        colorScheme = scheme,
        content = content
    )
}
