package com.zurab.animeexplorer.util

import com.zurab.animeexplorer.data.local.FavoriteAnimeEntity
import com.zurab.animeexplorer.data.network.dto.AnimeDto

fun AnimeDto.toAnime(): Anime {
    return Anime(
        malId = malId,
        title = title ?: "Unknown title",
        score = score ?: 0.0,
        synopsis = synopsis ?: "No synopsis",
        posterUrl = posterUrl() ?: ""
    )
}

fun Anime.toEntity(): FavoriteAnimeEntity {
    return FavoriteAnimeEntity(
        malId = malId,
        title = title,
        score = score,
        synopsis = synopsis,
        posterUrl = posterUrl
    )
}

fun FavoriteAnimeEntity.toAnime(): Anime {
    return Anime(
        malId = malId,
        title = title,
        score = score,
        synopsis = synopsis,
        posterUrl = posterUrl
    )
}
