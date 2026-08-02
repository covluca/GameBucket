package org.covluca.gamebucket.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.covluca.gamebucket.data.GameRepository
import org.covluca.gamebucket.domain.models.Game
import org.covluca.gamebucket.domain.models.BucketStatus
import org.covluca.gamebucket.domain.services.SharingService

class BucketListViewModel(
    private val repository: GameRepository,
    private val sharingService: SharingService
) : ViewModel() {

    val bucketList: StateFlow<List<Game>> = repository.getBucketList()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun updateGameStatus(game: Game, newStatus: BucketStatus) {
        viewModelScope.launch {
            repository.saveGame(game.copy(status = newStatus))
        }
    }

    fun removeGame(id: String) {
        viewModelScope.launch {
            repository.deleteGame(id)
        }
    }

    fun addCustomGame(title: String, description: String) {
        viewModelScope.launch {
            repository.addCustomGame(
                title = title,
                description = description,
                genres = emptyList(),
                platforms = emptyList()
            )
        }
    }

    fun updateGameReview(game: Game, review: String, rating: Int) {
        viewModelScope.launch {
            repository.saveGame(game.copy(review = review, userRating = rating))
        }
    }

    fun shareGame(game: Game) {
        sharingService.shareText("Check out my GameBucket: ${game.title} - Status: ${game.status.name}")
    }
}
