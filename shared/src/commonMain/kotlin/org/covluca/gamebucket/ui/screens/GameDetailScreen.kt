package org.covluca.gamebucket.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.covluca.gamebucket.domain.models.Game
import org.covluca.gamebucket.domain.models.BucketStatus
import org.covluca.gamebucket.presentation.BucketListViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameDetailScreen(
    gameId: String,
    viewModel: BucketListViewModel = koinViewModel(),
    onBackClick: () -> Unit
) {
    val games by viewModel.bucketList.collectAsState()
    val game = games.find { it.id == gameId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(game?.title ?: "Game Details") },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->
        game?.let {
            Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                Text(it.title, style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Status: ${it.status.name}")
                Spacer(modifier = Modifier.height(16.dp))

                Text("Update Status:")
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    BucketStatus.entries.forEach { status ->
                        FilterChip(
                            selected = it.status == status,
                            onClick = { viewModel.updateGameStatus(it, status) },
                            label = { Text(status.name) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text("Your Review:")
                var reviewText by remember(it.id) { mutableStateOf(it.review ?: "") }
                var userRating by remember(it.id) { mutableStateOf(it.userRating ?: 0) }

                OutlinedTextField(
                    value = reviewText,
                    onValueChange = { reviewText = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Write a review...") }
                )

                Slider(
                    value = userRating.toFloat(),
                    onValueChange = { userRating = it.toInt() },
                    valueRange = 0f..10f,
                    steps = 9
                )
                Text("Rating: $userRating/10")

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { viewModel.updateGameReview(it, reviewText, userRating) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Save")
                    }
                    Button(
                        onClick = { viewModel.shareGame(it) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Share")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        viewModel.removeGame(it.id)
                        onBackClick()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Remove from Bucket")
                }
            }
        } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text("Game not found")
        }
    }
}
