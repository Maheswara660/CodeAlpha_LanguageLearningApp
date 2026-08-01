package com.maheswara660.lingora.util

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

class TtsManager(context: Context) : TextToSpeech.OnInitListener {

    private var speechRate: Float = 0.9f
    private var tts: TextToSpeech? = null
    private var isInitialized = false

    init {
        tts = TextToSpeech(context.applicationContext, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            isInitialized = true
            tts?.setSpeechRate(speechRate)
            Log.d("TtsManager", "TextToSpeech initialized successfully.")
        } else {
            isInitialized = false
            Log.e("TtsManager", "TextToSpeech initialization failed with status: $status")
        }
    }

    fun speak(text: String, languageName: String = "Spanish") {
        if (!isInitialized || tts == null) {
            Log.w("TtsManager", "TTS is not initialized yet.")
            return
        }

        val locale = when (languageName.lowercase()) {
            "spanish" -> Locale("es", "ES")
            "french" -> Locale.FRANCE
            "german" -> Locale.GERMANY
            "italian" -> Locale.ITALY
            "english" -> Locale.US
            else -> Locale("es", "ES")
        }

        val result = tts?.setLanguage(locale)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            // Fallback to English if exact locale voice data isn't installed
            tts?.language = Locale.US
        }

        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "lingora_tts_${System.currentTimeMillis()}")
    }

    fun setSpeechRate(rate: Float) {
        speechRate = rate
        tts?.setSpeechRate(rate)
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        isInitialized = false
    }
}
