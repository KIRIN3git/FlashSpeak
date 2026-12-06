package com.kirin3.data.db

import com.kirin3.domain.db.DbRepository
import com.kirin3.domain.word.DomainError
import com.kirin3.domain.word.GetWordsResult
import com.kirin3.domain.word.Word

/**
 * DbRepository の実装クラス (Room DB 連携)
 */
class DbRepositoryImpl(
    private val wordDao: WordDao
) : DbRepository {

    override suspend fun getWords(): GetWordsResult {
        return try {
            val entities = wordDao.getAllWords()
            val wordsList = entities.map { it.toDomain() }
            GetWordsResult.Success(words = wordsList)
        } catch (e: Exception) {
            GetWordsResult.Failure(error = DomainError.Unknown)
        }
    }

    override suspend fun saveWords(words: List<Word>): Boolean {
        return try {
            val entitiesToInsert = mutableListOf<WordRoomEntity>()

            for (word in words) {
                val existingEntity = wordDao.getWordById(word.id)
                val newEntity = WordRoomEntity.fromDomain(word)

                if (existingEntity == null) {
                    // 新規問題ならそのまま追加
                    entitiesToInsert.add(newEntity)
                } else {
                    // 同一IDが存在する場合: updateAt タイムスタンプを比較し、新しいものだけ上書き
                    if (newEntity.updateAt >= existingEntity.updateAt) {
                        // ユーザーが設定したローカル属性 (reviewFrequency や isFavorite) を引き継いで上書き
                        val mergedEntity = newEntity.copy(
                            reviewFrequency = existingEntity.reviewFrequency,
                            isFavorite = existingEntity.isFavorite
                        )
                        entitiesToInsert.add(mergedEntity)
                    }
                }
            }

            wordDao.insertOrUpdateWords(entitiesToInsert)
            true
        } catch (e: Exception) {
            false
        }
    }
}
