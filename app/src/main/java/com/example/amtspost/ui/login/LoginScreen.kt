package com.example.amtspost.ui.login

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.amtspost.data.user.User
import com.example.amtspost.ui.Home

enum class AuthMode { LOGIN, REGISTER }
enum class Language(val label: String) { DE("Deutsch"), EN("English") }

@Composable
fun LoginScreen(navController: NavController, viewModel: LoginViewModel = viewModel()) {
    var authMode by remember { mutableStateOf(AuthMode.LOGIN) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var selectedLanguage by remember { mutableStateOf(Language.DE) }
    var error by remember { mutableStateOf<String?>(null) }
    val loginSuccess by viewModel.success.collectAsState()
    val loginError by viewModel.error.collectAsState()

    LaunchedEffect(loginSuccess) {
        if (loginSuccess) navController.navigate(Home)
    }

    LaunchedEffect(loginError) {
        if (loginError) error = "Falsche Zugangsdaten"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Amtspost",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (authMode == AuthMode.LOGIN) "Willkommen zurück" else "Konto erstellen",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(32.dp))

        AnimatedContent(
            targetState = authMode,
            transitionSpec = {
                if (targetState == AuthMode.REGISTER) {
                    slideInHorizontally { it } + fadeIn() togetherWith
                            slideOutHorizontally { -it } + fadeOut()
                } else {
                    slideInHorizontally { -it } + fadeIn() togetherWith
                            slideOutHorizontally { it } + fadeOut()
                }
            },
            label = "auth_animation"
        ) { mode ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("E-Mail") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Passwort") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                if (mode == AuthMode.REGISTER) {
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it },
                        label = { Text("Passwort bestätigen") },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Sprache / Language",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Language.entries.forEach { lang ->
                            FilterChip(
                                selected = selectedLanguage == lang,
                                onClick = { selectedLanguage = lang },
                                label = { Text(lang.label) }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                error?.let {
                    Text(text = it, color = Color.Red, style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Button(
                    onClick = {
                        if (mode == AuthMode.LOGIN) {
                            if (email.isBlank() || password.isBlank()) {
                                error = "Bitte alle Felder ausfüllen"
                            } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                                error = "Bitte eine gültige E-Mail eingeben"
                            } else {
                                viewModel.login(email, password)
                            }
                        } else {
                            if (password != confirmPassword) {
                                error = "Passwörter stimmen nicht überein"
                            } else if (email.isBlank() || password.isBlank()) {
                                error = "Bitte alle Felder ausfüllen"
                            } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                                error = "Bitte eine gültige E-Mail eingeben"
                            } else {
                                viewModel.register(
                                    User(
                                        email = email,
                                        password = password,
                                        language = selectedLanguage.name
                                    )
                                )
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (mode == AuthMode.LOGIN) "Anmelden" else "Registrieren")
                }

                Spacer(modifier = Modifier.height(12.dp))

                TextButton(onClick = {
                    error = null
                    authMode = if (mode == AuthMode.LOGIN) AuthMode.REGISTER else AuthMode.LOGIN
                }) {
                    Text(
                        if (mode == AuthMode.LOGIN)
                            "Noch kein Konto? Registrieren"
                        else
                            "Schon ein Konto? Anmelden"
                    )
                }
            }
        }
    }
}