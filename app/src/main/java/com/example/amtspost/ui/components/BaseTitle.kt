package com.example.amtspost.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp
import com.example.amtspost.ui.theme.NavyPrimary
import com.example.amtspost.ui.theme.TextPrimary

@Composable
fun BaseTitle() {
    Text(
        text = buildAnnotatedString {
            withStyle(
                SpanStyle(
                    color = TextPrimary,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 52.sp,
                    letterSpacing = (-2.8).sp
                )
            ) { append("Amts") }
            withStyle(
                SpanStyle(
                    color = NavyPrimary,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 52.sp,
                    letterSpacing = (-2.8).sp
                )
            ) { append("post") }
        }
    )
}