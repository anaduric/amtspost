package com.example.amtspost.ui.analysis

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.amtspost.data.Repository
import com.example.amtspost.data.openai.AnalysisResult
import com.example.amtspost.ui.Home
import com.example.amtspost.ui.components.BaseButton
import com.example.amtspost.ui.theme.BorderLight
import com.example.amtspost.ui.theme.SubtleGray
import com.example.amtspost.ui.theme.TextPrimary
import com.example.amtspost.ui.theme.TextSecond

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalysisScreen(navController: NavController) {
    val scope = rememberCoroutineScope()

    val rawResult = AnalysisResult.result ?: "Kein Ergebnis gefunden."

    val erklarung = extractSection(rawResult, "1.")
    val fristen = extractSection(rawResult, "2.")
    val todos = extractSection(rawResult, "3.")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Analyse",
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Zurück")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            AnalysisSection(
                emoji = "📄",
                title = "Erklärung",
                content = erklarung
            )

            Spacer(Modifier.height(16.dp))

            AnalysisSection(
                emoji = "⚠️",
                title = "Fristen",
                content = fristen
            )

            Spacer(Modifier.height(16.dp))

            AnalysisSection(
                emoji = "✅",
                title = "To-Dos",
                content = todos
            )

            Spacer(Modifier.height(32.dp))

            BaseButton(text = "Brief speichern") {
                Repository.query {
                    Repository.saveLetter(
                        title = "Amtsschreiben vom ${java.time.LocalDate.now()}",
                        explanation = erklarung,
                        deadlines = fristen.lines().filter { it.isNotBlank() },
                        todos = todos.lines().filter { it.isNotBlank() }
                    )
                }
                navController.navigate(Home) {
                    popUpTo(Home) {
                        inclusive = true
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
fun AnalysisSection(emoji: String, title: String, content: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, BorderLight, RoundedCornerShape(16.dp))
            .background(SubtleGray, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Text(
            text = "$emoji $title",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = TextPrimary
        )
        Spacer(Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(BorderLight)
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = content,
            fontSize = 14.sp,
            color = TextSecond,
            lineHeight = 22.sp
        )
    }
}

private fun extractSection(text: String, marker: String): String {
    val lines = text.lines()
    val startIndex = lines.indexOfFirst { it.trimStart().startsWith(marker) }
    if (startIndex == -1) return text

    val result = StringBuilder()
    for (i in startIndex until lines.size) {
        val line = lines[i]
        if (i != startIndex && (line.trimStart().startsWith("1.") ||
                    line.trimStart().startsWith("2.") ||
                    line.trimStart().startsWith("3."))) break
        result.appendLine(line)
    }
    return result.toString().trim()
}