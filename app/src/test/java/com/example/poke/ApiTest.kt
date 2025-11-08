package com.example.poke

import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import strikt.api.expectThat
import strikt.assertions.hasSize
import strikt.assertions.isEqualTo

class ApiTest {
    @Test
    fun `list pokemons returns results`() {
        val server = MockWebServer()
        server.enqueue(
            MockResponse().setBody("{"count":1,"results":[{"name":"bulbasaur","url":"https://pokeapi.co/api/v2/pokemon/1/"}]}")
        )
        server.start()
        val retrofit = Retrofit.Builder()
            .baseUrl(server.url("/"))
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
        val api = retrofit.create(PokeApiService::class.java)
        runBlocking {
            val resp = api.listPokemons()
            expectThat(resp.results).hasSize(1)
            expectThat(resp.results[0].name).isEqualTo("bulbasaur")
        }
        server.shutdown()
    }
}
