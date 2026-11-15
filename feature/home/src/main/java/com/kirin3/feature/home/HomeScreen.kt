package com.kirin3.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle

/**
 * Home 画面の接続層 (Screen)
 */
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onNavigateToReview: () -> Unit
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // 1. ViewModel に DefaultLifecycleObserver を登録する
    DisposableEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.addObserver(viewModel)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(viewModel)
        }
    }

    // 2. UiState 内の UiEvent を観察し、LaunchedEffect で消費する (現場スタイル！)
    (uiState as? HomeUiState.Contents)?.uiEvent?.let { event ->
        LaunchedEffect(event) {
            when (event) {
                HomeUiEvent.NavigateToReview -> {
                    onNavigateToReview()
                }
            }
            // イベント処理完了後に消費して null に戻す
            viewModel.consumeUiEvent(event)
        }
    }

    // 3. レイアウトへ描画を委譲する
    HomeLayout(
        uiState = uiState,
        onClickStartReview = viewModel::onClickStartReview
    )
}

/**
 * Home 画面のレイアウト (描画層: private Composable)
 */
@Composable
private fun HomeLayout(
    uiState: HomeUiState,
    onClickStartReview: () -> Unit
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            when (uiState) {
                is HomeUiState.Loading -> {
                    CircularProgressIndicator()
                }

                is HomeUiState.Contents -> {
                    val model = uiState.uiModel
                    Text(
                        text = "今日の復習件数: ${model.todayReviewCount}件",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "総学習項目数: ${model.totalLearningCount}件",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = onClickStartReview) {
                        Text(text = "復習を開始する")
                    }
                }

                is HomeUiState.Error -> {
                    Text(
                        text = uiState.message,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
