package com.dusanstoiljkovic.reelog.core.presentation.theme

import androidx.compose.runtime.Composable

/** Dark status/navigation bar icons on the light theme, light icons on the dark one. */
@Composable
expect fun SystemBarsEffect(darkTheme: Boolean)
