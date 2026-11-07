package com.kirin3.feature.home

/**
 * Home 画面の状態 (Single Source of Truth)
 */
sealed interface HomeUiState {
    /** 読み込み中 */
    data object Loading : HomeUiState

    /** コンテンツ表示 */
    data class Contents(
        val uiModel: HomeUiModel,
        /** 一時的なUIイベント (Null許容) */
        val uiEvent: HomeUiEvent? = null
    ) : HomeUiState {
        /** UiEvent を更新する */
        fun updateUiEvent(event: HomeUiEvent?): Contents {
            return copy(uiEvent = event)
        }
    }

    /** エラー表示 */
    data class Error(
        val message: String
    ) : HomeUiState
}
