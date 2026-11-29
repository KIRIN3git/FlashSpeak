package com.kirin3.feature.home.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.serialization.Serializable

/** Home メイン画面を識別する Route */
@Serializable
data object HomeMainRoute

/**
 * Route 層 Composable
 *
 * 責務:
 * - ViewModel から uiState を呼び出し、Screen に引き渡す
 * - ナビゲーション用コールバックの接続
 */
@Composable
fun HomeMainRoute(
    onNavigateToWordTraining: () -> Unit,
    onNavigateToGrammarTraining: () -> Unit,
    onNavigateToQuestionTraining: () -> Unit,
    viewModel: HomeMainViewModel
) {
    // 1. uiState の呼び出し (collect)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // 2. Screen へ渡す
    HomeMainScreen(
        uiState = uiState,
        viewModel = viewModel,
        onNavigateToWordTraining = onNavigateToWordTraining,
        onNavigateToGrammarTraining = onNavigateToGrammarTraining,
        onNavigateToQuestionTraining = onNavigateToQuestionTraining
    )
}
