package org.covluca.gamebucket.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RawgResponse(
    @SerialName("results") val results: List<GameDto>
)

@Serializable
data class GameDto(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String,
    @SerialName("background_image") val backgroundImage: String? = null,
    @SerialName("rating") val rating: Float? = null,
    @SerialName("genres") val genres: List<GenreDto> = emptyList(),
    @SerialName("platforms") val platforms: List<PlatformWrapperDto> = emptyList(),
    @SerialName("description_raw") val descriptionRaw: String? = null
)

@Serializable
data class GenreDto(
    @SerialName("name") val name: String
)

@Serializable
data class PlatformWrapperDto(
    @SerialName("platform") val platform: PlatformDto
)

@Serializable
data class PlatformDto(
    @SerialName("name") val name: String
)
