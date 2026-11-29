package com.kirin3.feature.home.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kirin3.data.word.WordRepositoryImpl
import kotlinx.serialization.Serializable

/** Home メイン画面を識別する Route */
@Serializable
data object HomeMainRoute

/**
 * Route 層 Composable
 *
 * 責務:
 * - ViewModel の生成・取得 (現場ルール: Route層で ViewModel を生成)
 * - uiState の呼び出し (collect)
 * - Screen への受け渡し
 */
@Composable
fun HomeMainRoute(
    onNavigateToWordTraining: () -> Unit,
    onNavigateToGrammarTraining: () -> Unit,
    onNavigateToQuestionTraining: () -> Unit
) {
    // 現場ルール: Route 層の内部で ViewModel を生成・取得する (将来的に hiltViewModel() に置換)
    val viewModel: HomeMainViewModel = viewModel {
        HomeMainViewModel(wordRepository = WordRepositoryImpl())
    }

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
