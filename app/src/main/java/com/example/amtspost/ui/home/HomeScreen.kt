package com.example.amtspost.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.amtspost.ui.Detail
import com.example.amtspost.ui.Scan
import com.example.amtspost.ui.Settings

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: HomeViewModel) {
    val letters by viewModel.letters.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Amtspost") },
                actions = {
                    IconButton(onClick = { navController.navigate(Settings) }) {
                        Icon(Icons.Default.Settings, contentDescription = "Einstellungen")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(Scan) }) {
                Icon(Icons.Default.Add, contentDescription = "Brief scannen")
            }
        }
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            items(letters) { letter ->
                BriefCard(
                    brief = Brief(letter.id.value, letter.title, letter.date.toString(), null),
                    onClick = { navController.navigate(Detail(letter.id.value)) }
                )
            }
        }
    }
}

@Composable
fun BriefCard(brief: Brief, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.AutoMirrored.Filled.List,
                contentDescription = null,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(brief.titel, style = MaterialTheme.typography.titleMedium)
                Text(brief.datum, style = MaterialTheme.typography.bodySmall)
                brief.deadline?.let {
                    Text(
                        "⚠️ Deadline: $it",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Red
                    )
                }
            }
        }
    }
}

data class Brief(
    val id: Int,
    val titel: String,
    val datum: String,
    val deadline: String?
)