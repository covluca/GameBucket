package org.covluca.gamebucket.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.covluca.gamebucket.domain.models.Game
import org.covluca.gamebucket.presentation.BucketListViewModel
import org.covluca.gamebucket.ui.components.AddCustomGameDialog
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BucketListScreen(
    viewModel: BucketListViewModel = koinViewModel(),
    onSearchClick: () -> Unit,
    onGameClick: (String) -> Unit,
    onSettingsClick: () -> Unit
) {
    val games by viewModel.bucketList.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("GameBucket") },
                actions = {
                    TextButton(onClick = onSearchClick) {
                        Text("Search")
                    }
                    TextButton(onClick = onSettingsClick) {
                        Text("Settings")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Text("+")
            }
        }
    ) { padding ->
        if (showAddDialog) {
            AddCustomGameDialog(
                onDismiss = { showAddDialog = false },
                onConfirm = { title, description ->
                    viewModel.addCustomGame(title, description)
                    showAddDialog = false
                }
            )
        }
        if (games.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("Your bucket is empty. Add some games!")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(games) { game ->
                    GameItem(game, onClick = { onGameClick(game.id) })
                }
            }
        }
    }
}

@Composable
fun GameItem(game: Game, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(game.title, style = MaterialTheme.typography.titleMedium)
            Text("Status: ${game.status.name}", style = MaterialTheme.typography.bodySmall)
            game.userRating?.let {
                Text("Rating: $it/10", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
