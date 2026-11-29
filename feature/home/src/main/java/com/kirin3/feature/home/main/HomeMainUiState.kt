package com.kirin3.feature.home.main

/**
 * Home メイン画面の状態 (Single Source of Truth)
 */
sealed interface HomeMainUiState {
    /** 読み込み中 */
    data object Loading : HomeMainUiState

    /** コンテンツ表示 */
    data class Contents(
        val uiModel: HomeMainUiModel
    ) : HomeMainUiState

    /** エラー表示 */
    data class Error(
        val message: String
    ) : HomeMainUiState
}
