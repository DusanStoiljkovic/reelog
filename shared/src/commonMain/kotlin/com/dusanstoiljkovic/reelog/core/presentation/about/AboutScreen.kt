package com.dusanstoiljkovic.reelog.core.presentation.about

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dusanstoiljkovic.reelog.core.domain.ThemeMode
import com.dusanstoiljkovic.reelog.core.presentation.components.PillButton
import com.dusanstoiljkovic.reelog.core.presentation.components.PillStyle
import com.dusanstoiljkovic.reelog.core.presentation.components.ScreenHeader
import com.dusanstoiljkovic.reelog.core.presentation.theme.ThemeViewModel
import com.dusanstoiljkovic.reelog.movie.presentation.discover.AppMark
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import reelog.shared.generated.resources.Res
import reelog.shared.generated.resources.ic_external
import reelog.shared.generated.resources.ic_github
import reelog.shared.generated.resources.ic_person
import reelog.shared.generated.resources.ic_shield

private const val APP_VERSION = "1.0.0"
private const val GITHUB_URL = "https://github.com/DusanStoiljkovic/reelog"

@Composable
fun AboutScreenRoot(
    themeViewModel: ThemeViewModel,
    onBack: () -> Unit,
) {
    val themeMode by themeViewModel.themeMode.collectAsStateWithLifecycle()
    AboutScreen(
        themeMode = themeMode ?: ThemeMode.SYSTEM,
        onThemeChange = themeViewModel::onThemeChange,
        onBack = onBack,
    )
}

@Composable
fun AboutScreen(
    themeMode: ThemeMode,
    onThemeChange: (ThemeMode) -> Unit,
    onBack: () -> Unit,
) {
    val uriHandler = LocalUriHandler.current
    val colors = MaterialTheme.colorScheme

    Column(Modifier.fillMaxSize()) {
        ScreenHeader(title = "About & credits", onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(bottom = 24.dp),
        ) {
            // App mark, name and version
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp, top = 16.dp, bottom = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                AppMark(size = 72, radius = 22, iconSize = 38)
                Spacer(Modifier.height(14.dp))
                Text(
                    text = "Reelog",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold, lineHeight = 34.sp),
                    color = colors.onSurface,
                )
                Text(
                    text = "Version $APP_VERSION",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Normal),
                    color = colors.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp),
                )
            }

            // Links card
            Column(
                modifier = Modifier
                    .padding(start = 16.dp, end = 16.dp, top = 8.dp)
                    .fillMaxWidth()
                    .background(colors.surfaceContainerHigh, RoundedCornerShape(16.dp)),
            ) {
                AboutRow(icon = Res.drawable.ic_person, title = "Developer", subtitle = "Dušan Stoiljković")
                RowDivider()
                AboutRow(
                    icon = Res.drawable.ic_github,
                    title = "Source code on GitHub",
                    subtitle = GITHUB_URL.removePrefix("https://"),
                    onClick = { uriHandler.openUri(GITHUB_URL) },
                )
                RowDivider()
                AboutRow(
                    icon = Res.drawable.ic_shield,
                    title = "Privacy",
                    subtitle = "Your watchlist stays on this device",
                )
            }

            // Appearance
            AppearanceCard(
                themeMode = themeMode,
                onThemeChange = onThemeChange,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp),
            )

            // TMDB attribution (required by the TMDB API terms)
            Column(
                modifier = Modifier
                    .padding(start = 16.dp, end = 16.dp, top = 16.dp)
                    .fillMaxWidth()
                    .background(colors.surfaceContainerHigh, RoundedCornerShape(16.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = "DATA SOURCE",
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.6.sp),
                    color = colors.onSurfaceVariant,
                )
                Text(
                    text = "This product uses the TMDB API but is not endorsed or certified by TMDB.",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Normal),
                    color = colors.onSurface,
                )
                PillButton(
                    text = "themoviedb.org",
                    style = PillStyle.Text,
                    trailingIcon = Res.drawable.ic_external,
                    onClick = { uriHandler.openUri("https://www.themoviedb.org/") },
                    modifier = Modifier.padding(start = 0.dp),
                )
            }

            Text(
                text = "Built with Kotlin Multiplatform and Compose Multiplatform",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Normal),
                color = colors.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp, top = 16.dp),
            )
        }
    }
}

@Composable
private fun AboutRow(
    icon: DrawableResource,
    title: String,
    subtitle: String,
    onClick: (() -> Unit)? = null,
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .heightIn(min = 64.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(painterResource(icon), contentDescription = null, tint = colors.onSurfaceVariant, modifier = Modifier.size(24.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium, lineHeight = 22.sp),
                color = colors.onSurface,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Normal),
                color = colors.onSurfaceVariant,
            )
        }
        if (onClick != null) {
            Icon(painterResource(Res.drawable.ic_external), contentDescription = null, tint = colors.onSurfaceVariant, modifier = Modifier.size(20.dp))
        }
    }
}

@Composable
private fun RowDivider() {
    HorizontalDivider(
        color = MaterialTheme.colorScheme.outlineVariant,
        modifier = Modifier.padding(start = 56.dp),
    )
}

private val ThemeOptions = listOf(
    ThemeMode.SYSTEM to "System",
    ThemeMode.LIGHT to "Light",
    ThemeMode.DARK to "Dark",
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppearanceCard(
    themeMode: ThemeMode,
    onThemeChange: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.surfaceContainerHigh, RoundedCornerShape(16.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "APPEARANCE",
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.6.sp),
            color = colors.onSurfaceVariant,
        )
        SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
            ThemeOptions.forEachIndexed { index, (mode, label) ->
                SegmentedButton(
                    selected = themeMode == mode,
                    onClick = { onThemeChange(mode) },
                    shape = SegmentedButtonDefaults.itemShape(index = index, count = ThemeOptions.size),
                    colors = SegmentedButtonDefaults.colors(
                        activeContainerColor = colors.primaryContainer,
                        activeContentColor = colors.onPrimaryContainer,
                        activeBorderColor = colors.outline,
                        inactiveContainerColor = Color.Transparent,
                        inactiveContentColor = colors.onSurface,
                        inactiveBorderColor = colors.outline,
                    ),
                    label = {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                        )
                    },
                )
            }
        }
    }
}
