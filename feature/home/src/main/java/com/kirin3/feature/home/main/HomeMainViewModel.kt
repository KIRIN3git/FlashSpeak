package com.kirin3.feature.home.main

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kirin3.domain.firebase.FirebaseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Home メイン画面の ViewModel
 */
class HomeMainViewModel(
    private val firebaseRepository: FirebaseRepository
) : ViewModel(), DefaultLifecycleObserver {

    private val _uiState = MutableStateFlow<HomeMainUiState>(HomeMainUiState.Loading)
    val uiState: StateFlow<HomeMainUiState> = _uiState.asStateFlow()

    override fun onStart(owner: LifecycleOwner) {
        super.onStart(owner)
        load()
    }

    /**
     * データ取得処理
     */
    fun load() {
        _uiState.value = HomeMainUiState.Loading

        viewModelScope.launch {
            firebaseRepository.getWords()

            val dummyModel = HomeMainUiModel(
                todayReviewCount = 5,
                totalLearningCount = 12,
                hasUnfetchedQuestions = true
            )
            transitionToContents(dummyModel)
        }
    }

    /**
     * 問題文を取得タップ時（Firebase API からの差分更新）
     */
    fun onClickFetchQuestions() {
        viewModelScope.launch {
            updateContentsState { contents ->
                contents.copy(
                    uiModel = contents.uiModel.copy(hasUnfetchedQuestions = false)
                )
            }
        }
    }

    /**
     * Loading -> Contents 状態遷移ガード (Fail-Fast)
     */
    private fun transitionToContents(uiModel: HomeMainUiModel) {
        _uiState.update { current ->
            when (current) {
                is HomeMainUiState.Loading -> {
                    HomeMainUiState.Contents(uiModel = uiModel)
                }
                else -> error("Loading 状態からのみ Contents へ遷移可能です。currentState=$current")
            }
        }
    }

    /**
     * Contents 状態更新ガード (Fail-Fast)
     */
    private fun updateContentsState(
        transform: (HomeMainUiState.Contents) -> HomeMainUiState.Contents
    ) {
        _uiState.update { current ->
            when (current) {
                is HomeMainUiState.Contents -> transform(current)
                else -> error("あり得ない状態変化です。currentState=$current")
            }
        }
    }
}
