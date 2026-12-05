package com.kirin3.feature.home.word

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * 単語トレーニング画面の Screen Composable (描画層)
 */
@Composable
fun HomeWordTrainingScreen(
    onNavigateBack: () -> Unit
) {
    var isAnswerVisible by remember { mutableStateOf(false) }
    var isJudged by remember { mutableStateOf(false) }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "🎯 単語トレーニング",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "りんご",
                style = MaterialTheme.typography.headlineLarge
            )

            Spacer(modifier = Modifier.height(24.dp))

            if (isAnswerVisible) {
                Text(
                    text = "解答: apple",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(24.dp))

                if (!isJudged) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedButton(onClick = { isJudged = true }) {
                            Text("❌ 不正解")
                        }
                        Button(onClick = { isJudged = true }) {
                            Text("⭕ 正解")
                        }
                    }
                } else {
                    Button(
                        onClick = {
                            isAnswerVisible = false
                            isJudged = false
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("NEXT ➔")
                    }
                }
            } else {
                Button(
                    onClick = { isAnswerVisible = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("解答を表示")
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedButton(onClick = onNavigateBack) {
                Text("トレーニングを終了する")
            }
        }
    }
}
