package com.example.amtspost.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.amtspost.data.Repository
import com.example.amtspost.data.local.model.dao.Analysis
import com.example.amtspost.data.local.model.dao.Deadline
import com.example.amtspost.data.local.model.dao.Letter
import com.example.amtspost.data.local.model.dao.Todo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class DetailViewModel : ViewModel() {
    val letter = MutableStateFlow<Letter?>(null)
    val analysis = MutableStateFlow<Analysis?>(null)
    val deadlines = MutableStateFlow<List<Deadline>>(emptyList())
    val todos = MutableStateFlow<List<Todo>>(emptyList())

    fun loadLetter(letterId: Int) {
        viewModelScope.launch {
            val l = Repository.getLetterById(letterId)
            letter.value = l
            val a = Repository.query { l?.analysis }
            analysis.value = a
            deadlines.value = Repository.query { a?.deadlines?.toList() ?: emptyList() }
            todos.value = Repository.query { a?.todos?.toList() ?: emptyList() }
        }
    }

    fun toggleTodo(todo: Todo, checked: Boolean) {
        viewModelScope.launch {
            Repository.query { todo.isCompleted = checked }
            todos.value = Repository.query { analysis.value?.todos?.toList() ?: emptyList() }
        }
    }

    fun deleteLetter(onDeleted: () -> Unit) {
        viewModelScope.launch {
            letter.value?.let {
                Repository.query { it.delete() }
                onDeleted()
            }
        }
    }

    fun updateTitle(newTitle: String) {
        viewModelScope.launch {
            letter.value?.let {
                Repository.updateTitle(it, newTitle)
                letter.value = Repository.getLetterById(it.id.value)
            }
        }
    }
}