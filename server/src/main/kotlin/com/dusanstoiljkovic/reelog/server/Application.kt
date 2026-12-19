package com.dusanstoiljkovic.reelog.server

import com.dusanstoiljkovic.reelog.server.db.createDataSource
import com.dusanstoiljkovic.reelog.server.db.runMigrations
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
import kotlinx.serialization.Serializable

fun main() {
    val config = loadConfig()
    val dataSource = createDataSource(config.database)
    runMigrations(dataSource)

    embeddedServer(Netty, port = config.port, host = "0.0.0.0", module = Application::module)
        .start(wait = true)

}

fun Application.module() {
    configureSerialization()
    configureRouting()
}

fun Application.configureSerialization() {
    install(ContentNegotiation) {
        json()
    }
}

fun Application.configureRouting() {
    routing {
        route("/v1") {
            get("/health") {
                call.respond(HealthResponse(status = "ok"))
            }
        }
    }
}

@Serializable
data class HealthResponse(val status: String)