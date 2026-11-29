package com.kirin3.feature.home.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LocalLifecycleOwner

/**
 * Home メイン画面の Screen (接続・状態分岐層)
 */
@Composable
fun HomeMainScreen(
    uiState: HomeMainUiState,
    viewModel: HomeMainViewModel,
    onNavigateToWordTraining: () -> Unit,
    onNavigateToGrammarTraining: () -> Unit,
    onNavigateToQuestionTraining: () -> Unit
) {
    val lifecycleOwner = LocalLifecycleOwner.current

    // DisposableEffect (Lifecycle 登録) は Screen の責務
    DisposableEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.addObserver(viewModel)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(viewModel)
        }
    }

    // 現場ルール: Screen 内で UiState の状態に応じてそれぞれの Layout に分岐呼び出しする！
    when (uiState) {
        is HomeMainUiState.Loading -> {
            HomeMainLoadingLayout()
        }

        is HomeMainUiState.Contents -> {
            HomeMainContentsLayout(
                uiModel = uiState.uiModel,
                onClickWordTraining = onNavigateToWordTraining,
                onClickGrammarTraining = onNavigateToGrammarTraining,
                onClickQuestionTraining = onNavigateToQuestionTraining,
                onClickFetchQuestions = viewModel::onClickFetchQuestions
            )
        }

        is HomeMainUiState.Error -> {
            HomeMainErrorLayout(
                message = uiState.message
            )
        }
    }
}

/**
 * 1. ローディング表示用 Layout
 */
@Composable
private fun HomeMainLoadingLayout() {
    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    }
}

/**
 * 2. コンテンツ表示用 Layout (確実な uiModel だけを受け取って描画)
 */
@Composable
private fun HomeMainContentsLayout(
    uiModel: HomeMainUiModel,
    onClickWordTraining: () -> Unit,
    onClickGrammarTraining: () -> Unit,
    onClickQuestionTraining: () -> Unit,
    onClickFetchQuestions: () -> Unit
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // 未取得問題がある場合の警告カード
            if (uiModel.hasUnfetchedQuestions) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp)
                ) {
                    Text(
                        text = "⚠️ 未取得の新しい問題があります。「問題文を取得」を押してください。",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            // 学習状況表示
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${uiModel.todayReviewCount}件",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text("今日の復習", style = MaterialTheme.typography.labelMedium)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${uiModel.totalLearningCount}件",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text("総学習項目", style = MaterialTheme.typography.labelMedium)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // トレーニングボタン群
            Button(
                onClick = onClickWordTraining,
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("単語トレーニングを開始")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onClickGrammarTraining,
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("文法トレーニングを開始")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onClickQuestionTraining,
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("質問トレーニングを開始")
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 問題文を取得ボタン
            OutlinedButton(
                onClick = onClickFetchQuestions,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("問題文を取得（Firebase同期）")
            }
        }
    }
}

/**
 * 3. エラー表示用 Layout
 */
@Composable
private fun HomeMainErrorLayout(
    message: String
) {
    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}
