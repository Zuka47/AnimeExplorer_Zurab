package com.zurab.animeexplorer.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.zurab.animeexplorer.data.repo.AnimeRepository
import com.zurab.animeexplorer.util.Anime
import com.zurab.animeexplorer.util.UiState
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: AnimeRepository) : ViewModel() {

    private val _state = MutableLiveData<UiState<List<Anime>>>()
    val state: LiveData<UiState<List<Anime>>> = _state

    init {
        loadTopAnime()
    }

    fun loadTopAnime() {
        _state.value = UiState.Loading
        viewModelScope.launch {
            try {
                val list = repository.fetchTopAnime()
                _state.value = UiState.Success(list)
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    class Factory(private val repository: AnimeRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HomeViewModel(repository) as T
        }
    }
}
