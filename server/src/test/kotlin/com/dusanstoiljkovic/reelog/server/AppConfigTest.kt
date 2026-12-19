package com.dusanstoiljkovic.reelog.server.com.dusanstoiljkovic.reelog.server

import com.dusanstoiljkovic.reelog.server.loadConfig
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class AppConfigTest {
    private val validEnv = mapOf(
        "DATABASE_URL" to "jdbc:postgresql://localhost:5432/reelog",
        "DATABASE_USER" to "reelog",
        "DATABASE_PASSWORD" to "secret"
    )

    @Test
    fun portDefaultsTo8080() {
        val actual = loadConfig(validEnv)
        assertEquals(8080, actual.port)
    }

    @Test
    fun missingDatabaseUrlFails() {
        assertFailsWith<IllegalStateException> {
            loadConfig(validEnv - "DATABASE_URL")
        }
    }
}