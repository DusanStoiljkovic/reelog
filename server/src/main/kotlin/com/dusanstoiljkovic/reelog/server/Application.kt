package com.dusanstoiljkovic.reelog.server

import com.dusanstoiljkovic.reelog.server.db.createDataSource
import com.dusanstoiljkovic.reelog.server.db.isHealthy
import com.dusanstoiljkovic.reelog.server.db.runMigrations
import com.dusanstoiljkovic.reelog.server.plugins.configureMonitoring
import com.dusanstoiljkovic.reelog.server.plugins.configureStatusPage
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

fun main() {
    val config = loadConfig()
    val dataSource = createDataSource(config.database)
    runMigrations(dataSource)

    embeddedServer(Netty, port = config.port, host = "0.0.0.0") {
        module(databaseCheck = { dataSource.isHealthy()})
    }.start(wait = true)

}

fun Application.module(databaseCheck: () -> Boolean) {
    configureMonitoring()
    configureSerialization()
    configureStatusPage()
    configureRouting(databaseCheck)
}

fun Application.configureSerialization() {
    install(ContentNegotiation) {
        json(Json {
            explicitNulls = false
            ignoreUnknownKeys = true
        })
    }
}

fun Application.configureRouting(databaseCheck: () -> Boolean) {
    routing {
        route("/v1") {
            get("/health") {
                val databaseUp = withContext(Dispatchers.IO) { databaseCheck()}
                if(databaseUp) {
                    call.respond(HealthResponse(status = "ok"))
                } else {
                    call.respond(
                        HttpStatusCode.ServiceUnavailable,
                        HealthResponse(status = "database_unavailable")
                    )
                }
            }
        }
    }
}

@Serializable
data class HealthResponse(val status: String)