package com.kirin3.feature.home

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kirin3.domain.word.WordRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Home 画面の ViewModel
 */
class HomeViewModel(
    private val wordRepository: WordRepository
) : ViewModel(), DefaultLifecycleObserver {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    override fun onStart(owner: LifecycleOwner) {
        super.onStart(owner)
        load()
    }

    /**
     * データ取得処理
     */
    fun load() {
        _uiState.value = HomeUiState.Loading

        viewModelScope.launch {
            // 現時点ではダミーデータを設定
            val dummyModel = HomeUiModel(
                todayReviewCount = 5,
                totalLearningCount = 12
            )
            // ガード関数を通して Loading -> Contents へ安全に遷移
            transitionToContents(dummyModel)
        }
    }

    /**
     * ユーザー操作：復習開始タップ
     */
    fun onClickStartReview() {
        updateContentsState { contents ->
            contents.updateUiEvent(HomeUiEvent.NavigateToReview)
        }
    }

    /**
     * UI側（Screen/LaunchedEffect）でイベント処理後に呼び出され、イベントを消費（nullに戻す）する
     */
    fun consumeUiEvent(event: HomeUiEvent) {
        updateContentsState { contents ->
            if (contents.uiEvent == event) {
                contents.updateUiEvent(null)
            } else {
                contents
            }
        }
    }

    /**
     * Loading 状態から Contents 状態への安全な遷移ガード
     */
    private fun transitionToContents(uiModel: HomeUiModel) {
        _uiState.update { current ->
            when (current) {
                is HomeUiState.Loading -> {
                    HomeUiState.Contents(uiModel = uiModel)
                }
                else -> {
                    error("Loading 状態からのみ Contents へ遷移可能です。currentState=$current")
                }
            }
        }
    }

    /**
     * Contents 状態時のみ更新（それ以外の状態からの更新は例外をスローして即落とす厳格ガード）
     */
    private fun updateContentsState(
        transform: (HomeUiState.Contents) -> HomeUiState.Contents
    ) {
        _uiState.update { current ->
            when (current) {
                is HomeUiState.Contents -> transform(current)
                else -> error("あり得ない状態変化です。currentState=$current")
            }
        }
    }
}
