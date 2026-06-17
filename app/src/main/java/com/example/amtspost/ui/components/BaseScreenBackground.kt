package com.example.amtspost.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.example.amtspost.ui.theme.GlowSky
import com.example.amtspost.ui.theme.GlowSlateMedium
import com.example.amtspost.ui.theme.GradientCenter
import com.example.amtspost.ui.theme.GradientEnd
import com.example.amtspost.ui.theme.GradientStart

@Composable
fun BaseScreenBackground(
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(GradientStart, GradientCenter, GradientEnd),
                    start = Offset(0f, 0f),
                    end = Offset(1200f, 2200f)
                )
            )
    ) {
        Box(
            modifier = Modifier
                .size(360.dp)
                .offset((-40).dp, (-60).dp)
                .blur(90.dp)
        ) {
            Box(Modifier.fillMaxSize().background(GlowSky.copy(alpha = 0.35f), CircleShape))
        }
        Box(
            modifier = Modifier
                .size(300.dp)
                .align(Alignment.BottomEnd)
                .offset(60.dp, 80.dp)
                .blur(85.dp)
        ) {
            Box(Modifier.fillMaxSize().background(GlowSlateMedium.copy(alpha = 0.4f), CircleShape))
        }

        content()
    }
}