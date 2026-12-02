package com.example

import com.example.data.CurriculumData
import com.example.data.CurriculumDataHindi
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun englishAlphabet_hasAll26LettersInOrder() {
        val letters = CurriculumData.englishAlphabet
        assertEquals(26, letters.size)
        assertEquals(('A'..'Z').toList(), letters.map { it.uppercase })
        assertEquals(('a'..'z').toList(), letters.map { it.lowercase })
        assertTrue(letters.all { it.word.isNotBlank() && it.phonicsCue.isNotBlank() && it.fullSentence.isNotBlank() })
    }

    @Test
    fun hindiVarnamala_hasAll13SwarAnd36Vyanjan() {
        val swar = CurriculumDataHindi.swarList
        val vyanjan = CurriculumDataHindi.vyanjanList
        assertEquals(13, swar.size)
        assertEquals(36, vyanjan.size)
        assertEquals("अ", swar.first().symbol)
        assertEquals("अः", swar.last().symbol)
        assertEquals("क", vyanjan.first().symbol)
        assertEquals("ज्ञ", vyanjan.last().symbol)
        assertTrue(CurriculumDataHindi.allHindiLetters.all { it.word.isNotBlank() && it.sentence.isNotBlank() })
    }

    @Test
    fun numbersColorsShapes_areComplete() {
        assertEquals((1..20).toList(), CurriculumData.numbers.map { it.value })
        assertEquals(10, CurriculumData.colors.size)
        assertEquals(8, CurriculumData.shapes.size)
        assertTrue(CurriculumData.objectMatches.size >= 10)
    }
}
