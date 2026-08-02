package org.covluca.gamebucket.domain.services

import org.covluca.gamebucket.data.GameRepository
import org.covluca.gamebucket.domain.models.Game
import org.covluca.gamebucket.domain.models.BucketStatus
import kotlinx.coroutines.flow.first

class RecommendationService(private val repository: GameRepository) {
    suspend fun getRecommendations(): List<Game> {
        val bucket = repository.getBucketList().first()
        
        // Find most frequent genres in completed or high rated games
        val favoriteGenres = bucket
            .filter { it.status == BucketStatus.COMPLETED || (it.userRating ?: 0) >= 8 }
            .flatMap { it.genres }
            .groupBy { it }
            .mapValues { it.value.size }
            .toList()
            .sortedByDescending { it.second }
            .take(3)
            .map { it.first }

        if (favoriteGenres.isEmpty()) return emptyList()

        // Fetch games with these genres
        // RAWG API expects slug names, but for now we'll use the names as a rough search
        val genreQuery = favoriteGenres.joinToString(",")
        val results = repository.searchGames(query = "", genres = genreQuery)
        
        // Filter out games already in bucket
        val bucketIds = bucket.map { it.id }.toSet()
        return results.filter { it.id !in bucketIds }.take(5)
    }
}
