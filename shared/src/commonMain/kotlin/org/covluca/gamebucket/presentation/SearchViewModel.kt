package org.covluca.gamebucket.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.covluca.gamebucket.data.GameRepository
import org.covluca.gamebucket.domain.models.Game

class SearchViewModel(
    private val repository: GameRepository
) : ViewModel() {

    private val _searchResults = MutableStateFlow<List<Game>>(emptyList())
    val searchResults: StateFlow<List<Game>> = _searchResults.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching.asStateFlow()

    fun searchGames(query: String) {
        if (query.isBlank()) return
        viewModelScope.launch {
            _isSearching.value = true
            try {
                _searchResults.value = repository.searchGames(query)
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isSearching.value = false
            }
        }
    }

    fun addGameToBucket(game: Game) {
        viewModelScope.launch {
            repository.saveGame(game)
        }
    }
}
