package com.example.data

import com.example.model.ColorItem
import com.example.model.EnglishLetter
import com.example.model.NumberItem
import com.example.model.ObjectMatchItem
import com.example.model.ShapeItem

object CurriculumData {

    val englishAlphabet: List<EnglishLetter> = listOf(
        EnglishLetter("EN_A", 'A', 'a', "Apple", "ah", "A says ah, like Apple", "Capital A, small a. A is for Apple. Apple.", 0xFFFF6B6B, "apple", "audio/en_letter_a.ogg", "audio/en_phonics_a.ogg"),
        EnglishLetter("EN_B", 'B', 'b', "Ball", "buh", "B says buh, like Ball", "Capital B, small b. B is for Ball. Ball.", 0xFF5B8DEF, "ball", "audio/en_letter_b.ogg", "audio/en_phonics_b.ogg"),
        EnglishLetter("EN_C", 'C', 'c', "Cat", "kuh", "C says kuh, like Cat", "Capital C, small c. C is for Cat. Cat.", 0xFFFF9F1C, "cat", "audio/en_letter_c.ogg", "audio/en_phonics_c.ogg"),
        EnglishLetter("EN_D", 'D', 'd', "Dog", "duh", "D says duh, like Dog", "Capital D, small d. D is for Dog. Dog.", 0xFF8D6E63, "dog", "audio/en_letter_d.ogg", "audio/en_phonics_d.ogg"),
        EnglishLetter("EN_E", 'E', 'e', "Elephant", "eh", "E says eh, like Elephant", "Capital E, small e. E is for Elephant. Elephant.", 0xFF78909C, "elephant", "audio/en_letter_e.ogg", "audio/en_phonics_e.ogg"),
        EnglishLetter("EN_F", 'F', 'f', "Fish", "fff", "F says fff, like Fish", "Capital F, small f. F is for Fish. Fish.", 0xFF2EC4B6, "fish", "audio/en_letter_f.ogg", "audio/en_phonics_f.ogg"),
        EnglishLetter("EN_G", 'G', 'g', "Grapes", "guh", "G says guh, like Grapes", "Capital G, small g. G is for Grapes. Grapes.", 0xFF9B5DE5, "grapes", "audio/en_letter_g.ogg", "audio/en_phonics_g.ogg"),
        EnglishLetter("EN_H", 'H', 'h', "Hat", "huh", "H says huh, like Hat", "Capital H, small h. H is for Hat. Hat.", 0xFFFFB300, "hat", "audio/en_letter_h.ogg", "audio/en_phonics_h.ogg"),
        EnglishLetter("EN_I", 'I', 'i', "Ice Cream", "ih", "I says ih, like Ice Cream", "Capital I, small i. I is for Ice Cream. Ice Cream.", 0xFFF15BB5, "icecream", "audio/en_letter_i.ogg", "audio/en_phonics_i.ogg"),
        EnglishLetter("EN_J", 'J', 'j', "Jug", "juh", "J says juh, like Jug", "Capital J, small j. J is for Jug. Jug.", 0xFF00BBF9, "jug", "audio/en_letter_j.ogg", "audio/en_phonics_j.ogg"),
        EnglishLetter("EN_K", 'K', 'k', "Kite", "kuh", "K says kuh, like Kite", "Capital K, small k. K is for Kite. Kite.", 0xFFFF6B6B, "kite", "audio/en_letter_k.ogg", "audio/en_phonics_k.ogg"),
        EnglishLetter("EN_L", 'L', 'l', "Lion", "lll", "L says lll, like Lion", "Capital L, small l. L is for Lion. Lion.", 0xFFFF9F1C, "lion", "audio/en_letter_l.ogg", "audio/en_phonics_l.ogg"),
        EnglishLetter("EN_M", 'M', 'm', "Mango", "mmm", "M says mmm, like Mango", "Capital M, small m. M is for Mango. Mango.", 0xFFFFB300, "mango", "audio/en_letter_m.ogg", "audio/en_phonics_m.ogg"),
        EnglishLetter("EN_N", 'N', 'n', "Nest", "nnn", "N says nnn, like Nest", "Capital N, small n. N is for Nest. Nest.", 0xFF8D6E63, "nest", "audio/en_letter_n.ogg", "audio/en_phonics_n.ogg"),
        EnglishLetter("EN_O", 'O', 'o', "Orange", "aw", "O says aw, like Orange", "Capital O, small o. O is for Orange. Orange.", 0xFFFF7043, "orange", "audio/en_letter_o.ogg", "audio/en_phonics_o.ogg"),
        EnglishLetter("EN_P", 'P', 'p', "Parrot", "puh", "P says puh, like Parrot", "Capital P, small p. P is for Parrot. Parrot.", 0xFF4CAF50, "parrot", "audio/en_letter_p.ogg", "audio/en_phonics_p.ogg"),
        EnglishLetter("EN_Q", 'Q', 'q', "Queen", "kwuh", "Q says kwuh, like Queen", "Capital Q, small q. Q is for Queen. Queen.", 0xFF9B5DE5, "queen", "audio/en_letter_q.ogg", "audio/en_phonics_q.ogg"),
        EnglishLetter("EN_R", 'R', 'r', "Rabbit", "rrr", "R says rrr, like Rabbit", "Capital R, small r. R is for Rabbit. Rabbit.", 0xFFF15BB5, "rabbit", "audio/en_letter_r.ogg", "audio/en_phonics_r.ogg"),
        EnglishLetter("EN_S", 'S', 's', "Sun", "sss", "S says sss, like Sun", "Capital S, small s. S is for Sun. Sun.", 0xFFFFB300, "sun", "audio/en_letter_s.ogg", "audio/en_phonics_s.ogg"),
        EnglishLetter("EN_T", 'T', 't', "Tiger", "tuh", "T says tuh, like Tiger", "Capital T, small t. T is for Tiger. Tiger.", 0xFFFF7043, "tiger", "audio/en_letter_t.ogg", "audio/en_phonics_t.ogg"),
        EnglishLetter("EN_U", 'U', 'u', "Umbrella", "uh", "U says uh, like Umbrella", "Capital U, small u. U is for Umbrella. Umbrella.", 0xFF5B8DEF, "umbrella", "audio/en_letter_u.ogg", "audio/en_phonics_u.ogg"),
        EnglishLetter("EN_V", 'V', 'v', "Van", "vvv", "V says vvv, like Van", "Capital V, small v. V is for Van. Van.", 0xFF2EC4B6, "van", "audio/en_letter_v.ogg", "audio/en_phonics_v.ogg"),
        EnglishLetter("EN_W", 'W', 'w', "Watch", "wuh", "W says wuh, like Watch", "Capital W, small w. W is for Watch. Watch.", 0xFF3F51B5, "watch", "audio/en_letter_w.ogg", "audio/en_phonics_w.ogg"),
        EnglishLetter("EN_X", 'X', 'x', "Xylophone", "zzz", "X makes a xylophone sound", "Capital X, small x. X is for Xylophone. Xylophone.", 0xFFE91E63, "xylophone", "audio/en_letter_x.ogg", "audio/en_phonics_x.ogg"),
        EnglishLetter("EN_Y", 'Y', 'y', "Yak", "yuh", "Y says yuh, like Yak", "Capital Y, small y. Y is for Yak. Yak.", 0xFF795548, "yak", "audio/en_letter_y.ogg", "audio/en_phonics_y.ogg"),
        EnglishLetter("EN_Z", 'Z', 'z', "Zebra", "zzz", "Z says zzz, like Zebra", "Capital Z, small z. Z is for Zebra. Zebra.", 0xFF455A64, "zebra", "audio/en_letter_z.ogg", "audio/en_phonics_z.ogg")
    )

