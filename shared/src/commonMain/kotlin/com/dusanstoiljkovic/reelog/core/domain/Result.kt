package com.dusanstoiljkovic.reelog.core.domain

sealed interface Result<out T> {
    data class Success<T>(val data: T) : Result<T>
    data class Error(val error: DataError) : Result<Nothing>
}