package com.example.amtspost.ui.scan

import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.amtspost.data.openai.AnalysisResult
import com.example.amtspost.data.openai.OpenAIService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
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

    fun analyzeBrief(language: String) {
        val bitmap = selectedBitmap.value ?: return
        viewModelScope.launch {
            isLoading.value = true
            try {
                Log.d("AMTSPOST", "Starte Analyse...")
                val response = openAIService.analyzeBrief(bitmap, language)
                Log.d("AMTSPOST", "Antwort: $response")
                AnalysisResult.result = response
                result.value = response
            } catch (e: Exception) {
                Log.e("AMTSPOST", "Fehler: ${e.message}", e)
                error.value = "Analyse fehlgeschlagen. Bitte versuche es erneut."
            } finally {
                isLoading.value = false
            }
        }
    }
}