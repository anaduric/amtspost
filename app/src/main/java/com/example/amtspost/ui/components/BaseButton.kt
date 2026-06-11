package com.example.amtspost.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.amtspost.ui.theme.SlateLight
import com.example.amtspost.ui.theme.SlateMedium
import com.example.amtspost.ui.theme.TextPrimary

@Composable
fun BaseButton(text: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp)
            .shadow(
                elevation = 20.dp,
                shape = CircleShape,
                spotColor = TextPrimary.copy(alpha = 0.32f),
                ambientColor = SlateMedium.copy(alpha = 0.12f)
            )
            .clip(CircleShape)
            .background(
                Brush.horizontalGradient(
                    colors = listOf(SlateMedium, SlateLight),
                    startX = 0f,
                    endX = 900f
                )
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            letterSpacing = 0.4.sp
        )
    }
}