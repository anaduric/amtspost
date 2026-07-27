package com.example.amtspost.data.remote

import com.google.firebase.Firebase
import com.google.firebase.firestore.dataObjects
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await

class UserRemoteDataSource : UserAPI {
    private val db = Firebase.firestore.collection("users")

    override val users: Flow<List<User>> = db.dataObjects<User>()

    override suspend fun register(user: User) {
        db.add(user).await()
    }

    override suspend fun login(email: String, password: String): User? {
        return db.whereEqualTo("email", email)
            .whereEqualTo("password", password)
            .get().await()
            .toObjects(User::class.java)
            .firstOrNull()
    }

    override suspend fun updateLanguage(userId: String, language: String) {
        db.document(userId).update("language", language).await()
    }

    override suspend fun getCurrentUser(email: String, password: String): User? {
        return db.whereEqualTo("email", email)
            .whereEqualTo("password", password)
            .get().await()
            .toObjects(User::class.java)
            .firstOrNull()
    }

    override suspend fun updatePassword(userId: String, newPassword: String) {
        db.document(userId).update("password", newPassword).await()
    }
}