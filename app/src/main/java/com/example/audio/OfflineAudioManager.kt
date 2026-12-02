package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.SoundPool
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

data class SpeechRequest(
    val text: String,
    val locale: Locale,
    val assetPath: String
)

class OfflineAudioManager(private val context: Context) {

    private var tts: TextToSpeech? = null
    private var ttsReady: Boolean = false
    private var hasOfflineEnglish: Boolean = false
    private var hasOfflineHindi: Boolean = false

    private var lessonPlayer: MediaPlayer? = null
    private var bgmPlayer: MediaPlayer? = null

    private val soundPool: SoundPool
    private val sfxIds = mutableMapOf<String, Int>()

    private var slowSpeech: Boolean = true
    private var bgmEnabled: Boolean = false
    private var lastRequest: SpeechRequest? = null

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _isPaused = MutableStateFlow(false)
    val isPaused: StateFlow<Boolean> = _isPaused.asStateFlow()

    private val _offlineVoiceSummary = MutableStateFlow("Local Offline Audio Ready")
    val offlineVoiceSummary: StateFlow<String> = _offlineVoiceSummary.asStateFlow()

    init {
        val attrs = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        soundPool = SoundPool.Builder()
            .setMaxStreams(4)
            .setAudioAttributes(attrs)
            .build()

        preloadSfx("correct", "audio/sfx_correct.ogg")
        preloadSfx("hint", "audio/sfx_gentle_hint.ogg")
        preloadSfx("pop", "audio/sfx_pop.ogg")
        preloadSfx("star", "audio/sfx_star.ogg")
        preloadSfx("tap", "audio/sfx_tap.ogg")
        preloadSfx("celebration", "audio/sfx_celebration.ogg")

        initOfflineTts()
    }

    private fun preloadSfx(key: String, assetPath: String) {
        try {
            context.assets.openFd(assetPath).use { afd ->
                val id = soundPool.load(afd, 1)
                sfxIds[key] = id
            }
        } catch (_: Exception) {
        }
    }

