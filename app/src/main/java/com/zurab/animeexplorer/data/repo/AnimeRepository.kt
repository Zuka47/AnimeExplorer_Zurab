package com.zurab.animeexplorer.data.repo

import com.zurab.animeexplorer.data.local.FavoriteDao
import com.zurab.animeexplorer.data.network.JikanApi
import com.zurab.animeexplorer.util.Anime
import com.zurab.animeexplorer.util.toAnime
import com.zurab.animeexplorer.util.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AnimeRepository(
    private val api: JikanApi,
    private val favoriteDao: FavoriteDao
) {

    suspend fun fetchTopAnime(page: Int = 1, limit: Int = 25): List<Anime> {
        val response = api.getTopAnime(page = page, limit = limit)
        return response.data.map { it.toAnime() }
    }

    fun getFavorites(): Flow<List<Anime>> {
        return favoriteDao.getAllFavorites().map { list ->
            list.map { it.toAnime() }
        }
    }

    fun isFavorite(malId: Int): Flow<Boolean> = favoriteDao.isFavorite(malId)

    suspend fun addFavorite(anime: Anime) = favoriteDao.addFavorite(anime.toEntity())

    suspend fun removeFavorite(malId: Int) = favoriteDao.removeFavorite(malId)
}
