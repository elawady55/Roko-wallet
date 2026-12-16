package com.ivy.data.remote.impl

import com.ivy.base.di.KotlinxSerializationModule
import com.ivy.data.di.ivyClientConfig
import io.kotest.assertions.arrow.core.shouldBeLeft
import io.kotest.assertions.arrow.core.shouldBeRight
import io.kotest.matchers.shouldBe
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.engine.mock.respondError
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.test.runTest
import org.junit.Test

class RemoteExchangeRatesDataSourceImplTest {

    private val requestedUrls = mutableListOf<String>()

    private fun dataSource(
        respondTo: (url: String) -> Pair<HttpStatusCode, String>,
    ): RemoteExchangeRatesDataSourceImpl {
        val engine = MockEngine { request ->
            val url = request.url.toString()
            requestedUrls += url
            val (status, body) = respondTo(url)
            if (status.value >= 400) {
                respondError(status, body)
            } else {
                respond(
                    content = body,
                    status = status,
                    headers = headersOf(HttpHeaders.ContentType, ContentType.Application.Json.toString()),
                )
            }
        }
        val client = HttpClient(engine) {
            ivyClientConfig(KotlinxSerializationModule.provideJson())
        }
        return RemoteExchangeRatesDataSourceImpl { client }
    }

    @Test
    fun `parses rates and ignores unknown keys`() = runTest {
        // Given
        val source = dataSource {
            HttpStatusCode.OK to """{"date":"2026-12-16","eur":{"usd":1.05,"bgn":1.95583},"extra":true}"""
        }

        // When
        val result = source.fetchEurExchangeRates()

        // Then
        val response = result.shouldBeRight()
        response.date shouldBe "2026-12-16"
        response.rates shouldBe mapOf("usd" to 1.05, "bgn" to 1.95583)
        requestedUrls.size shouldBe 1
    }

    @Test
    fun `falls back to the next url when a request fails`() = runTest {
        // Given
        val source = dataSource {
            if (requestedUrls.size == 1) {
                HttpStatusCode.InternalServerError to "boom"
            } else {
                HttpStatusCode.OK to """{"date":"2026-12-16","eur":{"usd":1.05}}"""
            }
        }

        // When
        val result = source.fetchEurExchangeRates()

        // Then
        result.shouldBeRight().rates shouldBe mapOf("usd" to 1.05)
        requestedUrls.size shouldBe 2
    }

    @Test
    fun `returns an error when every url fails`() = runTest {
        // Given
        val source = dataSource { HttpStatusCode.OK to "not json" }

        // When
        val result = source.fetchEurExchangeRates()

        // Then
        result.shouldBeLeft()
        requestedUrls.size shouldBe 4
    }
}
