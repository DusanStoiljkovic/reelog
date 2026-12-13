package com.dusanstoiljkovic.reelog.core.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import reelog.shared.generated.resources.Res
import reelog.shared.generated.resources.bricolage_grotesque_bold
import reelog.shared.generated.resources.inter_medium
import reelog.shared.generated.resources.inter_regular
import reelog.shared.generated.resources.inter_semibold

/** Colors from the design that have no Material slot. */
object ReelogColors {
    val Star = Color(0xFFFFC24D)
    val OnErrorContainer = Color(0xFFFFDAD6)
    val Scrim = Color(0x73000000) // black 45 %, behind buttons on the backdrop
}

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFF6B9A),
    onPrimary = Color(0xFF3B0018),
    primaryContainer = Color(0xFF5C1636),
    onPrimaryContainer = Color(0xFFFFD9E3),
    background = Color(0xFF131316),
    onBackground = Color(0xFFECEAF0),
    surface = Color(0xFF131316),
    onSurface = Color(0xFFECEAF0),
    surfaceVariant = Color(0xFF2A2A31),
    onSurfaceVariant = Color(0xFFB4B1BC),
    surfaceContainer = Color(0xFF1B1B20),
    surfaceContainerHigh = Color(0xFF202026),
    surfaceContainerHighest = Color(0xFF2A2A31),
    outline = Color(0xFF8C8996),
    outlineVariant = Color(0xFF3A3941),
    errorContainer = Color(0xFF5C1A1A),
    onErrorContainer = Color(0xFFFFDAD6),
)

@Composable
private fun reelogTypography(): Typography {
    val bricolage = FontFamily(Font(Res.font.bricolage_grotesque_bold, FontWeight.Bold))
    val inter = FontFamily(
        Font(Res.font.inter_regular, FontWeight.Normal),
        Font(Res.font.inter_medium, FontWeight.Medium),
        Font(Res.font.inter_semibold, FontWeight.SemiBold),
    )
    return Typography(
        // Details title
        headlineMedium = TextStyle(fontFamily = bricolage, fontWeight = FontWeight.Bold, fontSize = 28.sp, lineHeight = 32.sp, letterSpacing = (-0.3).sp),
        // Screen titles and empty-state titles
        headlineSmall = TextStyle(fontFamily = bricolage, fontWeight = FontWeight.Bold, fontSize = 24.sp, lineHeight = 30.sp),
        // Section titles ("Top cast", "Recent searches")
        titleLarge = TextStyle(fontFamily = bricolage, fontWeight = FontWeight.Bold, fontSize = 20.sp, lineHeight = 28.sp),
        // Movie title in a list row
        titleMedium = TextStyle(fontFamily = bricolage, fontWeight = FontWeight.Bold, fontSize = 18.sp, lineHeight = 24.sp),
        bodyLarge = TextStyle(fontFamily = inter, fontSize = 16.sp, lineHeight = 24.sp),
        bodyMedium = TextStyle(fontFamily = inter, fontSize = 15.sp, lineHeight = 22.sp),
        bodySmall = TextStyle(fontFamily = inter, fontSize = 13.sp, lineHeight = 18.sp),
        labelLarge = TextStyle(fontFamily = inter, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 20.sp),
        labelMedium = TextStyle(fontFamily = inter, fontWeight = FontWeight.SemiBold, fontSize = 12.sp, lineHeight = 16.sp),
        labelSmall = TextStyle(fontFamily = inter, fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp),
    )
}

@Composable
fun ReelogTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        typography = reelogTypography(),
        content = content,
    )
}