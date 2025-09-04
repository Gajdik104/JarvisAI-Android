package com.example.jarvis

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

class ChatGptClient(private val context: Context) {
    // IMPORTANT: For safety, call your own backend that holds the OpenAI key.
    // This sample shows a simple POST to a hypothetical backend endpoint.
    suspend fun query(prompt: String): String = withContext(Dispatchers.IO) {
        val backend = "https://your-backend.example.com/jarvis/query" // <-- replace
        val url = URL(backend)
        val conn = url.openConnection() as HttpURLConnection
        conn.requestMethod = "POST"
        conn.doOutput = true
        conn.setRequestProperty("Content-Type", "application/json")
        val body = "{\"prompt\": \"" + prompt.replace(""", "\\"") + "\"}"
        conn.outputStream.use { it.write(body.toByteArray()) }
        val res = conn.inputStream.bufferedReader().readText()
        // In a real backend you would return only the assistant text.
        res
    }
}
