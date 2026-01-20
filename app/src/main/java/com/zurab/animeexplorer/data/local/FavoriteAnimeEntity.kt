package com.zurab.animeexplorer.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteAnimeEntity(
    @PrimaryKey val malId: Int,
    val title: String,
    val score: Double,
    val synopsis: String,
    val posterUrl: String
)
