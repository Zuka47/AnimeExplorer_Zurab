package com.zurab.animeexplorer.ui.details

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.zurab.animeexplorer.data.repo.AnimeRepository
import com.zurab.animeexplorer.util.Anime
import kotlinx.coroutines.launch

class DetailsViewModel(private val repository: AnimeRepository) : ViewModel() {

    fun isFavorite(malId: Int): LiveData<Boolean> = repository.isFavorite(malId).asLiveData()

    fun toggleFavorite(anime: Anime, currentlyFavorite: Boolean) {
        viewModelScope.launch {
            if (currentlyFavorite) {
                repository.removeFavorite(anime.malId)
            } else {
                repository.addFavorite(anime)
            }
        }
    }

    class Factory(private val repository: AnimeRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return DetailsViewModel(repository) as T
        }
    }
}
