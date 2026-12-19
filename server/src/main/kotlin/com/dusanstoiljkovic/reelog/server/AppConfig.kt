package com.dusanstoiljkovic.reelog.server

data class AppConfig(
    val port: Int,
    val database: DatabaseConfig,
)

data class DatabaseConfig(
    val url: String,
    val user: String,
    val password: String
)

fun loadConfig(env: Map<String, String> = System.getenv()): AppConfig {
    return AppConfig(
        port = env["PORT"]?.toIntOrNull() ?: 8080,
        database = DatabaseConfig(
            url = env.required("DATABASE_URL"),
            user = env.required("DATABASE_USER"),
            password = env.required("DATABASE_PASSWORD")
        ),
    )
}

private fun Map<String, String>.required(name: String): String =
    this[name]?.takeIf { it.isNotBlank() } ?: error("Missing required env variable: $name")