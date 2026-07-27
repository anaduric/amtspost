package com.example.amtspost.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.amtspost.data.Repository
import com.example.amtspost.data.remote.CurrentSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class SettingsViewModel : ViewModel() {
    val currentLanguage = MutableStateFlow(CurrentSession.user?.language ?: "DE")
    val saved = MutableStateFlow(false)
    val passwordSaved = MutableStateFlow(false)
    val passwordError = MutableStateFlow<String?>(null)

    fun updateLanguage(language: String) {
        viewModelScope.launch {
            val userId = CurrentSession.user?.id ?: return@launch
            Repository.updateLanguage(userId, language)
            CurrentSession.user = CurrentSession.user?.copy(language = language)
            currentLanguage.value = language
            saved.value = true
        }
    }

    fun updatePassword(newPassword: String, confirmPassword: String) {
        if (newPassword != confirmPassword) {
            passwordError.value = "Passwörter stimmen nicht überein"
            return
        }
        if (newPassword.length < 6) {
            passwordError.value = "Passwort muss mindestens 6 Zeichen haben"
            return
        }
        viewModelScope.launch {
            val userId = CurrentSession.user?.id ?: return@launch
            Repository.updatePassword(userId, newPassword)
            CurrentSession.user = CurrentSession.user?.copy(password = newPassword)
            passwordSaved.value = true
        }
    }

    fun logout(onLoggedOut: () -> Unit) {
        CurrentSession.user = null
        onLoggedOut()
    }
}