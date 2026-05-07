package com.example.amtspost.data.user

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

data class User(
    val email: String = "",
    val password: String = "",
    val language: String = "DE",
    val createdAt: Timestamp = Timestamp.now(),
    @DocumentId val id: String? = null
)
