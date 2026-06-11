package com.example.amtspost.ui.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.amtspost.ui.theme.*

@Composable
fun DetailScreen(navController: NavController, letterId: Int, viewModel: DetailViewModel = viewModel()) {
    val letter by viewModel.letter.collectAsState()
    val analysis by viewModel.analysis.collectAsState()
    val deadlines by viewModel.deadlines.collectAsState()
    val todos by viewModel.todos.collectAsState()

    LaunchedEffect(letterId) { viewModel.loadLetter(letterId) }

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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .shadow(8.dp, CircleShape, spotColor = TextPrimary.copy(alpha = 0.1f))
                            .background(CardBg.copy(alpha = 0.8f), CircleShape)
                            .border(1.dp, BorderMuted, CircleShape)
                            .clip(CircleShape)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = ripple(bounded = true, color = TextPrimary.copy(alpha = 0.1f))
                            ) { navController.popBackStack() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Zurück",
                            tint = TextPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(Modifier.width(16.dp))

                    Text(
                        text = letter?.title ?: "Brief",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        letterSpacing = (-0.5).sp,
                        maxLines = 1
                    )
                }

                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .shadow(4.dp, CircleShape, spotColor = TextPrimary.copy(alpha = 0.05f))
                        .background(NavyLight, CircleShape)
                        .border(1.dp, BorderMuted, CircleShape)
                        .clip(CircleShape)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = ripple(bounded = true, color = TextPrimary.copy(alpha = 0.1f))
                        ) { viewModel.deleteLetter { navController.popBackStack() } },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Löschen",
                        tint = TextPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                letter?.let { l ->
                    Text(
                        text = l.date.toString(),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextMuted,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }

                analysis?.let { a ->
                    DetailSection(
                        icon = Icons.Default.Description,
                        iconColor = NavyPrimary,
                        title = "Erklärung"
                    ) {
                        Text(
                            text = a.explanation,
                            fontSize = 14.sp,
                            color = TextSecond,
                            lineHeight = 22.sp
                        )
                    }
                }

                if (deadlines.isNotEmpty()) {
                    DetailSection(
                        icon = Icons.Default.WarningAmber,
                        iconColor = Color(0xFFE65100),
                        title = "Fristen"
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            deadlines.forEach { deadline ->
                                val hasRealDate = deadline.dueDate.year != 2099
                                Text(
                                    text = if (hasRealDate)
                                        "${deadline.title.substringAfter("-").trim()}: ${deadline.dueDate.date}"
                                    else
                                        deadline.title.substringAfter("-").trim(),
                                    fontSize = 14.sp,
                                    color = TextSecond,
                                    lineHeight = 22.sp
                                )
                            }
                        }
                    }
                }

                if (todos.isNotEmpty()) {
                    DetailSection(
                        icon = Icons.Default.TaskAlt,
                        iconColor = Color(0xFF2E7D32),
                        title = "To-Dos"
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            todos.forEach { todo ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Checkbox(
                                        checked = todo.isCompleted,
                                        onCheckedChange = { checked -> viewModel.toggleTodo(todo, checked) },
                                        colors = CheckboxDefaults.colors(
                                            checkedColor = NavyPrimary,
                                            uncheckedColor = BorderMuted,
                                            checkmarkColor = Color.White
                                        )
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = todo.task,
                                        fontSize = 14.sp,
                                        color = if (todo.isCompleted) TextMuted else TextSecond,
                                        lineHeight = 20.sp
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun DetailSection(
    icon: ImageVector,
    iconColor: Color,
    title: String,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 52.dp,
                shape = RoundedCornerShape(28.dp),
                spotColor = TextPrimary.copy(alpha = 0.12f),
                ambientColor = NavyPrimary.copy(alpha = 0.02f)
            ),
        shape = RoundedCornerShape(28.dp),
        color = CardBg
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .background(iconColor.copy(alpha = 0.08f), RoundedCornerShape(12.dp))
                        .border(1.dp, iconColor.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconColor,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(Modifier.width(14.dp))
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = TextPrimary
                )
            }

            Spacer(Modifier.height(18.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(BorderMuted)
            )

            Spacer(Modifier.height(18.dp))

            content()
        }
    }
}