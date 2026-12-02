package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val BoloBeeColorScheme = lightColorScheme(
    primary = HoneyAmber,
    onPrimary = CocoaInk,
    primaryContainer = HoneySoft,
    onPrimaryContainer = CocoaInk,
    secondary = SkyBlue,
    onSecondary = Color.White,
    secondaryContainer = SkySoft,
    onSecondaryContainer = CocoaInk,
    tertiary = MintTeal,
    onTertiary = Color.White,
    tertiaryContainer = MintSoft,
    onTertiaryContainer = CocoaInk,
    background = WarmCream,
    onBackground = CocoaInk,
    surface = WarmCardSurface,
    onSurface = CocoaInk,
    surfaceVariant = SoftButter,
    onSurfaceVariant = CocoaMuted,
    outline = WarmBorder,
    error = CoralBerry,
    onError = Color.White
)

val BoloBeeShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp)
)

@Composable
fun BoloBeeTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = BoloBeeColorScheme,
        typography = Typography,
        shapes = BoloBeeShapes,
        content = content
    )
}
