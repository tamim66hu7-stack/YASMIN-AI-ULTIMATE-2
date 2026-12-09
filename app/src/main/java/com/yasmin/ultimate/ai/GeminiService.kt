package com.yasmin.ultimate.ai

import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import kotlinx.coroutines.flow.collect

class GeminiService {

    private val model by lazy {
        Firebase.ai(backend = GenerativeBackend.googleAI())
            .generativeModel("gemini-4-hydrogen")
    }

    suspend fun askStream(
        question: String,
        onChunk: (String) -> Unit
    ): String {
        return try {
            val fullResponse = StringBuilder()

            model.generateContentStream(question).collect { chunk ->
                val text = chunk.text.orEmpty()

                if (text.isNotEmpty()) {
                    fullResponse.append(text)
                    onChunk(text)
                }
            }

            fullResponse.toString().ifBlank {
                "দুঃখিত, কোনো উত্তর পাওয়া যায়নি।"
            }

        } catch (error: Exception) {
            "Gemini সংযোগে সমস্যা: ${error.localizedMessage ?: "অজানা সমস্যা"}"
        }
    }
}