    val numbers: List<NumberItem> = listOf(
        NumberItem(1, "One", "एक", "Sun", 0xFFFF6B6B, "audio/num_1.ogg"),
        NumberItem(2, "Two", "दो", "Apples", 0xFFFF9F1C, "audio/num_2.ogg"),
        NumberItem(3, "Three", "तीन", "Stars", 0xFFFFB300, "audio/num_3.ogg"),
        NumberItem(4, "Four", "चार", "Balls", 0xFF2EC4B6, "audio/num_4.ogg"),
        NumberItem(5, "Five", "पाँच", "Flowers", 0xFF5B8DEF, "audio/num_5.ogg"),
        NumberItem(6, "Six", "छह", "Bees", 0xFF9B5DE5, "audio/num_6.ogg"),
        NumberItem(7, "Seven", "सात", "Cherries", 0xFFF15BB5, "audio/num_7.ogg"),
        NumberItem(8, "Eight", "आठ", "Leaves", 0xFF4CAF50, "audio/num_8.ogg"),
        NumberItem(9, "Nine", "नौ", "Drops", 0xFF00BBF9, "audio/num_9.ogg"),
        NumberItem(10, "Ten", "दस", "Hearts", 0xFFFF595E, "audio/num_10.ogg"),
        NumberItem(11, "Eleven", "ग्यारह", "Stars", 0xFFFF9F1C, "audio/num_11.ogg"),
        NumberItem(12, "Twelve", "बारह", "Apples", 0xFF4CAF50, "audio/num_12.ogg"),
        NumberItem(13, "Thirteen", "तेरह", "Balls", 0xFF5B8DEF, "audio/num_13.ogg"),
        NumberItem(14, "Fourteen", "चौदह", "Flowers", 0xFFF15BB5, "audio/num_14.ogg"),
        NumberItem(15, "Fifteen", "पंद्रह", "Bees", 0xFFFFB300, "audio/num_15.ogg"),
        NumberItem(16, "Sixteen", "सोलह", "Hearts", 0xFFFF6B6B, "audio/num_16.ogg"),
        NumberItem(17, "Seventeen", "सत्रह", "Leaves", 0xFF2EC4B6, "audio/num_17.ogg"),
        NumberItem(18, "Eighteen", "अठारह", "Drops", 0xFF00BBF9, "audio/num_18.ogg"),
        NumberItem(19, "Nineteen", "उन्नीस", "Cherries", 0xFF9B5DE5, "audio/num_19.ogg"),
        NumberItem(20, "Twenty", "बीस", "Stars", 0xFFFF8C00, "audio/num_20.ogg")
    )

