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

class OpenAIService {

    private val client = HttpClient(Android) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    suspend fun analyzeBrief(bitmap: Bitmap, language: String): String {
        val base64Image = bitmapToBase64(bitmap)

        val languageInstruction = when (language) {
            "EN" -> "Answer in English."
            else -> "Antworte auf Deutsch."
        }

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
                        "text": "Du bist ein Experte für österreichische Behördenbriefe. Analysiere diesen Brief und gib mir: 1. Eine einfache Erklärung was dieser Brief bedeutet 2. Wichtige Fristen oder Deadlines 3. Was ich als nächstes tun muss $languageInstruction"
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