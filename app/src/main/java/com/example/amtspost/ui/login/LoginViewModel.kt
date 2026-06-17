package com.example.amtspost.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.amtspost.data.Repository
import com.example.amtspost.data.remote.CurrentSession
import com.example.amtspost.data.remote.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    val success = MutableStateFlow(false)
    val error = MutableStateFlow(false)
    val registerSuccess = MutableStateFlow(false)

    fun register(user: User) {
        viewModelScope.launch {
            Repository.register(user)
            registerSuccess.value = true
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val user = Repository.login(email, password)
            if (user != null) {
                CurrentSession.user = user
                success.value = true
            } else {
                error.value = true
            }
        }
    }
}