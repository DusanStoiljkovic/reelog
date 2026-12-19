package com.dusanstoiljkovic.reelog.server.errors

import io.ktor.http.HttpStatusCode

sealed class ApiException(
    val status: HttpStatusCode,
    val code: String,
    override val message: String,
    val field: String? = null
): RuntimeException(message)

class ValidationException(message: String, field: String? = null) :
        ApiException(HttpStatusCode.BadRequest, "validation_failed", message, field)

class UnauthorizedException(message: String = "Authentication required") :
        ApiException(HttpStatusCode.Unauthorized, "unauthorized", message)

class NotFoundException(message: String) :
        ApiException(HttpStatusCode.NotFound, "not_found", message)