package com.example.amtspost.ui.scan

import android.graphics.ImageDecoder
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FormatListNumbered
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.amtspost.ui.Analysis
import com.example.amtspost.ui.components.BaseButton
import com.example.amtspost.ui.components.BaseErrorBox
import com.example.amtspost.ui.components.BaseScreenBackground
import com.example.amtspost.ui.components.BaseTitleBar
import com.example.amtspost.ui.components.ChecklistRow
import com.example.amtspost.ui.components.ExplanationRow
import com.example.amtspost.ui.theme.BorderMuted
import com.example.amtspost.ui.theme.CardBg
import com.example.amtspost.ui.theme.NavyPrimary
import com.example.amtspost.ui.theme.SlateMedium
import com.example.amtspost.ui.theme.TextMuted
import com.example.amtspost.ui.theme.TextPrimary

@Composable
fun ScanScreen(navController: NavController, viewModel: ScanViewModel = viewModel()) {
    val context = LocalContext.current
    val selectedBitmap by viewModel.selectedBitmap.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val result by viewModel.result.collectAsState()
    val error by viewModel.error.collectAsState()

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            val bitmap = ImageDecoder.decodeBitmap(
                ImageDecoder.createSource(context.contentResolver, it)
            ) { decoder, _, _ ->
                decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
            }
            viewModel.onImageSelected(bitmap)
        }
    }

    LaunchedEffect(result) {
        if (result != null) {
            navController.navigate(Analysis)
            viewModel.clearResult()
        }
    }

    BaseScreenBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
        ) {
            BaseTitleBar(
                title = "Brief scannen",
                onBackClick = { navController.popBackStack() }
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                if (selectedBitmap == null) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(
                                elevation = 32.dp,
                                shape = RoundedCornerShape(24.dp),
                                spotColor = TextPrimary.copy(alpha = 0.06f)
                            ),
                        shape = RoundedCornerShape(24.dp),
                        color = CardBg.copy(alpha = 0.9f)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text(
                                text = "So funktioniert Amtspost",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = TextPrimary
                            )
                            Spacer(Modifier.height(14.dp))

                            ExplanationRow(
                                icon = Icons.Default.Description,
                                text = "Fotografiere einen österreichischen Behördenbrief."
                            )
                            Spacer(Modifier.height(12.dp))
                            ExplanationRow(
                                icon = Icons.Default.AutoAwesome,
                                text = "Unsere KI übersetzt das Amtsdeutsch in einfache Sprache."
                            )
                            Spacer(Modifier.height(12.dp))
                            ExplanationRow(
                                icon = Icons.Default.FormatListNumbered,
                                text = "Du erhältst sofort eine Erklärung, Fristen und To-Dos."
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(260.dp)
                            .shadow(
                                elevation = 52.dp,
                                shape = RoundedCornerShape(28.dp),
                                spotColor = TextPrimary.copy(alpha = 0.12f),
                                ambientColor = Color(0xFF3366FF).copy(alpha = 0.04f)
                            )
                            .clip(RoundedCornerShape(28.dp))
                            .clickable { launcher.launch("image/*") },
                        shape = RoundedCornerShape(28.dp),
                        color = CardBg
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(24.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(64.dp)
                                        .background(NavyPrimary.copy(alpha = 0.08f), RoundedCornerShape(18.dp))
                                        .border(1.dp, NavyPrimary.copy(alpha = 0.12f), RoundedCornerShape(18.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Default.AddPhotoAlternate,
                                        contentDescription = null,
                                        tint = NavyPrimary,
                                        modifier = Modifier.size(30.dp)
                                    )
                                }
                                Spacer(Modifier.height(16.dp))
                                Text(
                                    text = "Dokument hochladen",
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = "Tippe hier, um ein Foto oder Dokument auszuwählen",
                                    color = TextMuted,
                                    fontSize = 13.sp,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(horizontal = 16.dp)
                                )
                            }
                        }
                    }
                } else {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(0.707f)
                            .shadow(
                                elevation = 52.dp,
                                shape = RoundedCornerShape(28.dp),
                                spotColor = TextPrimary.copy(alpha = 0.12f),
                                ambientColor = Color(0xFF3366FF).copy(alpha = 0.04f)
                            ),
                        shape = RoundedCornerShape(28.dp),
                        color = CardBg
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            Image(
                                bitmap = selectedBitmap!!.asImageBitmap(),
                                contentDescription = "Ausgewähltes Bild",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(28.dp)),
                                contentScale = ContentScale.Crop
                            )

                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(16.dp)
                                    .shadow(4.dp, RoundedCornerShape(12.dp), spotColor = TextPrimary.copy(alpha = 0.1f))
                                    .background(CardBg.copy(alpha = 0.95f), RoundedCornerShape(12.dp))
                                    .border(1.dp, BorderMuted, RoundedCornerShape(12.dp))
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable(
                                        interactionSource = remember { MutableInteractionSource() },
                                        indication = ripple(bounded = true, color = TextPrimary.copy(alpha = 0.1f))
                                    ) { launcher.launch("image/*") }
                                    .padding(horizontal = 16.dp, vertical = 10.dp)
                            ) {
                                Text(
                                    text = "Bild ändern",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                            }
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(
                                elevation = 32.dp,
                                shape = RoundedCornerShape(24.dp),
                                spotColor = TextPrimary.copy(alpha = 0.06f)
                            ),
                        shape = RoundedCornerShape(24.dp),
                        color = CardBg.copy(alpha = 0.9f)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(Color(0xFFE7F8EF), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = Color(0xFF1A8F54),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                Spacer(Modifier.width(12.dp))
                                Text(
                                    text = "Bereit zur Analyse",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = TextPrimary
                                )
                            }

                            Spacer(Modifier.height(14.dp))

                            ChecklistRow(text = "Brief vollständig im Bild sichtbar")
                            Spacer(Modifier.height(8.dp))
                            ChecklistRow(text = "Text gut lesbar, nicht verschwommen")
                            Spacer(Modifier.height(8.dp))
                            ChecklistRow(text = "Ausreichend Licht für klare Erkennung")
                        }
                    }
                }

                error?.let {
                    BaseErrorBox(it)
                }
            }

            if (selectedBitmap != null) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 24.dp, end = 24.dp, bottom = 20.dp)
                ) {
                    if (isLoading) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(24.dp, RoundedCornerShape(20.dp), spotColor = SlateMedium.copy(alpha = 0.15f)),
                            shape = RoundedCornerShape(20.dp),
                            color = CardBg
                        ) {
                            Row(
                                modifier = Modifier.padding(18.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CircularProgressIndicator(
                                    color = NavyPrimary,
                                    modifier = Modifier.size(20.dp),
                                    strokeWidth = 2.5.dp
                                )
                                Spacer(Modifier.width(14.dp))
                                Text(
                                    text = "KI analysiert Dokument...",
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                            }
                        }
                    } else {
                        BaseButton(text = "Brief analysieren") { viewModel.analyzeBrief() }
                    }
                }
            }
        }
    }
}