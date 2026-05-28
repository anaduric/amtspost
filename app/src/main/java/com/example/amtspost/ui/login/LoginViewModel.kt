package com.example.amtspost.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.amtspost.data.Repository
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
            if (user != null) {
                success.value = true
            } else {
                error.value = true
            }
        }
    }
}