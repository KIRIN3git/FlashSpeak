package com.kirin3.flashspeak.navigation

import com.kirin3.feature.home.HomeRoute

/**
 * 5タブ ボトムナビゲーションの目的地定義
 *
 * タブ順序: ホーム ➔ 単語 ➔ 文法 ➔ 文章 ➔ 設定
 */
enum class TopLevelDestination(
    val label: String,
    val route: Any
) {
    /** 1. ホーム */
    HOME(
        label = "ホーム",
        route = HomeRoute
    ),
    /** 2. 単語 */
    WORD(
        label = "単語",
        route = "word_list_route"
    ),
    /** 3. 文法 */
    GRAMMAR(
        label = "文法",
        route = "grammar_list_route"
    ),
    /** 4. 文章 */
    TEXT(
        label = "文章",
        route = "text_list_route"
    ),
    /** 5. 設定 */
    SETTINGS(
        label = "設定",
        route = "settings_route"
    )
}
