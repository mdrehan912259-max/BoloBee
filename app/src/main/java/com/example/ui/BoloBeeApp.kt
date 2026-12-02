package com.example.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.model.GameType
import com.example.ui.screens.AbcdLearningScreen
import com.example.ui.screens.ExploreTab
import com.example.ui.screens.GamesHubScreen
import com.example.ui.screens.HindiLearningScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MiniGamesScreen
import com.example.ui.screens.NumbersColorsShapesScreen
import com.example.ui.screens.ParentSettingsScreen
import com.example.ui.screens.ProgressScreen

object BoloBeeRoutes {
    const val HOME = "home"
    const val ABCD = "abcd"
    const val HINDI = "hindi"
    const val NUMBERS = "numbers"
    const val COLORS_SHAPES = "colors_shapes"
    const val GAMES_HUB = "games_hub"
    const val MINI_GAME = "mini_game/{gameType}"
    const val PROGRESS = "progress"
    const val PARENT_SETTINGS = "parent_settings"

    fun miniGameRoute(type: GameType): String = "mini_game/${type.routeArg}"
}

@Composable
fun BoloBeeApp(
    viewModel: BoloBeeViewModel = viewModel()
) {
    val navController = rememberNavController()
    val progress by viewModel.progress.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = BoloBeeRoutes.HOME
    ) {
        composable(BoloBeeRoutes.HOME) {
            HomeScreen(
                progress = progress,
                onPlayQuickStart = {
                    viewModel.playTapSfx()
                    navController.navigate(BoloBeeRoutes.miniGameRoute(GameType.FIND_LETTER))
                },
                onOpenAbcd = {
                    viewModel.playTapSfx()
                    navController.navigate(BoloBeeRoutes.ABCD)
                },
                onOpenHindi = {
                    viewModel.playTapSfx()
                    navController.navigate(BoloBeeRoutes.HINDI)
                },
                onOpenNumbers = {
                    viewModel.playTapSfx()
                    navController.navigate(BoloBeeRoutes.NUMBERS)
                },
                onOpenColorsShapes = {
                    viewModel.playTapSfx()
                    navController.navigate(BoloBeeRoutes.COLORS_SHAPES)
                },
                onOpenGames = {
                    viewModel.playTapSfx()
                    navController.navigate(BoloBeeRoutes.GAMES_HUB)
                },
                onOpenProgress = {
                    viewModel.playTapSfx()
                    navController.navigate(BoloBeeRoutes.PROGRESS)
                },
                onOpenSettings = {
                    viewModel.playTapSfx()
                    navController.navigate(BoloBeeRoutes.PARENT_SETTINGS)
                }
            )
        }

        composable(BoloBeeRoutes.ABCD) {
            AbcdLearningScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(BoloBeeRoutes.HINDI) {
            HindiLearningScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(BoloBeeRoutes.NUMBERS) {
            NumbersColorsShapesScreen(
                viewModel = viewModel,
                initialTab = ExploreTab.NUMBERS,
                onBack = { navController.popBackStack() }
            )
        }

        composable(BoloBeeRoutes.COLORS_SHAPES) {
            NumbersColorsShapesScreen(
                viewModel = viewModel,
                initialTab = ExploreTab.COLORS,
                onBack = { navController.popBackStack() }
            )
        }

        composable(BoloBeeRoutes.GAMES_HUB) {
            GamesHubScreen(
                viewModel = viewModel,
                onSelectGame = { gameType ->
                    navController.navigate(BoloBeeRoutes.miniGameRoute(gameType))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = BoloBeeRoutes.MINI_GAME,
            arguments = listOf(navArgument("gameType") { type = NavType.StringType })
        ) { backStackEntry ->
            val gameType = GameType.fromArg(backStackEntry.arguments?.getString("gameType"))
            MiniGamesScreen(
                viewModel = viewModel,
                gameType = gameType,
                onBackToHub = { navController.popBackStack() }
            )
        }

        composable(BoloBeeRoutes.PROGRESS) {
            ProgressScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(BoloBeeRoutes.PARENT_SETTINGS) {
            ParentSettingsScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
