package com.example

import android.app.Application
import android.content.Context
import android.content.pm.PackageManager
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.CurriculumData
import com.example.data.CurriculumDataHindi
import com.example.data.ProgressRepository
import com.example.data.local.ProgressDatabase
import com.example.model.GameType
import com.example.ui.BoloBeeViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun appIdentityAndOfflinePermissions_areConfiguredCorrectly() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals("BoloBee", context.getString(R.string.app_name))
        val hasInternetPermission = context.checkSelfPermission(android.Manifest.permission.INTERNET) ==
            PackageManager.PERMISSION_GRANTED
        assertFalse("BoloBee must not require INTERNET permission", hasInternetPermission)
    }

    @Test
    fun allBundledLocalAudioAssets_existInAssets() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val assets = context.assets

        val requiredAssets = buildList {
            add("audio/sfx_correct.ogg")
            add("audio/sfx_gentle_hint.ogg")
            add("audio/sfx_pop.ogg")
            add("audio/sfx_star.ogg")
            add("audio/sfx_tap.ogg")
            add("audio/sfx_celebration.ogg")
            add("audio/bgm_meadow.ogg")
            add("audio/reward_great.ogg")
            add("audio/reward_bahut_accha.ogg")
            CurriculumData.englishAlphabet.forEach {
                add(it.audioLetterAsset)
                add(it.audioPhonicsAsset)
            }
            CurriculumDataHindi.allHindiLetters.forEach { add(it.audioAsset) }
            CurriculumData.numbers.forEach { add(it.audioAsset) }
            CurriculumData.colors.forEach { add(it.audioAsset) }
            CurriculumData.shapes.forEach { add(it.audioAsset) }
        }

        requiredAssets.forEach { path ->
            assets.open(path).use { stream ->
                assertTrue("Audio asset $path should be non-empty", stream.available() > 0)
            }
        }
    }

    @Test
    fun progressRepository_savesLoadsAndResetsLocally() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, ProgressDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        val repo = ProgressRepository(db.progressDao())

        val initial = repo.progressFlow.first()
        assertFalse("Background music must be muted by default", initial.backgroundMusicEnabled)
        assertEquals(0, initial.totalStars)

        repo.markEnglishLetterLearned("EN_A", "ABC • A for Apple")
        repo.markHindiLetterLearned("HI_00", "हिंदी • अ से अनार")
        repo.recordCorrectAnswer()
        repo.recordGameCompleted("Find the Letter")

        val updated = repo.progressFlow.first()
        assertEquals(2, updated.totalLettersLearned)
        assertEquals(1, updated.gamesCompleted)
        assertEquals(1, updated.correctAnswers)
        assertEquals(5, updated.totalStars)
        assertEquals("Game • Find the Letter", updated.lastLessonCompleted)

        repo.resetProgress()
        val reset = repo.progressFlow.first()
        assertEquals(0, reset.totalStars)
        assertEquals(0, reset.totalLettersLearned)
        assertEquals(0, reset.gamesCompleted)
        db.close()
    }

    @Test
    fun miniGameGenerators_produceTenValidQuestionsEach() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = BoloBeeViewModel(app)

        listOf(
            GameType.FIND_LETTER,
            GameType.MATCH_LETTER,
            GameType.LISTEN_CHOOSE,
            GameType.POP_LETTER
        ).forEach { gameType ->
            val questions = vm.generateQuestions(gameType, 10)
            assertEquals(10, questions.size)
            questions.forEach { q ->
                assertTrue(q.correctOption in q.options)
            }
        }

        val puzzles = vm.generatePuzzleQuestions(10)
        assertEquals(10, puzzles.size)
        puzzles.forEach { p ->
            assertEquals(4, p.slots.size)
            assertTrue(p.slots.any { it.isMissing })
        }
    }

    @Test
    fun homeNavigationAndRapidTaps_workWithoutCrashing() {
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("offline_mode_badge").assertIsDisplayed()
        composeRule.onNodeWithTag("home_play_button").assertIsDisplayed()

        // Navigate to ABCD and tap next rapidly
        composeRule.onNodeWithTag("home_abcd_button").performScrollTo().performClick()
        composeRule.mainClock.advanceTimeBy(800)
        composeRule.waitForIdle()
        repeat(5) {
            composeRule.onNodeWithTag("abcd_next_button").performScrollTo().performClick()
        }
        composeRule.onNodeWithTag("replay_button").performScrollTo().performClick()
        composeRule.onNodeWithTag("pause_resume_button").performScrollTo().performClick()
        composeRule.onNodeWithTag("back_button").performClick()
        composeRule.mainClock.advanceTimeBy(800)
        composeRule.waitForIdle()

        // Navigate to Hindi
        composeRule.onNodeWithTag("home_hindi_button").performScrollTo().performClick()
        composeRule.mainClock.advanceTimeBy(800)
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("hindi_next_button").performScrollTo().performClick()
        composeRule.onNodeWithTag("hindi_tab_vyanjan").performScrollTo().performClick()
        composeRule.onNodeWithTag("back_button").performClick()
        composeRule.mainClock.advanceTimeBy(800)
        composeRule.waitForIdle()

        // Navigate to Games Hub -> Pop Letter
        composeRule.onNodeWithTag("home_games_button").performScrollTo().performClick()
        composeRule.mainClock.advanceTimeBy(800)
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("game_card_pop_letter").performScrollTo().performClick()
        composeRule.mainClock.advanceTimeBy(800)
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("pop_bubble_0").performScrollTo().performClick()
        composeRule.onNodeWithTag("back_button").performClick()
        composeRule.mainClock.advanceTimeBy(800)
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("back_button").performClick()
        composeRule.mainClock.advanceTimeBy(800)
        composeRule.waitForIdle()

        // Navigate to Progress & Parent Settings
        composeRule.onNodeWithTag("home_progress_button").performScrollTo().performClick()
        composeRule.mainClock.advanceTimeBy(800)
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("progress_total_stars").assertIsDisplayed()
        composeRule.onNodeWithTag("back_button").performClick()
        composeRule.mainClock.advanceTimeBy(800)
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("home_settings_button").performScrollTo().performClick()
        composeRule.mainClock.advanceTimeBy(800)
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("settings_bgm_switch").performScrollTo().performClick()
        composeRule.onNodeWithTag("back_button").performClick()
        composeRule.mainClock.advanceTimeBy(800)
        composeRule.waitForIdle()
    }
}
