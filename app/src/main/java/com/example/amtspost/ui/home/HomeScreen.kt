package com.example.amtspost.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.amtspost.ui.Detail
import com.example.amtspost.ui.Scan
import com.example.amtspost.ui.Settings
import com.example.amtspost.ui.components.BaseButton
import com.example.amtspost.ui.components.BaseDashboardCard
import com.example.amtspost.ui.components.BaseLetterRow
import com.example.amtspost.ui.components.BaseTitle
import com.example.amtspost.ui.components.BaseScreenBackground // Neu importiert
import com.example.amtspost.ui.theme.NavyPrimary
import com.example.amtspost.ui.theme.TextMuted
import com.example.amtspost.ui.theme.TextPrimary
import com.example.amtspost.ui.theme.TextSecond
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeFormatterBuilder
import java.util.Locale

data class Brief(
    val id: Int,
    val titel: String,
    val rawDatum: String,
    val deadline: String?
)

private val INPUT_FORMATTER = DateTimeFormatterBuilder()
    .append(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
    .optionalStart()
    .appendOffsetId()
    .toFormatter(Locale.GERMAN)

private val OUTPUT_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd. MMM yyyy", Locale.GERMAN)
private val OUTPUT_TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm 'Uhr'", Locale.GERMAN)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: HomeViewModel) {
    val letters by viewModel.letters.collectAsState()
    val deadlines by viewModel.deadlines.collectAsState()
    val openTodosCount by viewModel.openTodosCount.collectAsState()
    val nearestDeadline by viewModel.nearestDeadline.collectAsState()

    val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current
    LaunchedEffect(lifecycleOwner) {
        viewModel.loadLetters()
    }

    BaseScreenBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, top = 20.dp, end = 24.dp, bottom = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                BaseTitle()

                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .shadow(6.dp, CircleShape, spotColor = TextPrimary.copy(alpha = 0.08f))
                        .background(Color.White, CircleShape)
                        .clip(CircleShape)
                        .clickable { navController.navigate(Settings) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Settings,
                        contentDescription = "Einstellungen",
                        tint = NavyPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Text(
                text = "Schön, dass du da bist.",
                fontSize = 16.sp,
                color = TextSecond,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(start = 24.dp, end = 24.dp, bottom = 24.dp)
            )

            BaseDashboardCard(
                openTodosCount = openTodosCount,
                nearestDeadline = nearestDeadline
            )

            Spacer(Modifier.height(32.dp))

            Text(
                text = "Deine Postdokumente",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp)
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                if (letters.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 80.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Keine Post im Kasten",
                                color = TextMuted,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                } else {
                    items(letters) { letter ->
                        BaseLetterRow(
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
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                BaseButton(text = "Brief scannen") {
                    navController.navigate(Scan)
                }
            }
        }
    }
}

fun formatDateTime(rawString: String): Pair<String, String> {
    return try {
        val parsed = LocalDateTime.parse(rawString, INPUT_FORMATTER)

        Pair(
            OUTPUT_DATE_FORMATTER.format(parsed),
            OUTPUT_TIME_FORMATTER.format(parsed)
        )
    } catch (_: Exception) {
        Pair(rawString, "--:--")
    }
}