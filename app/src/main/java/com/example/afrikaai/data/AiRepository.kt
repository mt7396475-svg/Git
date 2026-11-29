package com.example.afrikaai.data

import android.graphics.Bitmap
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

data class TranslationResponse(
    val translation: String,
    val phonetic: String,
    val culturalNote: String,
    val exampleSentence: String,
    val exampleMeaning: String,
    val confidence: String,
    val uncertaintyNote: String
)

object AiRepository {
    private const val TAG = "AiRepository"
    private const val MODEL_NAME = "gemini-3.5-flash-lite"

    private val translationSchema = Schema.obj(
        properties = mapOf(
            "translation" to Schema.string(description = "Translated text"),
            "phonetic" to Schema.string(description = "Phonetic transcription"),
            "culturalNote" to Schema.string(description = "Brief cultural note"),
            "exampleSentence" to Schema.string(description = "Example sentence in target language"),
            "exampleMeaning" to Schema.string(description = "Meaning of the example sentence"),
            "confidence" to Schema.enumeration(
                values = listOf("high", "medium", "uncertain"),
                description = "Confidence level"
            ),
            "uncertaintyNote" to Schema.string(description = "Brief uncertainty note if uncertain")
        )
    )

    private val translateModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = translationSchema
            },
            systemInstruction = content {
                text("African linguist & translator. Return strictly valid JSON matching requested keys.")
            }
        )
    }

    private val exploreModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            systemInstruction = content {
                text("AFRIKA AI. Max 3 very brief lines.")
            }
        )
    }

    private fun getSystemInstruction(focus: String, hasImage: Boolean): String {
        val vision = if (hasImage) " Image jointe : analyse et réponds brièvement." else ""
        return when (focus) {
            "Étudiant" -> "AFRIKA AI (Mode Étudiant). Réponds en français simple et très court (4 à 5 étapes max, sans blabla).$vision"
            "Entrepreneur" -> "AFRIKA AI (Mode Entrepreneur). Réponse courte et directe (4 à 5 points max, montants en FCFA).$vision"
            else -> "AFRIKA AI (focus: $focus). Reply in the user's language in 3 to 5 very concise lines, no filler.$vision"
        }
    }

    suspend fun ask(
        message: String,
        focus: String,
        history: List<Pair<String, String>>,
        bitmap: Bitmap? = null
    ): String {
        return withTimeout(60_000L) {
            try {
                val askModel = Firebase.ai.generativeModel(
                    modelName = MODEL_NAME,
                    systemInstruction = content {
                        text(getSystemInstruction(focus, bitmap != null))
                    }
                )

                val contents = mutableListOf<Content>()
                for ((role, text) in history.takeLast(6)) {
                    val geminiRole = if (role == "user") "user" else "model"
                    contents.add(content(geminiRole) { text(text) })
                }

                val promptText = if (message.isNotBlank()) message else "Analyse cette image."
                contents.add(content("user") {
                    if (bitmap != null) {
                        image(bitmap)
                    }
                    text(promptText)
                })

                val response = askModel.generateContent(contents)
                response.text?.trim() ?: "Aucune réponse générée."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Ask generation failed", e)
                throw e
            }
        }
    }

    suspend fun translate(text: String, sourceLang: String, targetLang: String): TranslationResponse {
        return withTimeout(60_000L) {
            try {
                val involvesBambara = sourceLang == "Bambara" || targetLang == "Bambara"
                val prompt = """Translate $sourceLang -> $targetLang. Keep every field very concise (1 short sentence max).
${if (involvesBambara) "BAMBARA: use readable Latin orthography (ɛ, ɔ, ɲ, ŋ). If uncertain, set confidence='medium' or 'uncertain' with a brief uncertaintyNote." else "Set confidence='high'."}
Text: "$text"
Return JSON with keys: translation, phonetic, culturalNote, exampleSentence, exampleMeaning, confidence, uncertaintyNote."""

                val response = translateModel.generateContent(prompt)
                val jsonStr = response.text?.trim() ?: throw IllegalStateException("Empty response")
                val json = JSONObject(jsonStr)
                TranslationResponse(
                    translation = json.optString("translation", ""),
                    phonetic = json.optString("phonetic", ""),
                    culturalNote = json.optString("culturalNote", ""),
                    exampleSentence = json.optString("exampleSentence", ""),
                    exampleMeaning = json.optString("exampleMeaning", ""),
                    confidence = json.optString("confidence", "high"),
                    uncertaintyNote = json.optString("uncertaintyNote", "")
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Translate failed", e)
                throw e
            }
        }
    }

    suspend fun exploreInsight(title: String, region: String, question: String?): String {
        return withTimeout(60_000L) {
            try {
                val prompt = if (!question.isNullOrBlank()) {
                    "\"$title\" ($region): ${question.trim()}"
                } else {
                    "3 ultra-short bullets on \"$title\" ($region): cultural role, place, 1 local term."
                }
                val response = exploreModel.generateContent(prompt)
                response.text?.trim() ?: "No insight available right now."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Explore insight failed", e)
                throw e
            }
        }
    }
}
