package com.example.amtspost.data.remote

import kotlinx.coroutines.flow.Flow

interface UserAPI {
    val users: Flow<List<User>>
    suspend fun register(user: User)
    suspend fun login(email: String, password: String): User?
}