package com.example.amtspost.ui.login

import android.util.Patterns
import androidx.compose.animation.*
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.amtspost.R
import com.example.amtspost.data.remote.User
import com.example.amtspost.ui.Home
import com.example.amtspost.ui.components.BaseButton
import com.example.amtspost.ui.components.BaseDivider
import com.example.amtspost.ui.components.BaseErrorBox
import com.example.amtspost.ui.components.BaseLanguageSelector
import com.example.amtspost.ui.components.BaseTextButton
import com.example.amtspost.ui.components.BaseTextField
import com.example.amtspost.ui.components.BaseTitle
import com.example.amtspost.ui.theme.NavyPrimary
import com.example.amtspost.ui.theme.GlowSky
import com.example.amtspost.ui.theme.GlowSlateMedium
import com.example.amtspost.ui.theme.GlowSlateLight
import com.example.amtspost.ui.theme.BorderMuted
import com.example.amtspost.ui.theme.CardBg
import com.example.amtspost.ui.theme.GradientStart
import com.example.amtspost.ui.theme.GradientCenter
import com.example.amtspost.ui.theme.GradientEnd
import com.example.amtspost.ui.theme.TextMuted
import com.example.amtspost.ui.theme.TextPrimary
import com.example.amtspost.ui.theme.TextSecond

enum class AuthMode { LOGIN, REGISTER }
enum class Language(val label: String, val flag: String) {
    DE("Deutsch", "🇦🇹"),
    EN("English", "🇬🇧"),
    SR("Srpski", "🇷🇸")
}

