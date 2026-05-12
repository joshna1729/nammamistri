package com.nammamistri.app.ai

import com.nammamistri.app.BuildConfig
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import javax.inject.Inject

interface GeminiApi {
    @POST("v1beta/models/gemini-1.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GeminiRequest,
    ): GeminiResponse
}

data class GeminiRequest(val contents: List<GeminiContent>)
data class GeminiContent(val parts: List<GeminiPart>)
data class GeminiPart(val text: String)
data class GeminiResponse(val candidates: List<GeminiCandidate> = emptyList())
data class GeminiCandidate(val content: GeminiContent? = null)

class GeminiClient @Inject constructor(
    private val api: GeminiApi
) {
    suspend fun askKannadaConstructionQuestion(question: String): String {
        if (BuildConfig.GEMINI_API_KEY.isBlank()) {
            return "Gemini API key ಸೇರಿಸಿಲ್ಲ. local.properties ನಲ್ಲಿ GEMINI_API_KEY ಹಾಕಿದರೆ AI ಚಾಟ್ ಕೆಲಸ ಮಾಡುತ್ತದೆ."
        }
        val prompt = """
            You are Namma-Mistri, a safe construction helper for rural Indian masons.
            Answer in simple Kannada. Give practical guidance, but refuse structural
            load design or unsafe engineering decisions and advise consulting an engineer.

            Question: $question
        """.trimIndent()
        val response = api.generateContent(
            apiKey = BuildConfig.GEMINI_API_KEY,
            request = GeminiRequest(listOf(GeminiContent(listOf(GeminiPart(prompt)))))
        )
        return response.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text
            ?: "ಕ್ಷಮಿಸಿ, ಉತ್ತರ ಸಿಗಲಿಲ್ಲ. ಮತ್ತೆ ಪ್ರಯತ್ನಿಸಿ."
    }
}
