package com.example.amtspost.data.openai

import android.graphics.Bitmap
import android.util.Base64
import android.util.Log
import com.example.amtspost.BuildConfig
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import java.io.ByteArrayOutputStream

@Suppress("JSON_FORMAT_REDUNDANT")
class OpenAIService {

    private val client = HttpClient(Android) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    suspend fun analyzeBrief(bitmap: Bitmap, language: String): String {
        val base64Image = bitmapToBase64(bitmap)

        val languageInstruction = when (language) {
            "EN" -> "IMPORTANT: You MUST answer entirely in English. Do not use any German words."
            "SR" -> "VAŽNO: Ceo odgovor MORA biti na srpskom jeziku. Ne koristiti nemački jezik ni u jednoj reči."
            else -> "Antworte auf Deutsch."
        }

        val prompt = "Du bist ein Experte für österreichische Behördenbriefe. Analysiere diesen Brief und antworte NUR in diesem exakten Format ohne Markdown, ohne Sternchen, ohne Bindestriche:\n\nTITEL: [Ein kurzer Titel für den Brief, max 5 Wörter]\n\n1. Erklärung\n[Max 3-4 kurze Sätze in einfacher Sprache]\n\n2. Fristen\n[Jede Frist auf einer eigenen Zeile, Format: Datum - Beschreibung]\n\n3. To-Dos\n[Jede Aufgabe auf einer eigenen Zeile, kurz und konkret]\n\n$languageInstruction"
        Log.d("AMTSPOST", "Prompt Sprache: $languageInstruction")
        Log.d("AMTSPOST", "Prompt Ende: ${prompt.takeLast(50)}")
        val promptJson = Json.encodeToString(prompt)

        val jsonBody = """
            {
                "model": "gpt-4.1-mini",
                "max_tokens": 1000,
                "messages": [
                    {
                        "role": "user",
                        "content": [
                            {
                                "type": "text",
                                "text": $promptJson
                            },
                            {
                                "type": "image_url",
                                "image_url": {
                                    "url": "data:image/jpeg;base64,$base64Image"
                                }
                            }
                        ]
                    }
                ]
            }
        """.trimIndent()

        val response = client.post("https://api.openai.com/v1/chat/completions") {
            contentType(ContentType.Application.Json)
            header("Authorization", "Bearer ${BuildConfig.OPENAI_API_KEY}")
            setBody(jsonBody)
        }

        val rawBody = response.bodyAsText()
        Log.d("AMTSPOST", "OpenAI Response: $rawBody")

        val parsed = Json { ignoreUnknownKeys = true }.decodeFromString<OpenAIResponse>(rawBody)
        return parsed.choices.first().message.content
    }

    private fun bitmapToBase64(bitmap: Bitmap): String {
        val outputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, outputStream)
        return Base64.encodeToString(outputStream.toByteArray(), Base64.NO_WRAP)
    }
}