    val colors: List<ColorItem> = listOf(
        ColorItem("red", "Red", "लाल", 0xFFE53935, 0xFFFFFFFF, "Apple", "audio/color_0.ogg"),
        ColorItem("blue", "Blue", "नीला", 0xFF1E88E5, 0xFFFFFFFF, "Sky", "audio/color_1.ogg"),
        ColorItem("yellow", "Yellow", "पीला", 0xFFFDD835, 0xFF2D2218, "Sun", "audio/color_2.ogg"),
        ColorItem("green", "Green", "हरा", 0xFF43A047, 0xFFFFFFFF, "Leaf", "audio/color_3.ogg"),
        ColorItem("orange", "Orange", "नारंगी", 0xFFFB8C00, 0xFFFFFFFF, "Orange", "audio/color_4.ogg"),
        ColorItem("purple", "Purple", "बैंगनी", 0xFF8E24AA, 0xFFFFFFFF, "Grapes", "audio/color_5.ogg"),
        ColorItem("pink", "Pink", "गुलाबी", 0xFFEC407A, 0xFFFFFFFF, "Flower", "audio/color_6.ogg"),
        ColorItem("brown", "Brown", "भूरा", 0xFF6D4C41, 0xFFFFFFFF, "Dog", "audio/color_7.ogg"),
        ColorItem("black", "Black", "काला", 0xFF212121, 0xFFFFFFFF, "Night", "audio/color_8.ogg"),
        ColorItem("white", "White", "सफेद", 0xFFF8F9FA, 0xFF2D2218, "Cloud", "audio/color_9.ogg")
    )

    val shapes: List<ShapeItem> = listOf(
        ShapeItem("circle", "Circle", "गोला", "Round with no corners", 0xFFFF6B6B, "audio/shape_0.ogg"),
        ShapeItem("square", "Square", "वर्ग", "4 equal sides", 0xFF5B8DEF, "audio/shape_1.ogg"),
        ShapeItem("triangle", "Triangle", "त्रिभुज", "3 sides and 3 corners", 0xFF2EC4B6, "audio/shape_2.ogg"),
        ShapeItem("rectangle", "Rectangle", "आयत", "2 long and 2 short sides", 0xFFFF9F1C, "audio/shape_3.ogg"),
        ShapeItem("star", "Star", "तारा", "5 shining points", 0xFFFFB300, "audio/shape_4.ogg"),
        ShapeItem("heart", "Heart", "दिल", "Warm curved shape", 0xFFF15BB5, "audio/shape_5.ogg"),
        ShapeItem("oval", "Oval", "अंडाकार", "Like an egg", 0xFF9B5DE5, "audio/shape_6.ogg"),
        ShapeItem("diamond", "Diamond", "हीरा", "4 slanted equal sides", 0xFF00BBF9, "audio/shape_7.ogg")
    )

    val objectMatches: List<ObjectMatchItem> = listOf(
        ObjectMatchItem("obj_apple", "Apple", "सेब", "apple", 0xFFFF6B6B),
        ObjectMatchItem("obj_ball", "Ball", "गेंद", "ball", 0xFF5B8DEF),
        ObjectMatchItem("obj_cat", "Cat", "बिल्ली", "cat", 0xFFFF9F1C),
        ObjectMatchItem("obj_fish", "Fish", "मछली", "fish", 0xFF2EC4B6),
        ObjectMatchItem("obj_kite", "Kite", "पतंग", "kite", 0xFFFF6B6B),
        ObjectMatchItem("obj_mango", "Mango", "आम", "mango", 0xFFFFB300),
        ObjectMatchItem("obj_sun", "Sun", "सूरज", "sun", 0xFFFFB300),
        ObjectMatchItem("obj_umbrella", "Umbrella", "छतरी", "umbrella", 0xFF5B8DEF),
        ObjectMatchItem("obj_grapes", "Grapes", "अंगूर", "grapes", 0xFF9B5DE5),
        ObjectMatchItem("obj_elephant", "Elephant", "हाथी", "elephant", 0xFF78909C),
        ObjectMatchItem("obj_rabbit", "Rabbit", "खरगोश", "rabbit", 0xFFF15BB5),
        ObjectMatchItem("obj_tiger", "Tiger", "बाघ", "tiger", 0xFFFF7043)
    )
}
