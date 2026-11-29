package com.kirin3.feature.home.word

import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable

/**
 * 単語トレーニング画面を識別する Route
 */
@Serializable
data object WordTrainingRoute

/**
 * 単語トレーニング画面の Route Composable (接続層)
 *
 * 責務:
 * - UI State の呼び出し・取得
 * - WordTrainingScreen への引き渡し
 */
@Composable
fun WordTrainingRoute(
    onNavigateBack: () -> Unit
) {
    WordTrainingScreen(
        onNavigateBack = onNavigateBack
    )
}
