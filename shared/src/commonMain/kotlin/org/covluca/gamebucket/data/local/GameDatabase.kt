package org.covluca.gamebucket.data.local

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor

@Database(entities = [GameEntity::class], version = 1)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class GameDatabase : RoomDatabase() {
    abstract fun gameDao(): GameDao
}

@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<GameDatabase>

const val DB_FILE_NAME = "gamebucket.db"
