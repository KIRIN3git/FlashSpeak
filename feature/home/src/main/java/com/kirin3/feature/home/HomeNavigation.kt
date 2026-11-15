package com.kirin3.feature.home

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.kirin3.data.word.WordRepositoryImpl

/**
 * Home Feature の Navigation 登録用拡張関数
 */
fun NavGraphBuilder.homeRoute(
    onNavigateToReview: () -> Unit
) {
    composable<HomeRoute> {
        val repository = WordRepositoryImpl()
        val viewModel = HomeViewModel(wordRepository = repository)

        HomeScreen(
            viewModel = viewModel,
            onNavigateToReview = onNavigateToReview
        )
    }
}
