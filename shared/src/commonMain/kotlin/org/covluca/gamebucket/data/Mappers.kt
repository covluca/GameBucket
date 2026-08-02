package org.covluca.gamebucket.data

import org.covluca.gamebucket.data.local.GameEntity
import org.covluca.gamebucket.data.remote.GameDto
import org.covluca.gamebucket.domain.models.BucketStatus
import org.covluca.gamebucket.domain.models.Game

fun GameDto.toDomain(): Game {
    return Game(
        id = id.toString(),
        title = name,
        description = descriptionRaw,
        thumbnailUrl = backgroundImage,
        rating = rating,
        genres = genres.map { it.name },
        platforms = platforms.map { it.platform.name }
    )
}

fun GameEntity.toDomain(): Game {
    return Game(
        id = id,
        title = title,
        description = description,
        thumbnailUrl = thumbnailUrl,
        rating = rating,
        status = BucketStatus.valueOf(status),
        isCustom = isCustom,
        genres = if (genres.isEmpty()) emptyList() else genres.split(","),
        platforms = if (platforms.isEmpty()) emptyList() else platforms.split(","),
        review = review,
        userRating = userRating
    )
}

fun Game.toEntity(): GameEntity {
    return GameEntity(
        id = id,
        title = title,
        description = description,
        thumbnailUrl = thumbnailUrl,
        rating = rating,
        status = status.name,
        isCustom = isCustom,
        genres = genres.joinToString(","),
        platforms = platforms.joinToString(","),
        review = review,
        userRating = userRating
    )
}
