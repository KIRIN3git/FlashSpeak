package com.kirin3.feature.home.main

import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable

/** Home メイン画面を識別する Route */
@Serializable
data object HomeMainRoute

/**
 * Route 層 Composable
 *
 * 責務:
 * - ナビゲーション接続・Screenへの受け渡し
 */
@Composable
fun HomeMainRoute(
    onNavigateToWordTraining: () -> Unit,
    onNavigateToGrammarTraining: () -> Unit,
    onNavigateToQuestionTraining: () -> Unit
) {
    HomeMainScreen(
        onNavigateToWordTraining = onNavigateToWordTraining,
        onNavigateToGrammarTraining = onNavigateToGrammarTraining,
        onNavigateToQuestionTraining = onNavigateToQuestionTraining
    )
}
