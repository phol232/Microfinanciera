package com.example.microfinanciera.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors: ColorScheme = lightColorScheme(
    primary        = Lime,
    onPrimary      = AlmostBlack,
    secondary      = AlmostBlack,
    onSecondary    = PureWhite,
    background     = BgGray,
    onBackground   = AlmostBlack,
    surface        = PureWhite,
    onSurface      = AlmostBlack,
    outline        = BorderGray
)

@Composable
fun MicrofinTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography  = AppTypography,
        shapes      = AppShapes,
        content     = content
    )
}