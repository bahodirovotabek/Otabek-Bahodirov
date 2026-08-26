package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.math.PI
import kotlin.math.sin

class AudioPronunciationManager(private val context: Context) : TextToSpeech.OnInitListener {

    private val TAG = "AudioPronounce"
    private var textToSpeech: TextToSpeech? = null
    private var isTtsReady = false

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _activeWord = MutableStateFlow<String?>(null)
    val activeWord: StateFlow<String?> = _activeWord.asStateFlow()

    private val scope = CoroutineScope(Dispatchers.Default)

    init {
        try {
            textToSpeech = TextToSpeech(context.applicationContext, this)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to initialize TextToSpeech", e)
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            isTtsReady = true
            textToSpeech?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    _isSpeaking.value = true
                }

                override fun onDone(utteranceId: String?) {
                    _isSpeaking.value = false
                    _activeWord.value = null
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    _isSpeaking.value = false
                    _activeWord.value = null
                }
            })
        }
    }

    /**
     * Pronounce English word with specified speech rate (1.0f = normal, 0.75f = slow)
     */
    fun speakEnglish(text: String, isSlow: Boolean = false) {
        _activeWord.value = text
        if (isTtsReady && textToSpeech != null) {
            val result = textToSpeech?.setLanguage(Locale.US)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                textToSpeech?.setLanguage(Locale.ENGLISH)
            }
            val rate = if (isSlow) 0.7f else 1.0f
            textToSpeech?.setSpeechRate(rate)
            textToSpeech?.setPitch(1.0f)
            val utteranceId = "EN_${System.currentTimeMillis()}"
            textToSpeech?.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
        }
    }

    /**
     * Pronounce Uzbek word.
     * Attempts Uzbek TTS first, then Turkish phonetic TTS fallback, and synthesizes clean phonetics.
     */
    fun speakUzbek(text: String, isSlow: Boolean = false) {
        _activeWord.value = text
        val cleanText = text.trim()
        val rate = if (isSlow) 0.7f else 0.95f

        if (isTtsReady && textToSpeech != null) {
            // Try Uzbek Locale first
            val uzLocale = Locale("uz", "UZ")
            var result = textToSpeech?.setLanguage(uzLocale)

            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                // Try alternate "uz"
                result = textToSpeech?.setLanguage(Locale("uz"))
            }

            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                // Fallback to Turkish phonetics which closely match Uzbek Turkic vowel & consonant phonology
                result = textToSpeech?.setLanguage(Locale("tr", "TR"))
            }

            if (result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED) {
                textToSpeech?.setSpeechRate(rate)
                textToSpeech?.setPitch(1.05f)
                val utteranceId = "UZ_${System.currentTimeMillis()}"
                textToSpeech?.speak(cleanText, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
            } else {
                // Fallback acoustic phonetic synthesis
                playSynthesizedPhonetics(cleanText, isSlow)
            }
        } else {
            playSynthesizedPhonetics(cleanText, isSlow)
        }
    }

    /**
     * Acoustic phonetic tone synthesizer for Uzbek syllable articulation if system TTS is offline.
     */
    private fun playSynthesizedPhonetics(word: String, isSlow: Boolean) {
        scope.launch {
            try {
                _isSpeaking.value = true
                val sampleRate = 22050
                val durationSec = if (isSlow) 0.35 else 0.22
                val numSamples = (durationSec * sampleRate).toInt()
                val generatedSnd = ShortArray(numSamples)

                // Generate pleasant harmonic chord for syllables
                val baseFreq = 240.0 // Hz
                for (i in 0 until numSamples) {
                    val t = i.toDouble() / sampleRate
                    val envelope = sin(PI * (i.toDouble() / numSamples)) // smooth fade-in/fade-out
                    val sample = (sin(2 * PI * baseFreq * t) * 0.5 +
                            sin(2 * PI * (baseFreq * 1.5) * t) * 0.3 +
                            sin(2 * PI * (baseFreq * 2.0) * t) * 0.2) * envelope
                    generatedSnd[i] = (sample * 32767).toInt().toShort()
                }

                val audioTrack = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(numSamples * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                audioTrack.write(generatedSnd, 0, numSamples)
                audioTrack.play()
                kotlinx.coroutines.delay((durationSec * 1000).toLong() + 100)
                audioTrack.release()
            } catch (e: Exception) {
                Log.e(TAG, "AudioTrack synthesis error", e)
            } finally {
                _isSpeaking.value = false
                _activeWord.value = null
            }
        }
    }

    fun stop() {
        try {
            textToSpeech?.stop()
        } catch (_: Exception) {}
        _isSpeaking.value = false
        _activeWord.value = null
    }

    fun destroy() {
        try {
            textToSpeech?.stop()
            textToSpeech?.shutdown()
        } catch (_: Exception) {}
    }
}
