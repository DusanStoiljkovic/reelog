package com.dusanstoiljkovic.reelog.movie.presentation.stats

import com.dusanstoiljkovic.reelog.movie.domain.DiaryStats

data class StatsUiState(
    val year: Int,
    val availableYears: List<Int> = emptyList(),
    val stats: DiaryStats? = null,
    val isLoading: Boolean = true
)