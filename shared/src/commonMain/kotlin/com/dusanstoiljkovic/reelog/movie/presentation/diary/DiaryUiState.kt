package com.dusanstoiljkovic.reelog.movie.presentation.diary

import com.dusanstoiljkovic.reelog.movie.domain.DiaryEntry

data class DiaryUiState(
    val entries: List<DiaryEntry> = emptyList(),
    val isLoading: Boolean = true,
)