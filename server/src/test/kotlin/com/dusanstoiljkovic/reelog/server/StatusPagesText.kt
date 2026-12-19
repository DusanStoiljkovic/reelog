package com.dusanstoiljkovic.reelog.server

import com.dusanstoiljkovic.reelog.server.errors.ValidationException
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import io.ktor.server.testing.testApplication
import kotlin.test.Test
import kotlin.test.assertEquals

class StatusPagesTest {
    @Test
    fun validationExceptionReturns400WithErrorBody() = testApplication {
        application {
            module(databaseCheck = { true })
            routing {
                get("/test/validation") {
                    throw ValidationException("rating is invalid", field = "rating")
                }
            }
        }

        val response = client.get("/test/validation")

        assertEquals(HttpStatusCode.BadRequest, response.status)
        assertEquals(
            """{"code":"validation_failed","message":"rating is invalid","field":"rating"}""",
            response.bodyAsText(),
        )
    }

    @Test
    fun unknownRouteReturns404WithErrorBody() = testApplication {
        application { module(databaseCheck = { true }) }

        val response = client.get("/v1/does-not-exist")

        assertEquals(HttpStatusCode.NotFound, response.status)
        assertEquals(
            """{"code":"not_found","message":"No route for /v1/does-not-exist"}""",
            response.bodyAsText(),
        )
    }
}