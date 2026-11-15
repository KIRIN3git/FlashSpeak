package com.kirin3.flashspeak.navigation

import com.kirin3.feature.home.HomeRoute

/**
 * 5タブ ボトムナビゲーションの目的地定義
 */
enum class TopLevelDestination(
    val label: String,
    val route: Any
) {
    /** ホーム */
    HOME(
        label = "ホーム",
        route = HomeRoute
    ),
    /** 英文 */
    ENGLISH(
        label = "英文",
        route = "english_route"
    ),
    /** 文法 */
    GRAMMAR(
        label = "文法",
        route = "grammar_route"
    ),
    /** 単語 */
    WORD(
        label = "単語",
        route = "word_route"
    ),
    /** 設定 */
    SETTINGS(
        label = "設定",
        route = "settings_route"
    )
}
