package com.zurab.animeexplorer.util

import com.zurab.animeexplorer.data.repo.AnimeRepository

object ServiceLocator {
    // Initialized from Application
    lateinit var repository: AnimeRepository
}
