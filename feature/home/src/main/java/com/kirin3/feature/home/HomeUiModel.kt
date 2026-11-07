package com.kirin3.feature.home

/**
 * Home 画面の UI 表示用データ
 */
data class HomeUiModel(
    /** 今日の復習件数 */
    val todayReviewCount: Int,
    /** 総学習項目数 */
    val totalLearningCount: Int
)
