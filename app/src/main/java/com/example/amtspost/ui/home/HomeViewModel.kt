package com.example.amtspost.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.amtspost.data.Repository
import com.example.amtspost.data.local.model.dao.Letter
import com.example.amtspost.data.remote.CurrentSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    val letters = MutableStateFlow<List<Letter>>(emptyList())
    val deadlines = MutableStateFlow<Map<Int, String?>>(emptyMap())
    val openTodosCount = MutableStateFlow(0)
    val nearestDeadline = MutableStateFlow<Pair<String, String>?>(null)

    init {
        loadLetters()
    }

    fun loadLetters() {
        viewModelScope.launch {
            val userId = CurrentSession.user?.id?.hashCode() ?: 0
            letters.value = Repository.getAllLetters(userId)
            deadlines.value = letters.value.associate { letter ->
                letter.id.value to Repository.getNextDeadline(letter.id.value)
            }
            openTodosCount.value = Repository.getOpenTodosCount(userId)
            nearestDeadline.value = Repository.getNearestDeadline(userId)
        }
    }
}