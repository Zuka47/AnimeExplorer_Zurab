package com.zurab.animeexplorer.data.network.dto

import com.squareup.moshi.Json

data class TopAnimeResponse(
    @Json(name = "data") val data: List<AnimeDto> = emptyList()
)

data class AnimeDto(
    @Json(name = "mal_id") val malId: Int,
    @Json(name = "title") val title: String? = null,
    @Json(name = "score") val score: Double? = null,
    @Json(name = "synopsis") val synopsis: String? = null,
    @Json(name = "images") val images: ImagesDto? = null
) {
    fun posterUrl(): String? = images?.jpg?.imageUrl
}

data class ImagesDto(
    @Json(name = "jpg") val jpg: JpgDto? = null
)

data class JpgDto(
    @Json(name = "image_url") val imageUrl: String? = null
)
