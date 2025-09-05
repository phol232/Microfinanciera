package com.example.microfinanciera.features.splash.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.microfinanciera.R
import com.example.microfinanciera.theme.AlmostBlack
import com.example.microfinanciera.theme.Lime
import com.example.microfinanciera.theme.MicrofinTheme
import com.example.microfinanciera.theme.PureWhite

@Composable
fun SplashScreen(
    onTimeout: () -> Unit,
    durationMs: Long = 2000L,
    showProgress: Boolean = true
) {

    var start by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (start) 1f else 0.9f,
        animationSpec = tween(700, easing = FastOutSlowInEasing),
        label = "logo-scale"
    )

    val progress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        start = true
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMs.toInt(), easing = FastOutSlowInEasing)
        )
        onTimeout()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Lime)
            .statusBarsPadding(), // evita la muesca
    ) {
        // CONTENIDO CENTRADO
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Image(
                    painter = painterResource(id = R.drawable.logo_confianza),
                    contentDescription = "Logo Confianza",
                    modifier = Modifier.size(120.dp)
                )


                Spacer(Modifier.height(28.dp))

                Text(
                    text = "CONFIANZA",
                    color = AlmostBlack,
                    fontSize = 44.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp
                )

                Text(
                    text = "Microfinanciera",
                    color = AlmostBlack.copy(alpha = 0.9f),
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(Modifier.height(10.dp))

                Text(
                    text = "Impulsando tu crecimiento",
                    color = AlmostBlack.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            }

            if (showProgress) {
                LinearProgressIndicator(
                    progress = progress.value,
                    color = AlmostBlack,
                    trackColor = AlmostBlack.copy(alpha = 0.25f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(RoundedCornerShape(999.dp))
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "${(progress.value * 100).toInt()}%",
                    color = AlmostBlack,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(Modifier.navigationBarsPadding().height(16.dp))
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun SplashPreview() {
    MicrofinTheme { SplashScreen(onTimeout = {}) }
}