@Composable
fun LoginScreen(navController: NavController, viewModel: LoginViewModel = viewModel()) {
    var authMode by remember { mutableStateOf(AuthMode.LOGIN) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var selectedLanguage by remember { mutableStateOf(Language.DE) }
    var error by remember { mutableStateOf<String?>(null) }

    val loginSuccess by viewModel.success.collectAsState()
    val loginError by viewModel.error.collectAsState()

    LaunchedEffect(loginSuccess) { if (loginSuccess) navController.navigate(Home) }
    LaunchedEffect(loginError) { if (loginError) error = "Falsche Zugangsdaten" }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(GradientStart, GradientCenter, GradientEnd),
                    start = Offset(0f, 0f),
                    end = Offset(1200f, 2200f)
                )
            )
    ) {
        Box(
            modifier = Modifier
                .size(380.dp)
                .offset((-90).dp, (-70).dp)
                .blur(100.dp)
        ) {
            Box(
                Modifier
                    .fillMaxSize()
                    .background(GlowSky.copy(alpha = 0.55f), CircleShape)
            )
        }
        Box(
            modifier = Modifier
                .size(280.dp)
                .align(Alignment.TopEnd)
                .offset(70.dp, 110.dp)
                .blur(85.dp)
        ) {
            Box(
                Modifier
                    .fillMaxSize()
                    .background(GlowSlateLight.copy(alpha = 0.5f), CircleShape)
            )
        }
        Box(
            modifier = Modifier
                .size(240.dp)
                .align(Alignment.BottomEnd)
                .offset(60.dp, 80.dp)
                .blur(75.dp)
        ) {
            Box(
                Modifier
                    .fillMaxSize()
                    .background(GlowSlateMedium.copy(alpha = 0.45f), CircleShape)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .systemBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(64.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                BaseDivider()
                Spacer(Modifier.width(12.dp))
                Box(
                    modifier = Modifier
                        .background(NavyPrimary, RoundedCornerShape(100.dp))
                        .border(1.dp, NavyPrimary.copy(alpha = 0.3f), RoundedCornerShape(100.dp))
                        .padding(horizontal = 14.dp, vertical = 5.dp)
                ) {
                    Text(
                        "ÖSTERREICH",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        letterSpacing = 2.sp
                    )
                }
                Spacer(Modifier.width(12.dp))
                BaseDivider()
            }

            Spacer(Modifier.height(24.dp))

            Image(
                painter = painterResource(id = R.drawable.amtspost),
                contentDescription = "Amtspost Logo",
                modifier = Modifier.size(96.dp)
            )

            Spacer(Modifier.height(22.dp))

            BaseTitle()

            Spacer(Modifier.height(6.dp))

            AnimatedContent(
                targetState = authMode,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "subtitle"
            ) { mode ->
                Text(
                    text = if (mode == AuthMode.LOGIN) "Willkommen zurück" else "Neues Konto erstellen",
                    color = TextSecond,
                    fontSize = 16.sp,
                    letterSpacing = (-0.2).sp
                )
            }

            Spacer(Modifier.height(36.dp))

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 52.dp,
                        shape = RoundedCornerShape(28.dp),
                        spotColor = TextPrimary.copy(alpha = 0.13f),
                        ambientColor = Color(0xFF3366FF).copy(alpha = 0.05f)
                    )
                    .animateContentSize(animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy)),
                shape = RoundedCornerShape(28.dp),
                color = CardBg
            ) {
                Column(
                    modifier = Modifier.padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AnimatedContent(
                        targetState = authMode,
                        transitionSpec = {
                            (fadeIn() + slideInHorizontally { it / 5 })
                                .togetherWith(fadeOut() + slideOutHorizontally { -it / 5 })
                        },
                        label = "auth_form"
                    ) { mode ->
                        Column {
                            BaseTextField(
                                value = email,
                                onValueChange = { email = it },
                                label = "E-Mail Adresse"
                            )
                            Spacer(Modifier.height(16.dp))
                            BaseTextField(
                                value = password,
                                onValueChange = { password = it },
                                label = "Passwort",
                                isPassword = true
                            )
                            if (mode == AuthMode.REGISTER) {
                                Spacer(Modifier.height(24.dp))
                                BaseLanguageSelector(selectedLanguage) { selectedLanguage = it }
                            }
                        }
                    }

                    if (error != null) {
                        Spacer(Modifier.height(20.dp))
                        BaseErrorBox(error!!)
                    }

                    Spacer(Modifier.height(28.dp))

                    BaseButton(
                        text = if (authMode == AuthMode.LOGIN) "Anmelden" else "Registrieren",
                        onClick = {
                            if (authMode == AuthMode.LOGIN) {
                                if (email.isBlank() || password.isBlank()) {
                                    error = "Bitte alle Felder ausfüllen"
                                } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                                    error = "Bitte eine gültige E-Mail eingeben"
                                } else {
                                    viewModel.login(email, password)
                                }
                            } else {
                                if (email.isBlank() || password.isBlank()) {
                                    error = "Bitte alle Felder ausfüllen"
                                } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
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
                        }
                    )

                    Spacer(Modifier.height(24.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            Modifier
                                .weight(1f)
                                .height(1.dp)
                                .background(BorderMuted)
                        )
                        Text("  oder  ", color = TextMuted, fontSize = 12.sp)
                        Box(
                            Modifier
                                .weight(1f)
                                .height(1.dp)
                                .background(BorderMuted)
                        )
                    }

                    Spacer(Modifier.height(16.dp))

                    BaseTextButton(
                        text = if (authMode == AuthMode.LOGIN) "Neu hier?  Konto erstellen →" else "Bereits dabei?  Anmelden →",
                        onClick = {
                            error = null
                            authMode =
                                if (authMode == AuthMode.LOGIN) AuthMode.REGISTER else AuthMode.LOGIN
                        }
                    )
                }
            }

            Spacer(Modifier.height(32.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier
                        .size(5.dp)
                        .background(NavyPrimary.copy(alpha = 0.35f), CircleShape)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    "256-bit Ende-zu-Ende verschlüsselt",
                    color = TextMuted,
                    fontSize = 12.sp,
                    letterSpacing = 0.2.sp
                )
                Spacer(Modifier.width(8.dp))
                Box(
                    Modifier
                        .size(5.dp)
                        .background(NavyPrimary.copy(alpha = 0.35f), CircleShape)
                )
            }

            Spacer(Modifier.height(40.dp))
        }
    }
}