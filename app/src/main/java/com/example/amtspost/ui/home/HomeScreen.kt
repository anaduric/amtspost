package com.example.amtspost.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.amtspost.ui.Detail
import com.example.amtspost.ui.Scan
import com.example.amtspost.ui.Settings
import com.example.amtspost.ui.components.BaseButton
import com.example.amtspost.ui.theme.BorderMuted
import com.example.amtspost.ui.theme.CardBg
import com.example.amtspost.ui.theme.GradientCenter
import com.example.amtspost.ui.theme.GradientEnd
import com.example.amtspost.ui.theme.GradientStart
import com.example.amtspost.ui.theme.NavyPrimary
import com.example.amtspost.ui.theme.TextMuted
import com.example.amtspost.ui.theme.TextPrimary
import com.example.amtspost.ui.theme.TextSecond
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: HomeViewModel) {
    val letters by viewModel.letters.collectAsState()
    val deadlines by viewModel.deadlines.collectAsState()

    val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current
    LaunchedEffect(lifecycleOwner) {
        viewModel.loadLetters()
    }

    Box(modifier = Modifier.fillMaxSize()) {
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
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = buildAnnotatedString {
                        withStyle(style = SpanStyle(color = TextPrimary, fontWeight = FontWeight.Bold)) {
                            append("Amts")
                        }
                        withStyle(style = SpanStyle(color = NavyPrimary, fontWeight = FontWeight.Medium)) {
                            append("post")
                        }
                    },
                    fontSize = 28.sp,
                    letterSpacing = (-0.5).sp
                )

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
                        ) { navController.navigate(Settings) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Settings,
                        contentDescription = "Einstellungen",
                        tint = TextSecond,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(bottom = 24.dp, top = 8.dp)
            ) {
                if (letters.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 120.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Keine Briefe vorhanden",
                                color = TextMuted,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                } else {
                    items(letters) { letter ->
                        BriefCard(
                            brief = Brief(
                                id = letter.id.value,
                                titel = letter.title,
                                rawDatum = letter.date.toString(),
                                deadline = deadlines[letter.id.value]
                            ),
                            onClick = { navController.navigate(Detail(letter.id.value)) }
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 20.dp)
            ) {
                BaseButton(text = "Brief scannen") {
                    navController.navigate(Scan)
                }
            }
        }
    }
}

@Composable
fun BriefCard(brief: Brief, onClick: () -> Unit) {
    val (formattedDate, _) = formatDateTime(brief.rawDatum)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp)
            .shadow(
                elevation = 40.dp,
                shape = RoundedCornerShape(28.dp),
                spotColor = TextPrimary.copy(alpha = 0.08f),
                ambientColor = Color(0xFF3366FF).copy(alpha = 0.03f)
            )
            .clip(RoundedCornerShape(28.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(28.dp),
        color = CardBg.copy(alpha = 0.9f)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(NavyPrimary.copy(alpha = 0.08f), RoundedCornerShape(14.dp))
                    .border(1.dp, NavyPrimary.copy(alpha = 0.12f), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Description,
                    contentDescription = null,
                    tint = NavyPrimary,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = brief.titel,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    letterSpacing = (-0.2).sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = formattedDate,
                        fontSize = 13.sp,
                        color = TextSecond,
                        fontWeight = FontWeight.Medium
                    )

                    Box(
                        modifier = Modifier
                            .background(BorderMuted.copy(alpha = 0.6f), RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = brief.deadline?.let { "Frist: $it" } ?: "Keine Frist",
                            fontSize = 11.sp,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.3.sp
                        )
                    }
                }
            }
        }
    }
}

fun formatDateTime(rawString: String): Pair<String, String> {
    return try {
        val parsed = LocalDateTime.parse(rawString)
        val dateFormatter = DateTimeFormatter.ofPattern("dd. MMM yyyy", Locale.GERMAN)
        val timeFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.GERMAN)
        Pair(parsed.format(dateFormatter), parsed.format(timeFormatter) + " Uhr")
    } catch (_: Exception) {
        val cleanString = rawString.substringBefore(".")
        if (cleanString.contains("T")) {
            val parts = cleanString.split("T")
            val dateParts = parts[0].split("-")
            val formattedDate =
                if (dateParts.size == 3) "${dateParts[2]}.${dateParts[1]}.${dateParts[0]}" else parts[0]
            val formattedTime = parts[1].substringBeforeLast(":")
            Pair(formattedDate, "$formattedTime Uhr")
        } else {
            Pair(rawString, "--:--")
        }
    }
}

data class Brief(
    val id: Int,
    val titel: String,
    val rawDatum: String,
    val deadline: String?
)