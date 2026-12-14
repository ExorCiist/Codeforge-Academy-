package com.example.speech

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

class AcademySpeechManager(context: Context) {

    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())

    @Volatile
    private var isReleased = false

    private var textToSpeech: TextToSpeech? = null
    private var speechRecognizer: SpeechRecognizer? = null

    private val _isTtsReady = MutableStateFlow(false)
    val isTtsReady: StateFlow<Boolean> = _isTtsReady.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _liveTranscript = MutableStateFlow("")
    val liveTranscript: StateFlow<String> = _liveTranscript.asStateFlow()

    private val _speechStatusMessage = MutableStateFlow<String?>(null)
    val speechStatusMessage: StateFlow<String?> = _speechStatusMessage.asStateFlow()

    val isSpeechRecognitionAvailable: Boolean
        get() = try {
            SpeechRecognizer.isRecognitionAvailable(appContext)
        } catch (_: Exception) {
            false
        }

    init {
        initTextToSpeech()
    }

    private fun initTextToSpeech() {
        try {
            textToSpeech = TextToSpeech(appContext) { status ->
                if (isReleased) return@TextToSpeech
                if (status == TextToSpeech.SUCCESS) {
                    val tts = textToSpeech ?: return@TextToSpeech
                    try {
                        val indianEnglish = Locale("en", "IN")
                        val hindiIndia = Locale("hi", "IN")

                        val enInResult = tts.setLanguage(indianEnglish)
                        if (enInResult == TextToSpeech.LANG_MISSING_DATA || enInResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                            val hiResult = tts.setLanguage(hindiIndia)
                            if (hiResult == TextToSpeech.LANG_MISSING_DATA || hiResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                                tts.setLanguage(Locale.US)
                            }
                        }
                        tts.setSpeechRate(0.95f)
                        tts.setPitch(1.0f)
                        tts.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                            override fun onStart(utteranceId: String?) {
                                if (!isReleased) _isSpeaking.value = true
                            }

                            override fun onDone(utteranceId: String?) {
                                if (!isReleased) _isSpeaking.value = false
                            }

                            @Deprecated("Deprecated in Java")
                            override fun onError(utteranceId: String?) {
                                if (!isReleased) _isSpeaking.value = false
                            }

                            override fun onError(utteranceId: String?, errorCode: Int) {
                                if (!isReleased) _isSpeaking.value = false
                            }
                        })
                        _isTtsReady.value = true
                    } catch (_: Exception) {
                        _isTtsReady.value = false
                    }
                } else {
                    _isTtsReady.value = false
                }
            }
        } catch (_: Exception) {
            _isTtsReady.value = false
        }
    }

    fun speak(text: String) {
        if (isReleased || text.isBlank()) return
        stopListening()
        val tts = textToSpeech
        if (tts != null && _isTtsReady.value) {
            try {
                val utteranceId = UUID.randomUUID().toString()
                tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
            } catch (_: Exception) {
                _isSpeaking.value = false
            }
        }
    }

    fun stopSpeaking() {
        try {
            textToSpeech?.stop()
        } catch (_: Exception) {
        }
        _isSpeaking.value = false
    }

    fun clearTranscript() {
        _liveTranscript.value = ""
        _speechStatusMessage.value = null
    }

    fun startListening(onResultUpdated: (String) -> Unit) {
        if (isReleased) return
        stopSpeaking()
        mainHandler.post {
            if (isReleased) return@post
            if (!isSpeechRecognitionAvailable) {
                _isListening.value = false
                _speechStatusMessage.value =
                    "Is device par Google Speech service available nahi hai — neeche Text Box mein apna Hinglish jawab likh kar check karo!"
                return@post
            }

            try {
                speechRecognizer?.destroy()
                speechRecognizer = SpeechRecognizer.createSpeechRecognizer(appContext).apply {
                    setRecognitionListener(object : RecognitionListener {
                        override fun onReadyForSpeech(params: Bundle?) {
                            if (isReleased) return
                            _isListening.value = true
                            _speechStatusMessage.value = "Sun raha hoon... Hinglish ya English mein bolo!"
                        }

                        override fun onBeginningOfSpeech() {
                            if (!isReleased) _isListening.value = true
                        }

                        override fun onRmsChanged(rmsdB: Float) = Unit
                        override fun onBufferReceived(buffer: ByteArray?) = Unit

                        override fun onEndOfSpeech() {
                            if (!isReleased) _isListening.value = false
                        }

                        override fun onError(error: Int) {
                            if (isReleased) return
                            _isListening.value = false
                            _speechStatusMessage.value = when (error) {
                                SpeechRecognizer.ERROR_NO_MATCH ->
                                    "Awaaz saaf nahi sunayi di — Mic dobara dabao ya neeche type karo."
                                SpeechRecognizer.ERROR_SPEECH_TIMEOUT ->
                                    "Kuch sunayi nahi diya — Mic dabao aur thoda zor se bolo!"
                                SpeechRecognizer.ERROR_AUDIO ->
                                    "Microphone busy hai — neeche Text Box use kar sakte ho."
                                SpeechRecognizer.ERROR_NETWORK,
                                SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
                                    "Offline mode mein Speech server nahi mila — neeche Text Box mein type karo!"
                                SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS ->
                                    "Mic permission allow karo, ya neeche Text Box mein type karo."
                                else ->
                                    "Voice input mein thodi dikkat aayi — dobara try karo ya Text Box mein likho."
                            }
                        }

                        override fun onResults(results: Bundle?) {
                            if (isReleased) return
                            _isListening.value = false
                            val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                            val bestText = matches?.firstOrNull().orEmpty()
                            if (bestText.isNotBlank()) {
                                _liveTranscript.value = bestText
                                _speechStatusMessage.value = "Awaaz record ho gayi! Ab 'Jawab Check Karo' dabao."
                                onResultUpdated(bestText)
                            }
                        }

                        override fun onPartialResults(partialResults: Bundle?) {
                            if (isReleased) return
                            val partial = partialResults
                                ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                                ?.firstOrNull()
                                .orEmpty()
                            if (partial.isNotBlank()) {
                                _liveTranscript.value = partial
                                onResultUpdated(partial)
                            }
                        }

                        override fun onEvent(eventType: Int, params: Bundle?) = Unit
                    })
                }

                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                    putExtra(
                        RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                        RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                    )
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-IN")
                    putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                    putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
                }

                _speechStatusMessage.value = "Mic start ho raha hai..."
                speechRecognizer?.startListening(intent)
            } catch (_: Exception) {
                _isListening.value = false
                _speechStatusMessage.value =
                    "Mic start nahi ho paya — neeche Text Box mein apna jawab type kar sakte ho!"
            }
        }
    }

    fun stopListening() {
        if (isReleased) return
        mainHandler.post {
            try {
                speechRecognizer?.stopListening()
            } catch (_: Exception) {
            }
            _isListening.value = false
        }
    }

    fun release() {
        isReleased = true
        stopSpeaking()
        try {
            textToSpeech?.shutdown()
        } catch (_: Exception) {
        }
        textToSpeech = null
        mainHandler.removeCallbacksAndMessages(null)
        mainHandler.post {
            try {
                speechRecognizer?.destroy()
            } catch (_: Exception) {
            }
            speechRecognizer = null
        }
    }
}
