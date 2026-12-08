package com.yasmin.ultimate.ai

import com.google.firebase.Firebase
import com.google.firebase.ai.ai

import com.google.firebase.ai.type.GenerativeBackend

class GeminiService {
    private val model by lazy {
        Firebase.ai(backend = GenerativeBackend.googleAI())
            .generativeModel("gemini-4-hydrogen")
    }

    suspend fun ask(question: String): String {
        return try {
            val response = model.generateContent(question)
            response.text ?: "দুঃখিত, কোনো উত্তর পাওয়া যায়নি।"
        } catch (error: Exception) {
            "Gemini সংযোগে সমস্যা: ${error.localizedMessage ?: "অজানা সমস্যা"}"
        }
    }
}
