package com.example.amtspost.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.amtspost.ui.Home

const val TEST_USER = "codersbay"
const val TEST_PASS = "codersbay"

@Composable
fun LoginScreen(navController: NavController) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Login",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            TextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Benutzername") }
            )

            TextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Passwort") }
            )

            Button(onClick = {
                if (username == TEST_USER && password == TEST_PASS) {
                    navController.navigate(Home)
                } else {
                    error = true
                }
            }) {
                Text("Anmelden")
            }

            if (error) {
                Text(
                    text = "Falsche Zugangsdaten",
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}