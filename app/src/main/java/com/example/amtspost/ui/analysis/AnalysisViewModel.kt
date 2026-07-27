package com.example.amtspost.ui.analysis

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.amtspost.data.Repository
import com.example.amtspost.data.openai.OpenAIResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class AnalysisViewModel : ViewModel() {
    val saved = MutableStateFlow(false)
    val error = MutableStateFlow<String?>(null)

    val rawResult = OpenAIResult.result ?: "Kein Ergebnis gefunden."
    val titel = extractTitel(rawResult)
    val erklarung = extractSection(rawResult, "1.").removeFirstLine()
    val fristen = extractSection(rawResult, "2.").removeFirstLine()
    val todos = extractSection(rawResult, "3.").removeFirstLine()

    fun saveLetter() {
        viewModelScope.launch {
            try {
                Repository.query {
                    Repository.saveLetter(
                        title = titel.ifBlank { "Amtsschreiben vom ${java.time.LocalDate.now()}" },
                        explanation = erklarung,
                        deadlines = fristen.lines().filter { it.isNotBlank() },
                        todos = todos.lines().filter { it.isNotBlank() }
                    )
                }
                saved.value = true
            } catch (_: Exception) {
                error.value = "Speichern fehlgeschlagen"
            }
        }
    }

    private fun extractSection(text: String, marker: String): String {
        val lines = text.lines()
        val startIndex = lines.indexOfFirst { it.trimStart().startsWith(marker) }
        if (startIndex == -1) return text
        val result = StringBuilder()
        for (i in startIndex until lines.size) {
            val line = lines[i]
            if (i != startIndex && (line.trimStart().startsWith("1.") ||
                        line.trimStart().startsWith("2.") ||
                        line.trimStart().startsWith("3."))
            ) break
            result.appendLine(line)
        }
        return result.toString().trim()
    }

    private fun extractTitel(text: String): String {
        val line = text.lines().firstOrNull { it.startsWith("TITEL:") }
        return line?.removePrefix("TITEL:")?.trim() ?: ""
    }

    private fun String.removeFirstLine(): String {
        return lines().drop(1).joinToString("\n").trim()
    }
}