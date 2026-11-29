package com.kirin3.feature.home.main

/**
 * Home メイン画面の UI 表示用データ
 */
data class HomeMainUiModel(
    /** 今日の復習件数 */
    val todayReviewCount: Int,
    /** 総学習項目数 */
    val totalLearningCount: Int,
    /** 未取得の問題が存在するか（警告表示用） */
    val hasUnfetchedQuestions: Boolean = false
)
