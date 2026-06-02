package com.example.com.pdm0126.parcial2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.com.pdm0126.parcial2.screens.results.ResultsScreen
import com.example.com.pdm0126.parcial2.screens.voting.VotingScreen

@Composable
fun RankeUCA_App() {
    val backStack = rememberNavBackStack(Routes.Home)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Routes.Home> {
                VotingScreen(
                    navigateToResults = { backStack.add(Routes.Results) }
                )
            }
            entry<Routes.Results> {
                ResultsScreen(
                    navigateBack = { backStack.removeLastOrNull() }
                )
            }
        },
    )
}
