package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.OfflineAudioManager
import com.example.data.CurriculumData
import com.example.data.CurriculumDataHindi
import com.example.data.ProgressRepository
import com.example.data.local.ProgressDatabase
import com.example.model.ColorItem
import com.example.model.EnglishLetter
import com.example.model.GameType
import com.example.model.HindiLetter
import com.example.model.NumberItem
import com.example.model.ProgressSnapshot
import com.example.model.ShapeItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MiniGameQuestion(
    val promptText: String,
    val promptHindi: String,
    val targetDisplay: String,
    val targetAudioText: String,
    val targetAudioAsset: String,
    val isHindiAudio: Boolean = false,
    val illustrationKey: String? = null,
    val options: List<String>,
    val correctOption: String,
    val gentleHint: String
)

data class PuzzleSlot(
    val expectedLetter: String,
    val isMissing: Boolean,
    val placedLetter: String? = null
)

data class PuzzleQuestion(
    val prompt: String,
    val slots: List<PuzzleSlot>,
    val bankLetters: List<String>,
    val audioText: String,
    val audioAsset: String
)

class BoloBeeViewModel(application: Application) : AndroidViewModel(application) {

    private val database = ProgressDatabase.getInstance(application)
    val repository = ProgressRepository(database.progressDao())
    val audioManager = OfflineAudioManager(application)

