package com.kirin3.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.kirin3.domain.word.ReviewFrequency
import com.kirin3.domain.word.Word

/**
 * Room Database 用の "words" テーブル Entity
 */
@Entity(tableName = "words")
data class WordRoomEntity(
    @PrimaryKey
    val id: String,
    val english: String,
    val japanese: String,
    val description: String = "",
    val reviewFrequency: String = "LOW",
    val isFavorite: Boolean = false,
    val updateAt: Long
) {
    /**
     * Room Entity ➔ Domain Model (Word) への変換
     */
    fun toDomain(): Word {
        return Word(
            id = id,
            english = english,
            japanese = japanese,
            description = description,
            reviewFrequency = try {
                ReviewFrequency.valueOf(reviewFrequency)
            } catch (e: Exception) {
                ReviewFrequency.LOW
            },
            isFavorite = isFavorite,
            updateAt = updateAt
        )
    }

    companion object {
        /**
         * Domain Model (Word) ➔ Room Entity への変換
         */
        fun fromDomain(word: Word): WordRoomEntity {
            return WordRoomEntity(
                id = word.id,
                english = word.english,
                japanese = word.japanese,
                description = word.description,
                reviewFrequency = word.reviewFrequency.name,
                isFavorite = word.isFavorite,
                updateAt = word.updateAt
            )
        }
    }
}
