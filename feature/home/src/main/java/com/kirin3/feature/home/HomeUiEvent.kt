package com.kirin3.feature.home

/**
 * ViewModel から View (Screen) へ伝える一時的なUIイベント
 */
sealed interface HomeUiEvent {
    /** 復習開始画面への遷移 */
    data object NavigateToReview : HomeUiEvent
}
