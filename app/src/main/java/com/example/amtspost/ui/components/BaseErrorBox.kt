package com.example.amtspost.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.amtspost.ui.theme.NavyPrimary

@Composable
fun BaseErrorBox(message: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(NavyPrimary.copy(alpha = 0.07f), RoundedCornerShape(12.dp))
            .border(1.dp, NavyPrimary.copy(alpha = 0.22f), RoundedCornerShape(12.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            message,
            color = NavyPrimary,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium
        )
    }
}