package com.kirin3.flashspeak.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.kirin3.feature.home.HomeRoute
import com.kirin3.feature.home.homeRoute

/**
 * アプリ全体の EntranceNavigation
 */
@Composable
fun EntranceNavigation() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            EntranceBottomBar(navController = navController)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = HomeRoute,
            modifier = Modifier.padding(innerPadding)
        ) {
            // 1. ホーム Feature NavGraph (Homeタブ内のトレーニング画面遷移を含む)
            homeRoute(navController = navController)

            // 2. 英文画面 (ダミー)
            composable("english_route") {
                PlaceholderScreen(title = "英文画面（準備中）")
            }

            // 3. 文法画面 (ダミー)
            composable("grammar_route") {
                PlaceholderScreen(title = "文法画面（準備中）")
            }

            // 4. 単語画面 (ダミー)
            composable("word_route") {
                PlaceholderScreen(title = "単語画面（準備中）")
            }

            // 5. 設定画面 (ダミー)
            composable("settings_route") {
                PlaceholderScreen(title = "設定画面（準備中）")
            }
        }
    }
}

/**
 * ボトムナビゲーションバー部分を切り出したコンポーザブル関数
 */
@Composable
private fun EntranceBottomBar(
    navController: NavController
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {
        TopLevelDestination.entries.forEach { destination ->
            val isSelected = currentRoute?.contains(destination.name, ignoreCase = true) == true ||
                    (destination == TopLevelDestination.HOME && currentRoute?.contains("Home", ignoreCase = true) == true)

            NavigationBarItem(
                selected = isSelected,
                onClick = {
                    navController.navigate(destination.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Text(
                        text = destination.label.take(1),
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                label = {
                    Text(text = destination.label)
                }
            )
        }
    }
}

@Composable
private fun PlaceholderScreen(title: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge
        )
    }
}
