package com.kirin3.domain.db

import com.kirin3.domain.word.GetWordsResult
import com.kirin3.domain.word.Word

/**
 * ローカル DB (Room) とのデータ取得・保存・差分更新を担当する Repository インターフェース
 */
interface DbRepository {
    /**
     * Room DB から単語一覧を取得する
     */
    suspend fun getWords(): GetWordsResult

    /**
     * Firebase 等から取得した単語リストを Room DB に保存・差分更新する
     * (同一IDの場合は updateAt を確認し、新しいデータのみ上書き更新)
     */
    suspend fun saveWords(words: List<Word>): Boolean
}
