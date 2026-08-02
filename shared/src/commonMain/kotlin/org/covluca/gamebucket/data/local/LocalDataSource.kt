package org.covluca.gamebucket.data.local

import kotlinx.coroutines.flow.Flow

class LocalDataSource(private val database: GameDatabase) {
    fun getAllGames(): Flow<List<GameEntity>> = database.gameDao().getAllGames()

    suspend fun insertGame(game: GameEntity) = database.gameDao().insertGame(game)

    suspend fun getGameById(id: String): GameEntity? = database.gameDao().getGameById(id)

    suspend fun deleteGameById(id: String) = database.gameDao().deleteGameById(id)
}
