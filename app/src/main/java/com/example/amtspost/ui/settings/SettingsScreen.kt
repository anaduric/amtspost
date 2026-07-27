package com.example.amtspost.ui.settings

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.amtspost.R
import com.example.amtspost.ui.Login
import com.example.amtspost.ui.components.BaseButton
import com.example.amtspost.ui.components.BaseErrorBox
import com.example.amtspost.ui.components.BaseLanguageSelector
import com.example.amtspost.ui.components.BaseTextField
import com.example.amtspost.ui.components.BaseScreenBackground
import com.example.amtspost.ui.login.Language
import com.example.amtspost.ui.theme.*
import androidx.compose.material3.ripple

@Composable
fun SettingsScreen(navController: NavController, viewModel: SettingsViewModel = viewModel()) {
    val currentLanguage by viewModel.currentLanguage.collectAsState()
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    val passwordSaved by viewModel.passwordSaved.collectAsState()
    val passwordError by viewModel.passwordError.collectAsState()

    LaunchedEffect(passwordSaved) {
        if (passwordSaved) {
            newPassword = ""
            confirmPassword = ""
        }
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
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .shadow(8.dp, CircleShape, spotColor = TextPrimary.copy(alpha = 0.1f))
                        .background(CardBg.copy(alpha = 0.8f), CircleShape)
                        .border(1.dp, BorderMuted, CircleShape)
                        .clip(CircleShape)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = ripple(bounded = true, color = TextPrimary.copy(alpha = 0.1f))
                        ) { navController.popBackStack() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Zurück",
                        tint = TextPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(Modifier.width(16.dp))

                Text(
                    text = "Einstellungen",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    letterSpacing = (-0.5).sp,
                    modifier = Modifier.weight(1f)
                )

                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .shadow(8.dp, CircleShape, spotColor = TextPrimary.copy(alpha = 0.1f))
                        .background(CardBg.copy(alpha = 0.8f), CircleShape)
                        .border(1.dp, BorderMuted, CircleShape)
                        .clip(CircleShape)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = ripple(bounded = true, color = TextPrimary.copy(alpha = 0.1f))
                        ) {
                            viewModel.logout { navController.navigate(Login) { popUpTo(0) } }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                        contentDescription = "Abmelden",
                        tint = TextPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(16.dp))

                Image(
                    painter = painterResource(id = R.drawable.ic_settings),
                    contentDescription = "Android Illustration",
                    modifier = Modifier.size(140.dp)
                )

                Spacer(Modifier.height(28.dp))

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 52.dp,
                            shape = RoundedCornerShape(28.dp),
                            spotColor = TextPrimary.copy(alpha = 0.13f),
                            ambientColor = Color(0xFF3366FF).copy(alpha = 0.05f)
                        ),
                    shape = RoundedCornerShape(28.dp),
                    color = CardBg
                ) {
                    Column(modifier = Modifier.padding(28.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .background(NavyPrimary.copy(alpha = 0.1f), RoundedCornerShape(14.dp))
                                    .border(1.dp, NavyPrimary.copy(alpha = 0.15f), RoundedCornerShape(14.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Language,
                                    contentDescription = null,
                                    tint = NavyPrimary,
                                    modifier = Modifier.size(24.dp)
                                )
                            }

                            Spacer(Modifier.width(16.dp))

                            Column {
                                Text("App Sprache", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = TextPrimary)
                                Text("KI-Antworten werden angepasst", fontSize = 13.sp, color = TextMuted)
                            }
                        }

                        Spacer(Modifier.height(24.dp))

                        BaseLanguageSelector(
                            selected = Language.entries.firstOrNull { it.name == currentLanguage } ?: Language.DE,
                            onSelect = { viewModel.updateLanguage(it.name) }
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 52.dp,
                            shape = RoundedCornerShape(28.dp),
                            spotColor = TextPrimary.copy(alpha = 0.13f),
                            ambientColor = Color(0xFF3366FF).copy(alpha = 0.05f)
                        ),
                    shape = RoundedCornerShape(28.dp),
                    color = CardBg
                ) {
                    Column(modifier = Modifier.padding(28.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .background(NavyPrimary.copy(alpha = 0.1f), RoundedCornerShape(14.dp))
                                    .border(1.dp, NavyPrimary.copy(alpha = 0.15f), RoundedCornerShape(14.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = null,
                                    tint = NavyPrimary,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(Modifier.width(16.dp))
                            Column {
                                Text("Passwort ändern", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = TextPrimary)
                                Text("Neues Passwort festlegen", fontSize = 13.sp, color = TextMuted)
                            }
                        }

                        Spacer(Modifier.height(24.dp))

                        BaseTextField(value = newPassword, onValueChange = { newPassword = it }, label = "Neues Passwort", isPassword = true)
                        Spacer(Modifier.height(12.dp))
                        BaseTextField(value = confirmPassword, onValueChange = { confirmPassword = it }, label = "Passwort bestätigen", isPassword = true)

                        passwordError?.let {
                            Spacer(Modifier.height(8.dp))
                            BaseErrorBox(it)
                        }

                        if (passwordSaved) {
                            Spacer(Modifier.height(8.dp))
                            Text("Passwort erfolgreich geändert", color = Color(0xFF22C55E), fontSize = 13.sp)
                        }

                        Spacer(Modifier.height(20.dp))
                        BaseButton(text = "Passwort speichern") {
                            viewModel.updatePassword(newPassword, confirmPassword)
                        }
                    }
                }

                Spacer(Modifier.height(32.dp))

                Text(
                    "Version 1.0.0",
                    color = TextMuted.copy(alpha = 0.6f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(Modifier.height(40.dp))
            }
        }
    }
}