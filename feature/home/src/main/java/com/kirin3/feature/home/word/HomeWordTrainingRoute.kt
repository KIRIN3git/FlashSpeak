package com.kirin3.feature.home.word

import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable

/**
 * 単語トレーニング画面を識別する Route (Home タブ内)
 */
@Serializable
data object HomeWordTrainingRoute

/**
 * 単語トレーニング画面の Route Composable (接続層)
 */
@Composable
fun HomeWordTrainingRoute(
    onNavigateBack: () -> Unit
) {
    HomeWordTrainingScreen(
        onNavigateBack = onNavigateBack
    )
}
