package com.example.amtspost.ui.start

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.amtspost.R
import com.example.amtspost.ui.Login
import com.example.amtspost.ui.components.BaseBadge
import com.example.amtspost.ui.components.BaseButton
import com.example.amtspost.ui.components.BaseDivider
import com.example.amtspost.ui.components.BaseScreenBackground
import com.example.amtspost.ui.components.BaseTitle
import com.example.amtspost.ui.theme.TextSecond

@Composable
fun StartScreen(navController: NavController) {
    BaseScreenBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .systemBarsPadding()
                .padding(vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.weight(1f))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    BaseDivider()
                    Spacer(Modifier.width(12.dp))
                    BaseBadge(text = "ÖSTERREICH")
                    Spacer(Modifier.width(12.dp))
                    BaseDivider()
                }

                Spacer(Modifier.height(50.dp))

                Image(
                    painter = painterResource(id = R.drawable.ic_login),
                    contentDescription = "Amtspost Logo",
                    modifier = Modifier.size(400.dp)
                )

                Spacer(Modifier.height(50.dp))

                BaseTitle()

                Spacer(Modifier.height(10.dp))

                Text(
                    text = "Behördenbriefe einfach verstehen, mit KI erklärt.",
                    color = TextSecond,
                    fontSize = 15.sp,
                    fontStyle = FontStyle.Italic,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(Modifier.weight(0.3f))

            BaseButton(text = "Start") {
                navController.navigate(Login)
            }
        }
    }
}