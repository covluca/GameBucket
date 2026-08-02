package org.covluca.gamebucket.domain.models

import kotlinx.serialization.Serializable

@Serializable
enum class BucketStatus {
    BACKLOG, PLAYING, COMPLETED
}

@Serializable
data class Game(
    val id: String,
    val title: String,
    val description: String? = null,
    val thumbnailUrl: String? = null,
    val rating: Float? = null,
    val status: BucketStatus = BucketStatus.BACKLOG,
    val isCustom: Boolean = false,
    val genres: List<String> = emptyList(),
    val platforms: List<String> = emptyList(),
    val review: String? = null,
    val userRating: Int? = null
)
