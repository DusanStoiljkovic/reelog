package com.dusanstoiljkovic.reelog.movie.presentation.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dusanstoiljkovic.reelog.core.domain.toUtcDate
import com.dusanstoiljkovic.reelog.core.domain.todayAsUtcMillis
import com.dusanstoiljkovic.reelog.movie.domain.DiaryRepository
import com.dusanstoiljkovic.reelog.movie.domain.calculateStats
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class StatsViewModel(
    diaryRepository: DiaryRepository
) : ViewModel() {

    private val currentYear = todayAsUtcMillis().toUtcDate().year
    private val selectedYear = MutableStateFlow(currentYear)

    private val _state = MutableStateFlow(StatsUiState(year = currentYear))
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            combine(diaryRepository.getDiary(), selectedYear) { entries, year ->
                StatsUiState(
                    year = year,
                    availableYears = (entries.map { it.watchedAt.toUtcDate().year} + currentYear).distinct().sortedDescending(),
                    stats = calculateStats(entries, year),
                    isLoading = false
                )
            }.collect { newState -> _state.value = newState }
        }
    }

    fun onYearChange(year: Int) {
        selectedYear.value = year
    }
}