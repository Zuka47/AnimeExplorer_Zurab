package com.zurab.animeexplorer.data.network

import com.zurab.animeexplorer.data.network.dto.TopAnimeResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface JikanApi {
    @GET("v4/top/anime")
    suspend fun getTopAnime(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 25
    ): TopAnimeResponse
}
