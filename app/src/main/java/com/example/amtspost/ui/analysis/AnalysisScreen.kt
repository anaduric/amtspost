package com.example.amtspost.ui.analysis

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.amtspost.ui.Home
import com.example.amtspost.ui.components.BaseSection
import com.example.amtspost.ui.components.BaseButton
import com.example.amtspost.ui.components.BaseScreenBackground
import com.example.amtspost.ui.components.BaseTitleBar
import com.example.amtspost.ui.theme.NavyPrimary
import com.example.amtspost.ui.theme.TextSecond

@Composable
fun AnalysisScreen(navController: NavController, viewModel: AnalysisViewModel) {
    val saved by viewModel.saved.collectAsState()

    LaunchedEffect(saved) {
        if (saved) {
            navController.navigate(Home) {
                popUpTo(Home) { inclusive = true }
            }
        }
    }

    BaseScreenBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
        ) {
            BaseTitleBar(
                title = "Analyse",
                onBackClick = { navController.popBackStack() }
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Spacer(Modifier.height(4.dp))

                BaseSection(
                    icon = Icons.Default.Description,
                    iconColor = NavyPrimary,
                    title = "Erklärung"
                ) {
                    Text(
                        text = viewModel.erklarung,
                        fontSize = 14.sp,
                        color = TextSecond,
                        lineHeight = 22.sp
                    )
                }

                BaseSection(
                    icon = Icons.Default.WarningAmber,
                    iconColor = Color(0xFFE65100),
                    title = "Fristen"
                ) {
                    Text(
                        text = viewModel.fristen,
                        fontSize = 14.sp,
                        color = TextSecond,
                        lineHeight = 22.sp
                    )
                }

                BaseSection(
                    icon = Icons.Default.TaskAlt,
                    iconColor = Color(0xFF2E7D32),
                    title = "To-Dos"
                ) {
                    Text(
                        text = viewModel.todos,
                        fontSize = 14.sp,
                        color = TextSecond,
                        lineHeight = 22.sp
                    )
                }

                Spacer(Modifier.height(12.dp))

                BaseButton(text = "Brief speichern") {
                    viewModel.saveLetter()
                }

                Spacer(Modifier.height(32.dp))
            }
        }
    }
}