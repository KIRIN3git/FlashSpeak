package com.kirin3.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

/**
 * Room Database の "words" テーブル操作 Dao
 */
@Dao
interface WordDao {
    @Query("SELECT * FROM words")
    suspend fun getAllWords(): List<WordRoomEntity>

    @Query("SELECT * FROM words WHERE id = :id")
    suspend fun getWordById(id: String): WordRoomEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateWords(words: List<WordRoomEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateWord(word: WordRoomEntity)
}
