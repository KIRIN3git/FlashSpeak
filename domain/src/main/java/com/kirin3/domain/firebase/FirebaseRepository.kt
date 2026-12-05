package com.kirin3.domain.firebase

import com.kirin3.domain.word.GetWordsResult

/**
 * Firebase との通信・データ取得を担当する Repository インターフェース
 */
interface FirebaseRepository {
    /**
     * 単語一覧を取得する
     */
    suspend fun getWords(): GetWordsResult
}
