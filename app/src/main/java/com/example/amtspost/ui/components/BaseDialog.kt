package com.example.amtspost.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.amtspost.ui.theme.CardBg
import com.example.amtspost.ui.theme.TextPrimary

@Composable
fun BaseDialog(
    onDismissRequest: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    Dialog(onDismissRequest = onDismissRequest) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 52.dp,
                    shape = RoundedCornerShape(28.dp),
                    spotColor = TextPrimary.copy(alpha = 0.2f)
                ),
            shape = RoundedCornerShape(28.dp),
            color = CardBg
        ) {
            Column(
                modifier = Modifier.padding(28.dp),
                content = content
            )
        }
    }
}