package com.example.amtspost.data.local

import com.example.amtspost.data.local.model.dao.Letter

interface LetterAPI {
    fun <T> query(statement: () -> T): T
    fun getAllLetters(userId: Int): List<Letter>
    fun saveLetter(title: String, explanation: String, deadlines: List<String>, todos: List<String>): Letter
    fun deleteLetter(letter: Letter)
    fun getLetterById(id: Int): Letter?
    fun getNextDeadline(letterId: Int): String?
    fun getOpenTodosCount(userId: Int): Int
    fun getNearestDeadline(userId: Int): Pair<String, String>?
    fun updateTitle(letter: Letter, newTitle: String)
}