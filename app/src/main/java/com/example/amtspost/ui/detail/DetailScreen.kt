package com.example.amtspost.ui.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Checkbox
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.amtspost.ui.theme.BorderLight
import com.example.amtspost.ui.theme.SubtleGray
import com.example.amtspost.ui.theme.TextPrimary
import com.example.amtspost.ui.theme.TextSecond

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(navController: NavController, letterId: Int, viewModel: DetailViewModel = viewModel()) {
    val letter by viewModel.letter.collectAsState()

    LaunchedEffect(letterId) {
        viewModel.loadLetter(letterId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        letter?.title ?: "Brief",
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Zurück")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.deleteLetter { navController.popBackStack() } }) {
                        Icon(Icons.Default.Delete, contentDescription = "Löschen")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { padding ->
        letter?.let { l ->
            val analysis by viewModel.analysis.collectAsState()
            val deadlines by viewModel.deadlines.collectAsState()
            val todos by viewModel.todos.collectAsState()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = l.date.toString(),
                    fontSize = 13.sp,
                    color = TextSecond
                )

                Spacer(Modifier.height(16.dp))

                analysis?.let { a ->
                    DetailSection(title = "Erklärung") {
                        Text(a.explanation, fontSize = 14.sp, color = TextSecond, lineHeight = 22.sp)
                    }
                }

                Spacer(Modifier.height(16.dp))

                if (deadlines.isNotEmpty()) {
                    DetailSection(title = "Fristen") {
                        deadlines.forEach { deadline ->
                            Text(
                                "• ${deadline.title}: ${deadline.dueDate}",
                                fontSize = 14.sp,
                                color = TextSecond,
                                lineHeight = 22.sp
                            )
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))

                if (todos.isNotEmpty()) {
                    DetailSection(title = "To-Dos") {
                        todos.forEach { todo ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(
                                    checked = todo.isCompleted,
                                    onCheckedChange = { checked ->
                                        viewModel.toggleTodo(todo, checked)
                                    }
                                )
                                Text(todo.task, fontSize = 14.sp, color = TextSecond)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DetailSection(title: String, content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, BorderLight, RoundedCornerShape(16.dp))
            .background(SubtleGray, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = TextPrimary
        )
        Spacer(Modifier.height(8.dp))
        content()
    }
}