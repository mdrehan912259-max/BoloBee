package com.example.model

enum class HindiCategory(val titleHindi: String, val titleEnglish: String) {
    SWAR("स्वर", "Vowels (अ–अः)"),
    VYANJAN("व्यंजन", "Consonants (क–ज्ञ)")
}

enum class GameType(
    val routeArg: String,
    val title: String,
    val hindiTitle: String,
    val subtitle: String,
    val accentHex: Long
) {
    FIND_LETTER(
        routeArg = "find_letter",
        title = "Find the Letter",
        hindiTitle = "अक्षर पहचानो",
        subtitle = "Look at the picture & pick its first letter",
        accentHex = 0xFFFF6B6B
    ),
    MATCH_LETTER(
        routeArg = "match_letter",
        title = "Match the Letter",
        hindiTitle = "सही जोड़ी बनाओ",
        subtitle = "Match capital letters with small letters",
        accentHex = 0xFF2EC4B6
    ),
    LISTEN_CHOOSE(
        routeArg = "listen_choose",
        title = "Listen & Choose",
        hindiTitle = "सुनो और चुनो",
        subtitle = "Hear the sound & tap the right letter",
        accentHex = 0xFF5B8DEF
    ),
    ALPHABET_PUZZLE(
        routeArg = "alphabet_puzzle",
        title = "Alphabet Puzzle",
        hindiTitle = "अक्षर पहेली",
        subtitle = "Drag or tap letters into their spot",
        accentHex = 0xFFFFB300
    ),
    POP_LETTER(
        routeArg = "pop_letter",
        title = "Pop the Letter",
        hindiTitle = "गुब्बारा फोड़ो",
        subtitle = "Pop the floating bubble with the right letter",
        accentHex = 0xFF9B5DE5
    );

    companion object {
        fun fromArg(arg: String?): GameType =
            entries.firstOrNull { it.routeArg == arg } ?: FIND_LETTER
    }
}

data class EnglishLetter(
    val id: String,
    val uppercase: Char,
    val lowercase: Char,
    val word: String,
    val phonicsSound: String,
    val phonicsCue: String,
    val fullSentence: String,
    val accentHex: Long,
    val illustrationKey: String,
    val audioLetterAsset: String,
    val audioPhonicsAsset: String
)

data class HindiLetter(
    val id: String,
    val index: Int,
    val symbol: String,
    val category: HindiCategory,
    val romanHint: String,
    val word: String,
    val sentence: String,
    val englishMeaning: String,
    val accentHex: Long,
    val illustrationKey: String,
    val audioAsset: String
)

data class NumberItem(
    val value: Int,
    val englishWord: String,
    val hindiWord: String,
    val objectLabel: String,
    val accentHex: Long,
    val audioAsset: String
)

data class ColorItem(
    val id: String,
    val name: String,
    val hindiName: String,
    val colorHex: Long,
    val onColorHex: Long,
    val exampleObject: String,
    val audioAsset: String
)

data class ShapeItem(
    val id: String,
    val name: String,
    val hindiName: String,
    val sidesText: String,
    val accentHex: Long,
    val audioAsset: String
)

data class ObjectMatchItem(
    val id: String,
    val name: String,
    val hindiName: String,
    val illustrationKey: String,
    val accentHex: Long
)

data class ProgressSnapshot(
    val learnedEnglishIds: Set<String> = emptySet(),
    val learnedHindiIds: Set<String> = emptySet(),
    val learnedNumberIds: Set<Int> = emptySet(),
    val gamesCompleted: Int = 0,
    val correctAnswers: Int = 0,
    val totalStars: Int = 0,
    val lastLessonCompleted: String = "Ready to start!",
    val backgroundMusicEnabled: Boolean = false,
    val slowSpeechEnabled: Boolean = true
) {
    val totalLettersLearned: Int
        get() = learnedEnglishIds.size + learnedHindiIds.size
}
