package com.example.amtspost.ui.login

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.amtspost.data.Repository
import com.example.amtspost.data.remote.CurrentSession
import com.example.amtspost.data.remote.User
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow

class LoginViewModel : ViewModel() {
    val success = MutableStateFlow(false)
    val error = MutableStateFlow(false)

    fun register(user: User) {
        viewModelScope.launch {
            Repository.register(user)
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val user = Repository.login(email, password)
            Log.d("AMTSPOST", "User nach Login: $user")
            if (user != null) {
                CurrentSession.user = user
                Log.d("AMTSPOST", "CurrentSession Sprache: ${CurrentSession.user?.language}")
                success.value = true
            } else {
                error.value = true
            }
        }
    }
}