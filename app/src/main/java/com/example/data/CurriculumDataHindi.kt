package com.example.data

import com.example.model.HindiCategory
import com.example.model.HindiLetter

object CurriculumDataHindi {

    val swarList: List<HindiLetter> = listOf(
        HindiLetter("HI_00", 0, "अ", HindiCategory.SWAR, "a", "अनार", "अ से अनार। अनार एक फल है।", "Pomegranate", 0xFFFF6B6B, "pomegranate", "audio/hi_00.ogg"),
        HindiLetter("HI_01", 1, "आ", HindiCategory.SWAR, "aa", "आम", "आ से आम। आम बहुत मीठा फल है।", "Mango", 0xFFFFB300, "mango", "audio/hi_01.ogg"),
        HindiLetter("HI_02", 2, "इ", HindiCategory.SWAR, "i", "इमली", "इ से इमली। इमली खट्टी होती है।", "Tamarind", 0xFF8D6E63, "tamarind", "audio/hi_02.ogg"),
        HindiLetter("HI_03", 3, "ई", HindiCategory.SWAR, "ee", "ईख", "ई से ईख। ईख से गुड़ और चीनी बनती है।", "Sugarcane", 0xFF4CAF50, "sugarcane", "audio/hi_03.ogg"),
        HindiLetter("HI_04", 4, "उ", HindiCategory.SWAR, "u", "उल्लू", "उ से उल्लू। उल्लू रात में जागता है।", "Owl", 0xFF795548, "owl", "audio/hi_04.ogg"),
        HindiLetter("HI_05", 5, "ऊ", HindiCategory.SWAR, "oo", "ऊन", "ऊ से ऊन। ऊन से गरम स्वेटर बनता है।", "Wool", 0xFFF15BB5, "wool", "audio/hi_05.ogg"),
        HindiLetter("HI_06", 6, "ऋ", HindiCategory.SWAR, "ri", "ऋषि", "ऋ से ऋषि। ऋषि ध्यान लगाते हैं।", "Sage", 0xFFFF9F1C, "sage", "audio/hi_06.ogg"),
        HindiLetter("HI_07", 7, "ए", HindiCategory.SWAR, "e", "एड़ी", "ए से एड़ी। एड़ी हमारे पैर में होती है।", "Heel", 0xFF5B8DEF, "heel", "audio/hi_07.ogg"),
        HindiLetter("HI_08", 8, "ऐ", HindiCategory.SWAR, "ai", "ऐनक", "ऐ से ऐनक। ऐनक आंखों पर लगाते हैं।", "Spectacles", 0xFF2EC4B6, "glasses", "audio/hi_08.ogg"),
        HindiLetter("HI_09", 9, "ओ", HindiCategory.SWAR, "o", "ओखली", "ओ से ओखली। ओखली में मसाले कूटते हैं।", "Mortar", 0xFF9B5DE5, "mortar", "audio/hi_09.ogg"),
        HindiLetter("HI_10", 10, "औ", HindiCategory.SWAR, "au", "औरत", "औ से औरत। माँ और दीदी हमें प्यार करती हैं।", "Woman", 0xFFE91E63, "woman", "audio/hi_10.ogg"),
        HindiLetter("HI_11", 11, "अं", HindiCategory.SWAR, "am", "अंगूर", "अं से अंगूर। अंगूर छोटे और मीठे होते हैं।", "Grapes", 0xFF7CB342, "grapes", "audio/hi_11.ogg"),
        HindiLetter("HI_12", 12, "अः", HindiCategory.SWAR, "aha", "अः खाली", "अः खाली। बच्चों बजाओ ताली!", "Clap!", 0xFFFFB300, "clap", "audio/hi_12.ogg")
    )

