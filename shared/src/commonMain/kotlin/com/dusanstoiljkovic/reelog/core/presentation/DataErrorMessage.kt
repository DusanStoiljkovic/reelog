package com.dusanstoiljkovic.reelog.core.presentation

import com.dusanstoiljkovic.reelog.core.domain.DataError

fun DataError.toMessage(): String = when (this) {
    DataError.NO_INTERNET -> "No internet connection. Check your network and try again."
    DataError.SERVER -> "Something went wrong on our side. Please try again later."
    DataError.SERIALIZATION -> "We couldn't read the response. Please try again."
    DataError.UNKNOWN -> "Something went wrong. Please try again."
}