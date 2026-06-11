package com.example.amtspost.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.amtspost.data.Repository
import com.example.amtspost.data.local.model.dao.Letter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    val letters = MutableStateFlow<List<Letter>>(emptyList())

    init {
        loadLetters()
    }

    fun loadLetters() {
        viewModelScope.launch {
            letters.value = Repository.getAllLetters()
        }
    }
}