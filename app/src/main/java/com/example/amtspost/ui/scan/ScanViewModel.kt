package com.example.amtspost.ui.scan

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.amtspost.data.openai.OpenAIResult
import com.example.amtspost.data.openai.OpenAIService
import com.example.amtspost.data.remote.CurrentSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class ScanViewModel : ViewModel() {
    private val openAIService = OpenAIService()

    val selectedBitmap = MutableStateFlow<Bitmap?>(null)
    val isLoading = MutableStateFlow(false)
    val result = MutableStateFlow<String?>(null)
    val error = MutableStateFlow<String?>(null)

    fun onImageSelected(bitmap: Bitmap) {
        selectedBitmap.value = bitmap
        result.value = null
        error.value = null
    }

    fun clearResult() {
        result.value = null
    }

    fun analyzeBrief() {
        val bitmap = selectedBitmap.value ?: return
        val language = CurrentSession.user?.language ?: "DE"
        viewModelScope.launch {
            isLoading.value = true
            try {
                val response = openAIService.analyzeBrief(bitmap, language)
                OpenAIResult.result = response
                result.value = response
            } catch (e: Exception) {
                error.value = "Analyse fehlgeschlagen. Bitte versuche es erneut."
            } finally {
                isLoading.value = false
            }
        }
    }
}