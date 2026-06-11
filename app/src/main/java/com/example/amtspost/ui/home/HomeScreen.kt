package com.example.amtspost.ui.home

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.example.amtspost.ui.theme.Accent
import com.example.amtspost.ui.theme.BlobBlue
import com.example.amtspost.ui.theme.BlobMint
import com.example.amtspost.ui.theme.BorderLight
import com.example.amtspost.ui.theme.CardBg
import com.example.amtspost.ui.theme.PageBg1
import com.example.amtspost.ui.theme.PageBg2
import com.example.amtspost.ui.theme.PageBg3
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

    val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current
    LaunchedEffect(lifecycleOwner) {
        viewModel.loadLetters()
    }

    Box(modifier = Modifier.fillMaxSize()) {

        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(
                brush = Brush.linearGradient(
                    colors = listOf(PageBg1, PageBg2, PageBg3),
                    start = Offset(0f, 0f),
                    end = Offset(size.width, size.height)
                )
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(BlobBlue.copy(alpha = 0.45f), Color.Transparent),
                    center = Offset(0f, 0f),
                    radius = size.width * 0.8f
                ),
                center = Offset(0f, 0f),
                radius = size.width * 0.8f
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(BlobMint.copy(alpha = 0.35f), Color.Transparent),
                    center = Offset(size.width, size.height),
                    radius = size.width * 0.7f
                ),
                center = Offset(size.width, size.height),
                radius = size.width * 0.7f
            )
        }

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
                        withStyle(
                            style = SpanStyle(
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        ) {
                            append("Amts")
                        }
                        withStyle(
                            style = SpanStyle(
                                color = Accent,
                                fontWeight = FontWeight.Medium
                            )
                        ) {
                            append("post")
                        }
                    },
                    fontSize = 28.sp,
                    letterSpacing = (-0.5).sp
                )

                IconButton(
                    onClick = { navController.navigate(Settings) },
                    modifier = Modifier
                        .background(CardBg.copy(alpha = 0.7f), CircleShape)
                        .border(1.dp, BorderLight, CircleShape)
                ) {
                    Icon(
                        Icons.Default.Settings,
                        contentDescription = "Einstellungen",
                        tint = TextSecond
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 100.dp, top = 8.dp)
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
                                fontSize = 16.sp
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
                                deadline = null
                            ),
                            onClick = { navController.navigate(Detail(letter.id.value)) }
                        )
                    }
                }
            }
        }
        
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 24.dp, end = 24.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .shadow(
                        elevation = 20.dp,
                        shape = CircleShape,
                        spotColor = Accent.copy(alpha = 0.4f),
                        ambientColor = Accent.copy(alpha = 0.1f)
                    )
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(Accent, Color(0xFF2563EB))
                        ),
                        shape = CircleShape
                    )
                    .clickable { navController.navigate(Scan) },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Brief scannen",
                    tint = Color.White,
                    modifier = Modifier.size(26.dp)
                )
            }
        }
    }
}

@Composable
fun BriefCard(brief: Brief, onClick: () -> Unit) {
    val (formattedDate, formattedTime) = formatDateTime(brief.rawDatum)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp)
            .shadow(
                elevation = 32.dp,
                shape = RoundedCornerShape(24.dp),
                spotColor = TextPrimary.copy(alpha = 0.06f),
                ambientColor = Color(0xFF3366FF).copy(alpha = 0.02f)
            )
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        color = CardBg.copy(alpha = 0.9f)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(Accent.copy(alpha = 0.08f), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.List,
                    contentDescription = null,
                    tint = Accent,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = brief.titel,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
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
                            .background(BorderLight.copy(alpha = 0.6f), RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = formattedTime,
                            fontSize = 11.sp,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.3.sp
                        )
                    }
                }

                brief.deadline?.let {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "⚠️ Deadline: $it",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFFEF4444)
                    )
                }
            }
        }
    }
}

fun formatDateTime(rawString: String): Pair<String, String> {
    return try {
        val parsed = LocalDateTime.parse(rawString)
        val dateFormater = DateTimeFormatter.ofPattern("dd. MMM yyyy", Locale.GERMAN)
        val timeFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.GERMAN)
        Pair(parsed.format(dateFormater), parsed.format(timeFormatter) + " Uhr")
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