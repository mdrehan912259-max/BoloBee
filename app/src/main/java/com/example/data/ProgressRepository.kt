package com.example.data

import com.example.data.local.ProgressDao
import com.example.data.local.ProgressEntity
import com.example.model.ProgressSnapshot
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class ProgressRepository(private val dao: ProgressDao) {

    private val mutex = Mutex()

    val progressFlow: Flow<ProgressSnapshot> = dao.observeProgress().map { entity ->
        entity?.toSnapshot() ?: ProgressSnapshot()
    }

    suspend fun markEnglishLetterLearned(letterId: String, label: String) = mutex.withLock {
        val current = dao.getProgressOnce() ?: ProgressEntity()
        val set = parseCsv(current.learnedEnglishCsv).toMutableSet()
        val isNew = set.add(letterId)
        dao.upsert(
            current.copy(
                learnedEnglishCsv = set.joinToString(","),
                totalStars = if (isNew) current.totalStars + 1 else current.totalStars,
                lastLessonCompleted = label
            )
        )
    }

    suspend fun markHindiLetterLearned(letterId: String, label: String) = mutex.withLock {
        val current = dao.getProgressOnce() ?: ProgressEntity()
        val set = parseCsv(current.learnedHindiCsv).toMutableSet()
        val isNew = set.add(letterId)
        dao.upsert(
            current.copy(
                learnedHindiCsv = set.joinToString(","),
                totalStars = if (isNew) current.totalStars + 1 else current.totalStars,
                lastLessonCompleted = label
            )
        )
    }

    suspend fun markNumberLearned(numberValue: Int, label: String) = mutex.withLock {
        val current = dao.getProgressOnce() ?: ProgressEntity()
        val set = parseCsv(current.learnedNumbersCsv).toMutableSet()
        val isNew = set.add(numberValue.toString())
        dao.upsert(
            current.copy(
                learnedNumbersCsv = set.joinToString(","),
                totalStars = if (isNew) current.totalStars + 1 else current.totalStars,
                lastLessonCompleted = label
            )
        )
    }

    suspend fun recordLastLesson(label: String) = mutex.withLock {
        val current = dao.getProgressOnce() ?: ProgressEntity()
        dao.upsert(current.copy(lastLessonCompleted = label))
    }

    suspend fun recordCorrectAnswer() = mutex.withLock {
        val current = dao.getProgressOnce() ?: ProgressEntity()
        dao.upsert(
            current.copy(
                correctAnswers = current.correctAnswers + 1,
                totalStars = current.totalStars + 1
            )
        )
    }

    suspend fun recordGameCompleted(gameTitle: String) = mutex.withLock {
        val current = dao.getProgressOnce() ?: ProgressEntity()
        dao.upsert(
            current.copy(
                gamesCompleted = current.gamesCompleted + 1,
                totalStars = current.totalStars + 2,
                lastLessonCompleted = "Game • $gameTitle"
            )
        )
    }

    suspend fun setBackgroundMusicEnabled(enabled: Boolean) = mutex.withLock {
        val current = dao.getProgressOnce() ?: ProgressEntity()
        dao.upsert(current.copy(backgroundMusicEnabled = enabled))
    }

    suspend fun setSlowSpeechEnabled(enabled: Boolean) = mutex.withLock {
        val current = dao.getProgressOnce() ?: ProgressEntity()
        dao.upsert(current.copy(slowSpeechEnabled = enabled))
    }

    suspend fun resetProgress() = mutex.withLock {
        val current = dao.getProgressOnce() ?: ProgressEntity()
        dao.upsert(
            ProgressEntity(
                id = 1,
                backgroundMusicEnabled = current.backgroundMusicEnabled,
                slowSpeechEnabled = current.slowSpeechEnabled
            )
        )
    }

    private fun ProgressEntity.toSnapshot(): ProgressSnapshot {
        return ProgressSnapshot(
            learnedEnglishIds = parseCsv(learnedEnglishCsv),
            learnedHindiIds = parseCsv(learnedHindiCsv),
            learnedNumberIds = parseCsv(learnedNumbersCsv).mapNotNull { it.toIntOrNull() }.toSet(),
            gamesCompleted = gamesCompleted,
            correctAnswers = correctAnswers,
            totalStars = totalStars,
            lastLessonCompleted = lastLessonCompleted,
            backgroundMusicEnabled = backgroundMusicEnabled,
            slowSpeechEnabled = slowSpeechEnabled
        )
    }

    private fun parseCsv(raw: String): Set<String> =
        raw.split(",").map { it.trim() }.filter { it.isNotEmpty() }.toSet()
}
