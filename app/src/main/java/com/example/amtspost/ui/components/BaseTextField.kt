package com.example.amtspost.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.amtspost.ui.theme.NavyPrimary
import com.example.amtspost.ui.theme.BorderMuted
import com.example.amtspost.ui.theme.IceGray
import com.example.amtspost.ui.theme.TextMuted
import com.example.amtspost.ui.theme.TextPrimary

@Composable
fun BaseTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    isPassword: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, fontSize = 14.sp) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = TextPrimary,
            unfocusedTextColor = TextPrimary,
            focusedBorderColor = NavyPrimary,
            unfocusedBorderColor = BorderMuted,
            cursorColor = NavyPrimary,
            focusedLabelColor = NavyPrimary,
            unfocusedLabelColor = TextMuted,
            focusedContainerColor = Color(0xFFFFFBFA),
            unfocusedContainerColor = IceGray,
        )
    )
}