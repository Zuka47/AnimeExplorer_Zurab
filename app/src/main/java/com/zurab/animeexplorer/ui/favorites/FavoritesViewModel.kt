package com.zurab.animeexplorer.ui.favorites

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.zurab.animeexplorer.data.repo.AnimeRepository
import com.zurab.animeexplorer.util.Anime
import kotlinx.coroutines.launch

class FavoritesViewModel(private val repository: AnimeRepository) : ViewModel() {

    val favorites: LiveData<List<Anime>> = repository.getFavorites().asLiveData()

    fun removeFromFavorites(malId: Int) {
        viewModelScope.launch {
            repository.removeFavorite(malId)
        }
    }

    class Factory(private val repository: AnimeRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return FavoritesViewModel(repository) as T
        }
    }
}
