package com.dusanstoiljkovic.reelog.core.data

import com.dusanstoiljkovic.reelog.BuildKonfig
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.client.request.bearerAuth
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json


object HttpClientFactory {

    fun create(engine: HttpClientEngine): HttpClient {
       return HttpClient(engine) {
           expectSuccess = true
           install(ContentNegotiation) {
               json(
                   Json {
                       ignoreUnknownKeys = true
                   }
               )
           }

           install(Logging) {
               level = LogLevel.ALL
               logger = Logger.SIMPLE
               sanitizeHeader { header -> header == HttpHeaders.Authorization }
           }

           defaultRequest {
               url("https://api.themoviedb.org/3/")
               bearerAuth(BuildKonfig.TMDB_API_TOKEN)
           }
       }
    }
}