    val vyanjanList: List<HindiLetter> = listOf(
        HindiLetter("HI_13", 13, "क", HindiCategory.VYANJAN, "ka", "कबूतर", "क से कबूतर। कबूतर आसमान में उड़ता है।", "Pigeon", 0xFF5B8DEF, "pigeon", "audio/hi_13.ogg"),
        HindiLetter("HI_14", 14, "ख", HindiCategory.VYANJAN, "kha", "खरगोश", "ख से खरगोश। खरगोश तेज दौड़ता है।", "Rabbit", 0xFFF15BB5, "rabbit", "audio/hi_14.ogg"),
        HindiLetter("HI_15", 15, "ग", HindiCategory.VYANJAN, "ga", "गमला", "ग से गमला। गमले में सुंदर फूल खिलते हैं।", "Flowerpot", 0xFFFF7043, "flowerpot", "audio/hi_15.ogg"),
        HindiLetter("HI_16", 16, "घ", HindiCategory.VYANJAN, "gha", "घड़ी", "घ से घड़ी। घड़ी हमें समय बताती है।", "Clock", 0xFF2EC4B6, "watch", "audio/hi_16.ogg"),
        HindiLetter("HI_17", 17, "ङ", HindiCategory.VYANJAN, "nga", "ङ खाली", "ङ खाली। बच्चों बजाओ ताली!", "Clap!", 0xFFFFB300, "clap", "audio/hi_17.ogg"),
        HindiLetter("HI_18", 18, "च", HindiCategory.VYANJAN, "cha", "चम्मच", "च से चम्मच। चम्मच से हम खाना खाते हैं।", "Spoon", 0xFF78909C, "spoon", "audio/hi_18.ogg"),
        HindiLetter("HI_19", 19, "छ", HindiCategory.VYANJAN, "chha", "छतरी", "छ से छतरी। छतरी बारिश से बचाती है।", "Umbrella", 0xFF5B8DEF, "umbrella", "audio/hi_19.ogg"),
        HindiLetter("HI_20", 20, "ज", HindiCategory.VYANJAN, "ja", "जहाज़", "ज से जहाज़। जहाज़ पानी में तैरता है।", "Ship", 0xFF00BBF9, "ship", "audio/hi_20.ogg"),
        HindiLetter("HI_21", 21, "झ", HindiCategory.VYANJAN, "jha", "झंडा", "झ से झंडा। हमारा प्यारा झंडा लहराता है।", "Flag", 0xFFFF9F1C, "flag", "audio/hi_21.ogg"),
        HindiLetter("HI_22", 22, "ञ", HindiCategory.VYANJAN, "nya", "ञ खाली", "ञ खाली। बच्चों बजाओ ताली!", "Clap!", 0xFFFFB300, "clap", "audio/hi_22.ogg"),
        HindiLetter("HI_23", 23, "ट", HindiCategory.VYANJAN, "ta", "टमाटर", "ट से टमाटर। टमाटर लाल और गोल होता है।", "Tomato", 0xFFFF595E, "tomato", "audio/hi_23.ogg"),
        HindiLetter("HI_24", 24, "ठ", HindiCategory.VYANJAN, "tha", "ठठेरा", "ठ से ठठेरा। ठठेरा सुंदर बर्तन बनाता है।", "Coppersmith", 0xFF8D6E63, "pot", "audio/hi_24.ogg"),
        HindiLetter("HI_25", 25, "ड", HindiCategory.VYANJAN, "da", "डमरू", "ड से डमरू। डमरू डम डम बजता है।", "Drum", 0xFF9B5DE5, "damaru", "audio/hi_25.ogg"),
        HindiLetter("HI_26", 26, "ढ", HindiCategory.VYANJAN, "dha", "ढोलक", "ढ से ढोलक। ढोलक मीठा संगीत बजाती है।", "Dholak", 0xFFFF7043, "dholak", "audio/hi_26.ogg"),
        HindiLetter("HI_27", 27, "ण", HindiCategory.VYANJAN, "na", "ण खाली", "ण खाली। बच्चों बजाओ ताली!", "Clap!", 0xFFFFB300, "clap", "audio/hi_27.ogg"),
        HindiLetter("HI_28", 28, "त", HindiCategory.VYANJAN, "ta", "तरबूज़", "त से तरबूज़। तरबूज़ मीठा और रसीला होता है।", "Watermelon", 0xFF4CAF50, "watermelon", "audio/hi_28.ogg"),
        HindiLetter("HI_29", 29, "थ", HindiCategory.VYANJAN, "tha", "थर्मस", "थ से थर्मस। थर्मस पानी गरम या ठंडा रखता है।", "Thermos", 0xFF00BBF9, "thermos", "audio/hi_29.ogg"),
        HindiLetter("HI_30", 30, "द", HindiCategory.VYANJAN, "da", "दवात", "द से दवात। दवात में स्याही रखी जाती है।", "Inkpot", 0xFF3F51B5, "inkpot", "audio/hi_30.ogg"),
        HindiLetter("HI_31", 31, "ध", HindiCategory.VYANJAN, "dha", "धनुष", "ध से धनुष। धनुष से तीर चलाया जाता है।", "Bow", 0xFF8D6E63, "bow", "audio/hi_31.ogg"),
        HindiLetter("HI_32", 32, "न", HindiCategory.VYANJAN, "na", "नल", "न से नल। नल से साफ पानी आता है।", "Tap", 0xFF2EC4B6, "tap", "audio/hi_32.ogg"),
        HindiLetter("HI_33", 33, "प", HindiCategory.VYANJAN, "pa", "पतंग", "प से पतंग। पतंग हवा में ऊँची उड़ती है।", "Kite", 0xFFFF6B6B, "kite", "audio/hi_33.ogg"),
        HindiLetter("HI_34", 34, "फ", HindiCategory.VYANJAN, "pha", "फल", "फ से फल। ताज़े फल हमें ताकत देते हैं।", "Fruits", 0xFFFF9F1C, "apple", "audio/hi_34.ogg"),
        HindiLetter("HI_35", 35, "ब", HindiCategory.VYANJAN, "ba", "बत्तख", "ब से बत्तख। बत्तख तालाब में तैरती है।", "Duck", 0xFFFFB300, "duck", "audio/hi_35.ogg"),
        HindiLetter("HI_36", 36, "भ", HindiCategory.VYANJAN, "bha", "भालू", "भ से भालू। भालू को मीठा शहद पसंद है।", "Bear", 0xFF6D4C41, "bear", "audio/hi_36.ogg"),
        HindiLetter("HI_37", 37, "म", HindiCategory.VYANJAN, "ma", "मछली", "म से मछली। मछली जल की रानी है।", "Fish", 0xFF00BBF9, "fish", "audio/hi_37.ogg"),
        HindiLetter("HI_38", 38, "य", HindiCategory.VYANJAN, "ya", "यज्ञ", "य से यज्ञ। यज्ञ से चारों ओर शांति फैलती है।", "Yajna", 0xFFFF7043, "yajna", "audio/hi_38.ogg"),
        HindiLetter("HI_39", 39, "र", HindiCategory.VYANJAN, "ra", "रथ", "र से रथ। रथ सुंदर पहियों पर चलता है।", "Chariot", 0xFF9B5DE5, "chariot", "audio/hi_39.ogg"),
        HindiLetter("HI_40", 40, "ल", HindiCategory.VYANJAN, "la", "लट्टू", "ल से लट्टू। लट्टू गोल गोल घूमता है।", "Spinning Top", 0xFFF15BB5, "top", "audio/hi_40.ogg"),
        HindiLetter("HI_41", 41, "व", HindiCategory.VYANJAN, "va", "वन", "व से वन। वन में हरे भरे पेड़ होते हैं।", "Forest", 0xFF43A047, "forest", "audio/hi_41.ogg"),
        HindiLetter("HI_42", 42, "श", HindiCategory.VYANJAN, "sha", "शलगम", "श से शलगम। शलगम एक सेहतमंद सब्ज़ी है।", "Turnip", 0xFF8E24AA, "turnip", "audio/hi_42.ogg"),
        HindiLetter("HI_43", 43, "ष", HindiCategory.VYANJAN, "sha", "षट्कोण", "ष से षट्कोण। षट्कोण के छह कोने होते हैं।", "Hexagon", 0xFF2EC4B6, "hexagon", "audio/hi_43.ogg"),
        HindiLetter("HI_44", 44, "स", HindiCategory.VYANJAN, "sa", "सूरज", "स से सूरज। सूरज हमें रोशनी देता है।", "Sun", 0xFFFFB300, "sun", "audio/hi_44.ogg"),
        HindiLetter("HI_45", 45, "ह", HindiCategory.VYANJAN, "ha", "हाथी", "ह से हाथी। हाथी बहुत बड़ा और प्यारा है।", "Elephant", 0xFF78909C, "elephant", "audio/hi_45.ogg"),
        HindiLetter("HI_46", 46, "क्ष", HindiCategory.VYANJAN, "ksha", "क्षत्रिय", "क्ष से क्षत्रिय। क्षत्रिय बहादुर होते हैं।", "Warrior", 0xFFE53935, "shield", "audio/hi_46.ogg"),
        HindiLetter("HI_47", 47, "त्र", HindiCategory.VYANJAN, "tra", "त्रिशूल", "त्र से त्रिशूल। त्रिशूल के तीन सिरे होते हैं।", "Trident", 0xFFFF9F1C, "trident", "audio/hi_47.ogg"),
        HindiLetter("HI_48", 48, "ज्ञ", HindiCategory.VYANJAN, "gya", "ज्ञानी", "ज्ञ से ज्ञानी। ज्ञानी किताबें पढ़कर सीखते हैं।", "Scholar", 0xFF5B8DEF, "book", "audio/hi_48.ogg")
    )

    val allHindiLetters: List<HindiLetter> = swarList + vyanjanList
}
