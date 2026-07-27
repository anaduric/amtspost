package com.example.amtspost.data.remote

import kotlinx.coroutines.flow.Flow

interface UserAPI {
    val users: Flow<List<User>>
    suspend fun register(user: User)
    suspend fun login(email: String, password: String): User?
    suspend fun updateLanguage(userId: String, language: String)
    suspend fun getCurrentUser(email: String, password: String): User?
    suspend fun updatePassword(userId: String, newPassword: String)
}