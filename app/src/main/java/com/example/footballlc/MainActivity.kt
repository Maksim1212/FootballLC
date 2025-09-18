package com.example.footballlc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.footballlc.presentation.MVI.LineupsScreen
import com.example.footballlc.presentation.MVI.LiveScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()

            NavHost(navController = navController, startDestination = "live") {
                composable("live") {
                    LiveScreen(
                        onMatchClick = { match ->
                            navController.navigate(
                                "lineups/${match.matchId}/${match.team1}/${match.team2}/152"
                            )
                        }

                    )
                }
                composable(
                    "lineups/{matchId}/{homeTeam}/{awayTeam}/{leagueId}",
                    arguments = listOf(
                        navArgument("matchId") { type = NavType.StringType },
                        navArgument("homeTeam") { type = NavType.StringType },
                        navArgument("awayTeam") { type = NavType.StringType },
                        navArgument("leagueId") { type = NavType.IntType }
                    )
                ) { backStackEntry ->
                    val matchId = backStackEntry.arguments?.getString("matchId") ?: ""
                    val homeTeam = backStackEntry.arguments?.getString("homeTeam") ?: ""
                    val awayTeam = backStackEntry.arguments?.getString("awayTeam") ?: ""
                    val leagueId = backStackEntry.arguments?.getInt("leagueId") ?: 152

                    LineupsScreen(
                        matchId = matchId,
                        homeTeam = homeTeam,
                        awayTeam = awayTeam,
                        leagueId = leagueId
                    )
                }
            }
        }
    }
}
