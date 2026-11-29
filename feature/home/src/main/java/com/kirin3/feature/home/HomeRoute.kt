package com.kirin3.feature.home

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.kirin3.data.word.WordRepositoryImpl
import com.kirin3.feature.home.main.HomeMainRoute
import com.kirin3.feature.home.main.HomeMainViewModel
import com.kirin3.feature.home.word.WordTrainingRoute
import kotlinx.serialization.Serializable

/**
 * 1. Home Feature 全体を識別する Route (型定義)
 */
@Serializable
data object HomeRoute

/**
 * 2. Home Feature の NavGraph 登録用拡張関数
 */
fun NavGraphBuilder.homeRoute(
    navController: NavController
) {
    navigation<HomeRoute>(
        startDestination = HomeMainRoute
    ) {
        // ① HOME メイン画面
        composable<HomeMainRoute> {
            val repository = WordRepositoryImpl()
            val viewModel = HomeMainViewModel(wordRepository = repository)

            HomeMainRoute(
                viewModel = viewModel,
                onNavigateToWordTraining = {
                    navController.navigate(WordTrainingRoute)
                },
                onNavigateToGrammarTraining = { /* 文法画面へ */ },
                onNavigateToQuestionTraining = { /* 質問画面へ */ }
            )
        }

        // ② 単語トレーニング画面 (HOMEタブ内)
        composable<WordTrainingRoute> {
            WordTrainingRoute(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
