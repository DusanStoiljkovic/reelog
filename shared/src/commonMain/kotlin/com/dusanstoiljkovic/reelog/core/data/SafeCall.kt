package com.dusanstoiljkovic.reelog.core.data

import com.dusanstoiljkovic.reelog.core.domain.DataError
import com.dusanstoiljkovic.reelog.core.domain.Result
import io.ktor.client.plugins.ResponseException
import io.ktor.serialization.ContentConvertException
import io.ktor.utils.io.CancellationException
import kotlinx.io.IOException
import kotlinx.serialization.SerializationException

suspend fun <T> safeCall(block: suspend () -> T): Result<T> {
    return try {
        Result.Success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: ResponseException) {
        Result.Error(DataError.SERVER)
    } catch (e: ContentConvertException) {
        Result.Error(DataError.SERIALIZATION)
    } catch (e: SerializationException) {
        Result.Error(DataError.SERIALIZATION)
    } catch (e: IOException) {
        Result.Error(DataError.NO_INTERNET)
    } catch (e: Exception) {
        Result.Error(DataError.UNKNOWN)
    }
}