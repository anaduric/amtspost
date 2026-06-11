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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.amtspost.ui.Home
import com.example.amtspost.ui.components.BaseButton
import com.example.amtspost.ui.theme.BorderLight
import com.example.amtspost.ui.theme.SubtleGray
import com.example.amtspost.ui.theme.TextPrimary
import com.example.amtspost.ui.theme.TextSecond

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalysisScreen(navController: NavController, viewModel: AnalysisViewModel) {
    val saved by viewModel.saved.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(saved) {
        if (saved) navController.navigate(Home) { popUpTo(Home) { inclusive = true } }
    }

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
                content = viewModel.erklarung
            )

            Spacer(Modifier.height(16.dp))

            AnalysisSection(
                emoji = "⚠️",
                title = "Fristen",
                content = viewModel.fristen
            )

            Spacer(Modifier.height(16.dp))

            AnalysisSection(
                emoji = "✅",
                title = "To-Dos",
                content = viewModel.todos
            )

            Spacer(Modifier.height(32.dp))

            BaseButton(text = "Brief speichern") {
                viewModel.saveLetter()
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