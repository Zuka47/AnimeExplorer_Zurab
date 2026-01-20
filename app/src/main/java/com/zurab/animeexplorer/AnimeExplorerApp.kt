package com.zurab.animeexplorer

import android.app.Application
import com.zurab.animeexplorer.data.local.AppDatabase
import com.zurab.animeexplorer.data.network.NetworkModule
import com.zurab.animeexplorer.data.repo.AnimeRepository

class AnimeExplorerApp : Application() {
    // Simple service locator (keeps project lightweight for a final exam)
    lateinit var repository: AnimeRepository
        private set

    override fun onCreate() {
        super.onCreate()
        val db = AppDatabase.getInstance(this)
        val api = NetworkModule.jikanApi
        repository = AnimeRepository(api = api, favoriteDao = db.favoriteDao())
    }
}
