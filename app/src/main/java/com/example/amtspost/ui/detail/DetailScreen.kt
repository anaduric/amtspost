package com.example.amtspost.ui.detail

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.amtspost.ui.components.BaseButton
import com.example.amtspost.ui.components.BaseDetailTitleBar
import com.example.amtspost.ui.components.BaseDialog
import com.example.amtspost.ui.components.BaseScreenBackground
import com.example.amtspost.ui.components.BaseSection
import com.example.amtspost.ui.components.BaseTextField
import com.example.amtspost.ui.theme.BorderMuted
import com.example.amtspost.ui.theme.NavyPrimary
import com.example.amtspost.ui.theme.TextMuted
import com.example.amtspost.ui.theme.TextPrimary
import com.example.amtspost.ui.theme.TextSecond

@Composable
fun DetailScreen(navController: NavController, letterId: Int, viewModel: DetailViewModel = viewModel()) {
    val letter by viewModel.letter.collectAsState()
    val analysis by viewModel.analysis.collectAsState()
    val deadlines by viewModel.deadlines.collectAsState()
    val todos by viewModel.todos.collectAsState()

    var showEditDialog by remember { mutableStateOf(false) }
    var editedTitle by remember { mutableStateOf("") }

    LaunchedEffect(letterId) { viewModel.loadLetter(letterId) }

    BaseScreenBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
        ) {
            BaseDetailTitleBar(
                title = letter?.title ?: "Brief",
                onBackClick = { navController.popBackStack() },
                onEditClick = {
                    editedTitle = letter?.title ?: ""
                    showEditDialog = true
                },
                onDeleteClick = { viewModel.deleteLetter { navController.popBackStack() } }
            )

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
                    BaseSection(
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
                    BaseSection(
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
                    BaseSection(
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

        if (showEditDialog) {
            BaseDialog(onDismissRequest = { showEditDialog = false }) {
                Text(
                    text = "Titel bearbeiten",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = TextPrimary
                )

                Spacer(Modifier.height(20.dp))

                BaseTextField(
                    value = editedTitle,
                    onValueChange = { editedTitle = it },
                    label = "Titel"
                )

                Spacer(Modifier.height(24.dp))

                BaseButton(text = "Speichern") {
                    if (editedTitle.isNotBlank()) {
                        viewModel.updateTitle(editedTitle)
                    }
                    showEditDialog = false
                }

                Spacer(Modifier.height(12.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showEditDialog = false },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Abbrechen",
                        color = TextMuted,
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}