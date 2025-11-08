package com.example.poke

import retrofit2.http.GET
import retrofit2.http.Query

data class PokemonListResponse(val count: Int, val results: List<PokemonBrief>)
data class PokemonBrief(val name: String, val url: String)

interface PokeApiService {
    @GET("pokemon")
    suspend fun listPokemons(@Query("limit") limit: Int = 20, @Query("offset") offset: Int = 0): PokemonListResponse
}
