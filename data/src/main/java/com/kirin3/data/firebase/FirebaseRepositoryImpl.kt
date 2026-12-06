package com.kirin3.data.firebase

import com.google.firebase.firestore.FirebaseFirestore
import com.kirin3.domain.firebase.FirebaseRepository
import com.kirin3.domain.word.DomainError
import com.kirin3.domain.word.GetWordsResult
import com.kirin3.domain.word.Word
import kotlinx.coroutines.tasks.await

/**
 * FirebaseRepository の実装クラス
 */
class FirebaseRepositoryImpl : FirebaseRepository {

    override suspend fun getWords(): GetWordsResult {
        return try {
            val db = FirebaseFirestore.getInstance()

            val snapshot = db.collection("words").get().await()

            val wordsList = snapshot.documents.map { document ->
                val entity = document.toObject(FirebaseWordsEntity::class.java)
                    ?: error("Firebase ドキュメントの解析に失敗しました。docId=${document.id}")

                // 現場ルール: 必須項目 (english, japanese, updateAt) が欠損している場合はデフォルト値で補完せず即落とす！
                val english = checkNotNull(document.getString("english")) {
                    "Firebase データ不整合エラー: english が存在しません。docId=${document.id}"
                }
                val japanese = checkNotNull(document.getString("japanese")) {
                    "Firebase データ不整合エラー: japanese が存在しません。docId=${document.id}"
                }
                val updateAtTimestamp = checkNotNull(document.getTimestamp("updateAt")) {
                    "Firebase データ不整合エラー: updateAt タイムスタンプが存在しません。docId=${document.id}"
                }

                Word.createFromFirebase(
                    id = document.id,
                    english = english,
                    japanese = japanese,
                    description = entity.description,
                    updateAt = updateAtTimestamp.toDate().time
                )
            }
            GetWordsResult.Success(words = wordsList)
        } catch (e: Exception) {
            GetWordsResult.Failure(error = DomainError.Network)
        }
    }
}
