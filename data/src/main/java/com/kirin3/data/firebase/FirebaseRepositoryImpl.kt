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
                val entity = document.toObject(FirebaseWordsEntity::class.java) ?: FirebaseWordsEntity()

                Word.createFromFirebase(
                    id = document.id,
                    english = entity.english,
                    japanese = entity.japanese,
                    description = entity.description
                )
            }
            GetWordsResult.Success(words = wordsList)
        } catch (e: Exception) {
            GetWordsResult.Failure(error = DomainError.Network)
        }
    }
}
