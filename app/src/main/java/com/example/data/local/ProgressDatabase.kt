package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "progress_summary")
data class ProgressEntity(
    @PrimaryKey val id: Int = 1,
    val learnedEnglishCsv: String = "",
    val learnedHindiCsv: String = "",
    val learnedNumbersCsv: String = "",
    val gamesCompleted: Int = 0,
    val correctAnswers: Int = 0,
    val totalStars: Int = 0,
    val lastLessonCompleted: String = "Ready to start!",
    val backgroundMusicEnabled: Boolean = false,
    val slowSpeechEnabled: Boolean = true
)

@Dao
interface ProgressDao {
    @Query("SELECT * FROM progress_summary WHERE id = 1")
    fun observeProgress(): Flow<ProgressEntity?>

    @Query("SELECT * FROM progress_summary WHERE id = 1")
    suspend fun getProgressOnce(): ProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: ProgressEntity)
}

@Database(entities = [ProgressEntity::class], version = 1, exportSchema = false)
abstract class ProgressDatabase : RoomDatabase() {
    abstract fun progressDao(): ProgressDao

    companion object {
        @Volatile
        private var instance: ProgressDatabase? = null

        fun getInstance(context: Context): ProgressDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    ProgressDatabase::class.java,
                    "bolobee_offline_progress.db"
                ).build().also { instance = it }
            }
        }
    }
}