    val progress: StateFlow<ProgressSnapshot> = repository.progressFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ProgressSnapshot())

    val isSpeaking: StateFlow<Boolean> = audioManager.isSpeaking
    val isPaused: StateFlow<Boolean> = audioManager.isPaused
    val offlineVoiceSummary: StateFlow<String> = audioManager.offlineVoiceSummary

    private val _celebrationMessage = MutableStateFlow<String?>(null)
    val celebrationMessage: StateFlow<String?> = _celebrationMessage.asStateFlow()

    init {
        viewModelScope.launch {
            progress.collect { snap ->
                audioManager.setBackgroundMusicEnabled(snap.backgroundMusicEnabled)
                audioManager.setSlowSpeech(snap.slowSpeechEnabled)
            }
        }
    }

    fun playEnglishLetterFull(letter: EnglishLetter) {
        audioManager.speakEnglish(letter.fullSentence, letter.audioLetterAsset)
        viewModelScope.launch {
            repository.markEnglishLetterLearned(letter.id, "ABC • ${letter.uppercase} for ${letter.word}")
        }
    }

    fun playEnglishLetterName(letter: EnglishLetter) {
        audioManager.speakEnglish("Capital ${letter.uppercase}, small ${letter.lowercase}.", letter.audioLetterAsset)
        viewModelScope.launch {
            repository.markEnglishLetterLearned(letter.id, "ABC • Letter ${letter.uppercase}")
        }
    }

    fun playEnglishPhonics(letter: EnglishLetter) {
        audioManager.speakEnglish(letter.phonicsCue, letter.audioPhonicsAsset)
    }

    fun playEnglishWord(letter: EnglishLetter) {
        audioManager.speakEnglish("${letter.uppercase} is for ${letter.word}. ${letter.word}.", letter.audioLetterAsset)
    }

    fun playHindiLetter(letter: HindiLetter) {
        audioManager.speakHindi(letter.sentence, letter.audioAsset)
        viewModelScope.launch {
            repository.markHindiLetterLearned(letter.id, "हिंदी • ${letter.symbol} से ${letter.word}")
        }
    }

    fun playNumber(item: NumberItem) {
        audioManager.speakEnglish("${item.value}. ${item.englishWord}. ${item.value} ${item.objectLabel}.", item.audioAsset)
        viewModelScope.launch {
            repository.markNumberLearned(item.value, "Numbers • ${item.value} (${item.englishWord})")
        }
    }

    fun playColor(item: ColorItem) {
        audioManager.speakEnglish("${item.name}. ${item.exampleObject} is ${item.name}.", item.audioAsset)
        viewModelScope.launch {
            repository.recordLastLesson("Colors • ${item.name}")
        }
    }

    fun playShape(item: ShapeItem) {
        audioManager.speakEnglish("${item.name}. ${item.sidesText}.", item.audioAsset)
        viewModelScope.launch {
            repository.recordLastLesson("Shapes • ${item.name}")
        }
    }

    fun playTapSfx() {
        audioManager.playSfx("tap")
    }

    fun playPopSfx() {
        audioManager.playSfx("pop")
    }

    fun onCorrectAnswer(useHindiPraise: Boolean = false) {
        audioManager.playSfx("correct")
        val phrase = if (useHindiPraise) "बहुत अच्छा!" else "Great job!"
        val asset = if (useHindiPraise) "audio/reward_bahut_accha.ogg" else "audio/reward_great.ogg"
        if (useHindiPraise) {
            audioManager.speakHindi("बहुत अच्छा! शाबाश!", asset)
        } else {
            audioManager.speakEnglish("Great job! You earned a star!", asset)
        }
        _celebrationMessage.value = phrase
        viewModelScope.launch {
            repository.recordCorrectAnswer()
        }
    }

    fun onGentleHint() {
        audioManager.playSfx("hint")
    }

    fun onGameRoundFinished(gameType: GameType) {
        audioManager.playSfx("celebration")
        audioManager.speakEnglish("Awesome! You finished ${gameType.title}!", "audio/reward_great.ogg")
        viewModelScope.launch {
            repository.recordGameCompleted(gameType.title)
        }
    }

    fun clearCelebration() {
        _celebrationMessage.value = null
    }

    fun toggleBackgroundMusic(enabled: Boolean) {
        viewModelScope.launch {
            repository.setBackgroundMusicEnabled(enabled)
        }
    }

    fun toggleSlowSpeech(enabled: Boolean) {
        viewModelScope.launch {
            repository.setSlowSpeechEnabled(enabled)
        }
    }

    fun resetProgress() {
        audioManager.stopLessonAudio()
        viewModelScope.launch {
            repository.resetProgress()
        }
    }

    fun generateQuestions(gameType: GameType, count: Int = 10): List<MiniGameQuestion> {
        val letters = CurriculumData.englishAlphabet
        val hindiLetters = CurriculumDataHindi.allHindiLetters.filter { !it.word.contains("खाली") }

        return when (gameType) {
            GameType.FIND_LETTER -> {
                letters.shuffled().take(count).map { target ->
                    val distractors = letters.filter { it.uppercase != target.uppercase }
                        .shuffled()
                        .take(2)
                        .map { it.uppercase.toString() }
                    val options = (distractors + target.uppercase.toString()).shuffled()
                    MiniGameQuestion(
                        promptText = "Which letter starts ${target.word}?",
                        promptHindi = "${target.word} का पहला अक्षर चुनें",
                        targetDisplay = target.word,
                        targetAudioText = "Find the first letter for ${target.word}.",
                        targetAudioAsset = target.audioLetterAsset,
                        illustrationKey = target.illustrationKey,
                        options = options,
                        correctOption = target.uppercase.toString(),
                        gentleHint = "Try listening again! ${target.word} starts with ${target.phonicsSound}."
                    )
                }
            }

            GameType.MATCH_LETTER -> {
                letters.shuffled().take(count).map { target ->
                    val distractors = letters.filter { it.lowercase != target.lowercase }
                        .shuffled()
                        .take(2)
                        .map { it.lowercase.toString() }
                    val options = (distractors + target.lowercase.toString()).shuffled()
                    MiniGameQuestion(
                        promptText = "Match the small letter for ${target.uppercase}",
                        promptHindi = "${target.uppercase} का छोटा अक्षर मिलाएं",
                        targetDisplay = target.uppercase.toString(),
                        targetAudioText = "Match capital ${target.uppercase} with small ${target.lowercase}.",
                        targetAudioAsset = target.audioLetterAsset,
                        options = options,
                        correctOption = target.lowercase.toString(),
                        gentleHint = "Look closely at ${target.uppercase}. Find its small partner!"
                    )
                }
            }

            GameType.LISTEN_CHOOSE -> {
                val enCount = count / 2
                val hiCount = count - enCount
                val enQuestions = letters.shuffled().take(enCount).map { target ->
                    val distractors = letters.filter { it.uppercase != target.uppercase }
                        .shuffled().take(2).map { it.uppercase.toString() }
                    MiniGameQuestion(
                        promptText = "Listen & tap the letter!",
                        promptHindi = "सुनो और सही अक्षर चुनो!",
                        targetDisplay = "🔊",
                        targetAudioText = "Letter ${target.uppercase}. ${target.uppercase} for ${target.word}.",
                        targetAudioAsset = target.audioLetterAsset,
                        isHindiAudio = false,
                        options = (distractors + target.uppercase.toString()).shuffled(),
                        correctOption = target.uppercase.toString(),
                        gentleHint = "Tap the speaker to hear it slowly again!"
                    )
                }
                val hiQuestions = hindiLetters.shuffled().take(hiCount).map { target ->
                    val distractors = hindiLetters.filter { it.symbol != target.symbol }
                        .shuffled().take(2).map { it.symbol }
                    MiniGameQuestion(
                        promptText = "सुनो और हिंदी अक्षर चुनो!",
                        promptHindi = "Listen & pick the Hindi letter",
                        targetDisplay = "🔊",
                        targetAudioText = target.sentence,
                        targetAudioAsset = target.audioAsset,
                        isHindiAudio = true,
                        options = (distractors + target.symbol).shuffled(),
                        correctOption = target.symbol,
                        gentleHint = "फिर से सुनें: ${target.symbol} से ${target.word}!"
                    )
                }
                (enQuestions + hiQuestions).shuffled()
            }

            GameType.POP_LETTER -> {
                letters.shuffled().take(count).map { target ->
                    val distractors = letters.filter { it.uppercase != target.uppercase }
                        .shuffled()
                        .take(4)
                        .map { it.uppercase.toString() }
                    MiniGameQuestion(
                        promptText = "Pop bubble ${target.uppercase}!",
                        promptHindi = "अक्षर ${target.uppercase} वाला गुब्बारा फोड़ो!",
                        targetDisplay = target.uppercase.toString(),
                        targetAudioText = "Pop the letter ${target.uppercase}!",
                        targetAudioAsset = target.audioLetterAsset,
                        options = (distractors + target.uppercase.toString()).shuffled(),
                        correctOption = target.uppercase.toString(),
                        gentleHint = "Look for ${target.uppercase} floating on screen!"
                    )
                }
            }

            GameType.ALPHABET_PUZZLE -> emptyList()
        }
    }

    fun generatePuzzleQuestions(count: Int = 10): List<PuzzleQuestion> {
        val alphabet = CurriculumData.englishAlphabet
        val startIndices = (0..(alphabet.size - 4)).shuffled().take(count)
        return startIndices.map { startIdx ->
            val window = alphabet.subList(startIdx, startIdx + 4)
            val missingCount = if (startIdx % 2 == 0) 2 else 1
            val missingPositions = (0..3).shuffled().take(missingCount).toSet()
            val slots = window.mapIndexed { idx, letter ->
                PuzzleSlot(
                    expectedLetter = letter.uppercase.toString(),
                    isMissing = idx in missingPositions,
                    placedLetter = if (idx in missingPositions) null else letter.uppercase.toString()
                )
            }
            val missingLetters = slots.filter { it.isMissing }.map { it.expectedLetter }
            val extraDistractor = alphabet.filter { it.uppercase.toString() !in window.map { w -> w.uppercase.toString() } }
                .random().uppercase.toString()
            val bank = (missingLetters + extraDistractor).shuffled()
            val seqText = window.joinToString(", ") { it.uppercase.toString() }
            PuzzleQuestion(
                prompt = "Complete the ABC sequence!",
                slots = slots,
                bankLetters = bank,
                audioText = "Put the missing letters in order: $seqText",
                audioAsset = window.first().audioLetterAsset
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioManager.release()
    }
}
