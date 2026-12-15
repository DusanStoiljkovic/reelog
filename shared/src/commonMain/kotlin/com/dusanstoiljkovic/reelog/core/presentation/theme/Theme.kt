package com.dusanstoiljkovic.reelog.core.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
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

@Immutable
data class ReelogExtraColors(
    val star: Color,
    val onErrorContainer: Color,
    val scrim: Color,
)

private val DarkExtraColors = ReelogExtraColors(
    star = Color(0xFFFFC24D),
    onErrorContainer = Color(0xFFFFDAD6),
    scrim = Color(0x73000000),
)

private val LightExtraColors = ReelogExtraColors(
    star = Color(0xFFB86E00),
    onErrorContainer = Color(0xFF410002),
    scrim = Color(0x73000000),
)

private val LocalReelogColors = staticCompositionLocalOf { DarkExtraColors }

object ReelogColors {
    val Star: Color @Composable get() = LocalReelogColors.current.star
    val OnErrorContainer: Color @Composable get() = LocalReelogColors.current.onErrorContainer
    val Scrim: Color @Composable get() = LocalReelogColors.current.scrim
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

private val LightColors = lightColorScheme(
    primary = Color(0xFFB3245C),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFFD9E3),
    onPrimaryContainer = Color(0xFF3E0019),
    background = Color(0xFFFBF9FB),
    onBackground = Color(0xFF1B1A1F),
    surface = Color(0xFFFBF9FB),
    onSurface = Color(0xFF1B1A1F),
    surfaceVariant = Color(0xFFE7E3EA),
    onSurfaceVariant = Color(0xFF57545E),
    surfaceContainer = Color(0xFFF4F1F5),
    surfaceContainerHigh = Color(0xFFEEEAF0),
    surfaceContainerHighest = Color(0xFFE7E3EA),
    outline = Color(0xFF7A7682),
    outlineVariant = Color(0xFFD8D3DC),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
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
        headlineMedium = TextStyle(fontFamily = bricolage, fontWeight = FontWeight.Bold, fontSize = 28.sp, lineHeight = 32.sp, letterSpacing = (-0.3).sp),
        headlineSmall = TextStyle(fontFamily = bricolage, fontWeight = FontWeight.Bold, fontSize = 24.sp, lineHeight = 30.sp),
        titleLarge = TextStyle(fontFamily = bricolage, fontWeight = FontWeight.Bold, fontSize = 20.sp, lineHeight = 28.sp),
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
fun ReelogTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalReelogColors provides if (darkTheme) DarkExtraColors else LightExtraColors,
    ) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColors else LightColors,
            typography = reelogTypography(),
            content = content,
        )
    }
}