    private fun initOfflineTts() {
        try {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    ttsReady = true
                    detectOfflineVoices()
                    configureTtsListener()
                }
            }
        } catch (_: Exception) {
            ttsReady = false
        }
    }

    private fun detectOfflineVoices() {
        val engine = tts ?: return
        try {
            val voices = engine.voices ?: emptySet()
            hasOfflineEnglish = voices.any {
                it.locale.language == "en" && !it.isNetworkConnectionRequired
            }
            hasOfflineHindi = voices.any {
                it.locale.language == "hi" && !it.isNetworkConnectionRequired
            }
            val details = buildList {
                add("Bundled Audio Assets")
                if (hasOfflineEnglish) add("Offline English Voice")
                if (hasOfflineHindi) add("Offline Hindi Voice")
            }.joinToString(" + ")
            _offlineVoiceSummary.value = details
        } catch (_: Exception) {
            _offlineVoiceSummary.value = "Bundled Offline Audio Assets"
        }
    }

    private fun configureTtsListener() {
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                _isSpeaking.value = true
                _isPaused.value = false
            }

            override fun onDone(utteranceId: String?) {
                _isSpeaking.value = false
                _isPaused.value = false
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                _isSpeaking.value = false
                _isPaused.value = false
            }
        })
    }

    fun setSlowSpeech(slow: Boolean) {
        slowSpeech = slow
    }

    fun setBackgroundMusicEnabled(enabled: Boolean) {
        bgmEnabled = enabled
        if (enabled) {
            startBgm()
        } else {
            stopBgm()
        }
    }

    private fun startBgm() {
        if (bgmPlayer != null) {
            try {
                if (bgmPlayer?.isPlaying == false) bgmPlayer?.start()
            } catch (_: Exception) {
            }
            return
        }
        try {
            val player = MediaPlayer()
            player.setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build()
            )
            context.assets.openFd("audio/bgm_meadow.ogg").use { afd ->
                player.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
            }
            player.isLooping = true
            player.setVolume(0.22f, 0.22f)
            player.prepare()
            player.start()
            bgmPlayer = player
        } catch (_: Exception) {
        }
    }

    private fun stopBgm() {
        try {
            bgmPlayer?.stop()
            bgmPlayer?.release()
        } catch (_: Exception) {
        }
        bgmPlayer = null
    }

    fun playSfx(key: String) {
        val id = sfxIds[key] ?: return
        try {
            soundPool.play(id, 0.85f, 0.85f, 1, 0, 1.0f)
        } catch (_: Exception) {
        }
    }

    @Synchronized
    fun stopLessonAudio() {
        try {
            tts?.stop()
        } catch (_: Exception) {
        }
        try {
            lessonPlayer?.stop()
        } catch (_: Exception) {
        }
        try {
            lessonPlayer?.release()
        } catch (_: Exception) {
        }
        lessonPlayer = null
        _isSpeaking.value = false
        _isPaused.value = false
    }

    @Synchronized
    fun speakEnglish(text: String, assetPath: String) {
        playLessonInternal(SpeechRequest(text, Locale.US, assetPath))
    }

    @Synchronized
    fun speakHindi(text: String, assetPath: String) {
        playLessonInternal(SpeechRequest(text, Locale("hi", "IN"), assetPath))
    }

    @Synchronized
    fun replayLast() {
        val req = lastRequest ?: return
        playLessonInternal(req)
    }

    @Synchronized
    fun togglePauseResume() {
        val player = lessonPlayer
        if (player != null) {
            try {
                if (player.isPlaying) {
                    player.pause()
                    _isPaused.value = true
                    _isSpeaking.value = false
                    return
                } else if (_isPaused.value) {
                    player.start()
                    _isPaused.value = false
                    _isSpeaking.value = true
                    return
                }
            } catch (_: Exception) {
            }
        }
        if (_isSpeaking.value) {
            try {
                tts?.stop()
            } catch (_: Exception) {
            }
            _isSpeaking.value = false
            _isPaused.value = true
        } else if (_isPaused.value) {
            replayLast()
        } else {
            replayLast()
        }
    }

    private fun playLessonInternal(request: SpeechRequest) {
        stopLessonAudio()
        lastRequest = request

        val isHindi = request.locale.language == "hi"
        val canUseOfflineTts = ttsReady && if (isHindi) hasOfflineHindi else hasOfflineEnglish

        if (canUseOfflineTts) {
            val engine = tts
            if (engine != null) {
                try {
                    val offlineVoice = engine.voices?.firstOrNull {
                        it.locale.language == request.locale.language && !it.isNetworkConnectionRequired
                    }
                    if (offlineVoice != null) {
                        engine.voice = offlineVoice
                    } else {
                        engine.language = request.locale
                    }
                    engine.setSpeechRate(if (slowSpeech) 0.78f else 0.95f)
                    engine.setPitch(1.10f)

                    val params = Bundle().apply {
                        putString(TextToSpeech.Engine.KEY_FEATURE_NETWORK_SYNTHESIS, "false")
                    }
                    val utteranceId = UUID.randomUUID().toString()
                    _isSpeaking.value = true
                    _isPaused.value = false
                    val result = engine.speak(request.text, TextToSpeech.QUEUE_FLUSH, params, utteranceId)
                    if (result == TextToSpeech.SUCCESS) {
                        return
                    }
                } catch (_: Exception) {
                }
            }
        }

        // Guaranteed offline bundled local .ogg playback
        playBundledAsset(request.assetPath)
    }

    private fun playBundledAsset(assetPath: String) {
        try {
            val player = MediaPlayer()
            player.setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
            )
            context.assets.openFd(assetPath).use { afd ->
                player.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
            }
            player.setOnCompletionListener {
                _isSpeaking.value = false
                _isPaused.value = false
                try {
                    it.release()
                } catch (_: Exception) {
                }
                if (lessonPlayer == it) lessonPlayer = null
            }
            player.prepare()
            lessonPlayer = player
            _isSpeaking.value = true
            _isPaused.value = false
            player.start()
        } catch (_: Exception) {
            _isSpeaking.value = false
            _isPaused.value = false
        }
    }

    fun release() {
        stopLessonAudio()
        stopBgm()
        try {
            soundPool.release()
        } catch (_: Exception) {
        }
        try {
            tts?.shutdown()
        } catch (_: Exception) {
        }
        tts = null
    }
}
