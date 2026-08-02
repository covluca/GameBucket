package org.covluca.gamebucket.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.Clock
import org.covluca.gamebucket.data.local.LocalDataSource
import org.covluca.gamebucket.data.remote.RemoteDataSource
import org.covluca.gamebucket.domain.models.Game
import org.covluca.gamebucket.domain.models.BucketStatus

class GameRepository(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource
) {
    suspend fun searchGames(query: String, genres: String? = null): List<Game> {
        return remoteDataSource.searchGames(query, genres).map { it.toDomain() }
    }

    fun getBucketList(): Flow<List<Game>> {
        return localDataSource.getAllGames().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    suspend fun saveGame(game: Game) {
        localDataSource.insertGame(game.toEntity())
    }

    suspend fun getGameById(id: String): Game? {
        return localDataSource.getGameById(id)?.toDomain()
    }

    suspend fun deleteGame(id: String) {
        localDataSource.deleteGameById(id)
    }

    suspend fun addCustomGame(
        title: String,
        description: String?,
        genres: List<String>,
        platforms: List<String>
    ) {
        val customGame = Game(
            id = "custom_${Clock.System.now().toEpochMilliseconds()}",
            title = title,
            description = description,
            isCustom = true,
            genres = genres,
            platforms = platforms,
            status = BucketStatus.BACKLOG
        )
        saveGame(customGame)
    }
}
