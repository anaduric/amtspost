package com.example.amtspost.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.amtspost.ui.theme.TextPrimary

@Composable
fun BaseDivider() {
    Box(
        modifier = Modifier
            .width(30.dp)
            .height(1.dp)
            .background(TextPrimary.copy(alpha = 0.1f))
    )
}