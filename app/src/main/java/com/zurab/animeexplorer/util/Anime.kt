package com.zurab.animeexplorer.util

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Anime(
    val malId: Int,
    val title: String,
    val score: Double,
    val synopsis: String,
    val posterUrl: String
) : Parcelable
