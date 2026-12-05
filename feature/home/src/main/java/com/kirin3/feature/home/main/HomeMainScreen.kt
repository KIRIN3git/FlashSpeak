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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kirin3.data.firebase.FirebaseRepositoryImpl

/**
 * Home メイン画面の Screen (接続・ViewModel宣言・State収集・状態分岐層)
 */
@Composable
fun HomeMainScreen(
    onNavigateToWordTraining: () -> Unit,
    onNavigateToGrammarTraining: () -> Unit,
    onNavigateToQuestionTraining: () -> Unit,
    viewModel: HomeMainViewModel = viewModel {
        HomeMainViewModel(firebaseRepository = FirebaseRepositoryImpl())
    }
) {
    val lifecycleOwner = LocalLifecycleOwner.current

    // 1. Screen で uiState を宣言・収集 (collectAsStateWithLifecycle による委譲プロパティ)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // 2. DisposableEffect (LifecycleObserver 登録)
    DisposableEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.addObserver(viewModel)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(viewModel)
        }
    }

    // 3. 委譲プロパティへのスマートキャスト制限を回避するため when (val state = uiState) を使用
    when (val state = uiState) {
        is HomeMainUiState.Loading -> {
            HomeMainLoadingLayout()
        }

        is HomeMainUiState.Contents -> {
            HomeMainContentsLayout(
                uiModel = state.uiModel,
                onClickWordTraining = onNavigateToWordTraining,
                onClickGrammarTraining = onNavigateToGrammarTraining,
                onClickQuestionTraining = onNavigateToQuestionTraining,
                onClickFetchQuestions = viewModel::onClickFetchQuestions
            )
        }

        is HomeMainUiState.Error -> {
            HomeMainErrorLayout(
                message = state.message
            )
        }
    }
}

/** 1. ローディング描画用 Layout */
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

/** 2. コンテンツ描画用 Layout */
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

            OutlinedButton(
                onClick = onClickFetchQuestions,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("問題文を取得（Firebase同期）")
            }
        }
    }
}

/** 3. エラー描画用 Layout */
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
