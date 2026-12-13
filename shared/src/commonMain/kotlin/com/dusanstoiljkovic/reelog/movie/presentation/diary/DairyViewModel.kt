package com.dusanstoiljkovic.reelog.movie.presentation.diary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dusanstoiljkovic.reelog.movie.domain.DiaryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DiaryViewModel(
    private val diaryRepository: DiaryRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(DiaryUiState())
    val state = _state.asStateFlow()

    init {
        observeDiary()
    }

    private fun observeDiary() {
        viewModelScope.launch {
            diaryRepository.getDiary().collect { entries ->
                _state.update { it.copy(entries = entries, isLoading = false) }
            }
        }
    }

    fun onDelete(id: Long) {
        viewModelScope.launch {
            diaryRepository.delete(id)
        }
    }
}