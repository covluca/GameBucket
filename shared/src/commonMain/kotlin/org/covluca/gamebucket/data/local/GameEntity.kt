package org.covluca.gamebucket.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import org.covluca.gamebucket.domain.models.BucketStatus

@Entity(tableName = "games")
data class GameEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String?,
    val thumbnailUrl: String?,
    val rating: Float?,
    val status: String, // Store as String for simplicity or use converter
    val isCustom: Boolean,
    val genres: String, // Comma separated
    val platforms: String, // Comma separated
    val review: String?,
    val userRating: Int?
)
