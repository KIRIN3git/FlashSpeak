package com.kirin3.data.firebase

/**
 * Firebase Firestore の "words" コレクション受取用 Entity (DTO)
 */
data class FirebaseWordsEntity(
    val english: String = "",
    val japanese: String = "",
    val description: String = ""
)
