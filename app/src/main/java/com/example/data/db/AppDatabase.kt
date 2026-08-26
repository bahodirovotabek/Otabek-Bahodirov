package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.model.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        DictionaryEntry::class,
        SearchHistory::class,
        LessonProgressEntity::class,
        QuizAttemptEntity::class,
        SavedFlashcardEntity::class,
        StudentNoteEntity::class,
        UserProfileEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun dictionaryDao(): DictionaryDao
    abstract fun courseDao(): CourseDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "alison_english_a2_course.db"
                )
                    .addCallback(AppDatabaseCallback(scope))
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class AppDatabaseCallback(
            private val scope: CoroutineScope
        ) : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    scope.launch(Dispatchers.IO) {
                        populateDatabase(database.dictionaryDao(), database.courseDao())
                    }
                }
            }
        }

        suspend fun populateDatabase(dictDao: DictionaryDao, courseDao: CourseDao? = null) {
            try {
                if (dictDao.getEntryCount() == 0) {
                    val allInitialWords = InitialDictionaryData.getInitialWords() +
                            AdditionalDictionaryData.getMoreWords()
                    dictDao.insertEntries(allInitialWords)
                }

                // Initialize default user profile
                courseDao?.let { dao ->
                    dao.insertOrUpdateProfile(
                        UserProfileEntity(
                            id = 1,
                            studentName = "Otabek Bahodirov",
                            email = "bahodirovotabek367@gmail.com",
                            streakDays = 3,
                            totalMinutes = 145,
                            isDiplomaUnlocked = false,
                            certificateCode = "ALN-A2-ENG-9481-OTB",
                            finalScore = 0,
                            certificateTimestamp = 0L
                        )
                    )

                    // Initialize default flashcards
                    val starterFlashcards = CourseCurriculumData.getComprehensiveFlashcards()
                    starterFlashcards.forEach {
                        dao.insertFlashcard(it)
                    }
                }
            } catch (_: Exception) {}
        }
    }
}
