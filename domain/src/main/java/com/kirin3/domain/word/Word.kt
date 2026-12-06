package com.kirin3.domain.word

/**
 * 単語の Domain Model
 */
data class Word(
    val id: String,
    val english: String,
    val japanese: String,
    /** 補足説明 */
    val description: String = "",
    /** 復習頻度 */
    val reviewFrequency: ReviewFrequency = ReviewFrequency.LOW,
    /** お気に入り判定 */
    val isFavorite: Boolean = false,
    /** 更新日時 (Firebase サーバータイムスタンプ / ミリ秒) - 必須 */
    val updateAt: Long
) {
    companion object {
        /**
         * ファクトリーメソッド: Firebase から取得した ID とデータから Word を生成する
         */
        fun createFromFirebase(
            id: String,
            english: String,
            japanese: String,
            description: String,
            updateAt: Long
        ): Word {
            return Word(
                id = id,
                english = english,
                japanese = japanese,
                description = description,
                reviewFrequency = ReviewFrequency.LOW,
                isFavorite = false,
                updateAt = updateAt
            )
        }
    }
}
