package com.dusanstoiljkovic.reelog

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dusanstoiljkovic.reelog.core.domain.ThemeMode
import com.dusanstoiljkovic.reelog.core.presentation.theme.ReelogTheme
import com.dusanstoiljkovic.reelog.core.presentation.theme.SystemBarsEffect
import com.dusanstoiljkovic.reelog.core.presentation.theme.ThemeViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App() {
    val themeViewModel = koinViewModel<ThemeViewModel>()
    val themeMode by themeViewModel.themeMode.collectAsStateWithLifecycle()
    val mode = themeMode ?: return

    val darkTheme = when(mode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    SystemBarsEffect(darkTheme)
    ReelogTheme(darkTheme = darkTheme) {
        MainScreen()
    }
}
