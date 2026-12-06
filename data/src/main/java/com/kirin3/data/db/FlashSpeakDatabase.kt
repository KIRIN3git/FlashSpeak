package com.kirin3.data.db

import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * FlashSpeak アプリの Room Database
 */
@Database(
    entities = [WordRoomEntity::class],
    version = 1,
    exportSchema = false
)
abstract class FlashSpeakDatabase : RoomDatabase() {
    abstract fun wordDao(): WordDao
}
