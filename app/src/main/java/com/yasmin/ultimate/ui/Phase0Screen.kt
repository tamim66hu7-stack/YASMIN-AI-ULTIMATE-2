package com.yasmin.ultimate.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.yasmin.ultimate.ui.theme.YasminDeepSpace
import com.yasmin.ultimate.ui.theme.YasminGlow
import com.yasmin.ultimate.ui.theme.YasminOrchid
import com.yasmin.ultimate.ui.theme.YasminPink
import com.yasmin.ultimate.ui.theme.YasminPurple
import com.yasmin.ultimate.ui.theme.YasminText

/**
 * Phase 0 placeholder. It proves the build, theme, and launch pipeline work.
 * Phase 1 replaces it with the real holographic home screen.
 */
@Composable
fun Phase0Screen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        YasminDeepSpace,
                        YasminPurple.copy(alpha = 0.35f),
                        YasminPink.copy(alpha = 0.25f),
                        YasminDeepSpace
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "YASMIN AI ULTIMATE",
                style = MaterialTheme.typography.headlineMedium,
                color = YasminGlow,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "নমস্কার, আমি ইয়াসমিন।",
                style = MaterialTheme.typography.titleLarge,
                color = YasminText,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Phase 0 · build pipeline online",
                style = MaterialTheme.typography.bodyMedium,
                color = YasminOrchid,
                textAlign = TextAlign.Center
            )
        }
    }
}
