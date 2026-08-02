package org.covluca.gamebucket

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.covluca.gamebucket.ui.screens.BucketListScreen
import org.covluca.gamebucket.ui.screens.GameDetailScreen
import org.covluca.gamebucket.ui.screens.SearchScreen
import org.covluca.gamebucket.ui.screens.SettingsScreen
import org.koin.compose.KoinContext

@Composable
@Preview
fun App() {
    KoinContext {
        MaterialTheme {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "bucket_list") {
                composable("bucket_list") {
                    BucketListScreen(
                        onSearchClick = { navController.navigate("search") },
                        onGameClick = { id -> navController.navigate("game_detail/$id") },
                        onSettingsClick = { navController.navigate("settings") }
                    )
                }
                composable("search") {
                    SearchScreen(
                        onBackClick = { navController.popBackStack() }
                    )
                }
                composable("settings") {
                    SettingsScreen(
                        onBackClick = { navController.popBackStack() }
                    )
                }
                composable(
                    route = "game_detail/{gameId}",
                    arguments = listOf(navArgument("gameId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val gameId = backStackEntry.arguments?.getString("gameId") ?: ""
                    GameDetailScreen(
                        gameId = gameId,
                        onBackClick = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}