package org.covluca.gamebucket.data.remote

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

class RemoteDataSource(
    private val httpClient: HttpClient,
    private val apiKey: String
) {
    private val baseUrl = "https://api.rawg.io/api"

    suspend fun searchGames(query: String, genres: String? = null): List<GameDto> {
        val response: RawgResponse = httpClient.get("$baseUrl/games") {
            url {
                parameters.append("key", apiKey)
                if (query.isNotEmpty()) parameters.append("search", query)
                genres?.let { parameters.append("genres", it) }
            }
        }.body()
        return response.results
    }

    suspend fun getGameDetails(id: Int): GameDto {
        return httpClient.get("$baseUrl/games/$id") {
            url {
                parameters.append("key", apiKey)
            }
        }.body()
    }
}
