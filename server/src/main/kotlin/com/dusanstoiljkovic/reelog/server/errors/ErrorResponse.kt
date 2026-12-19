package com.dusanstoiljkovic.reelog.server.errors

import kotlinx.serialization.Serializable

@Serializable
data class ErrorResponse(
    val code: String,
    val message: String,
    val field: String? = null
)

