package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.LessonProgressEntity
import com.example.data.model.QuizAttemptEntity
import com.example.data.model.SavedFlashcardEntity
import com.example.data.model.StudentNoteEntity
import com.example.data.model.UserProfileEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {

    // Lesson Progress
    @Query("SELECT * FROM lesson_progress")
    fun getAllLessonProgress(): Flow<List<LessonProgressEntity>>

    @Query("SELECT COUNT(*) FROM lesson_progress WHERE isCompleted = 1")
    fun getCompletedLessonsCount(): Flow<Int>

    @Query("SELECT isCompleted FROM lesson_progress WHERE lessonId = :lessonId LIMIT 1")
    fun isLessonCompleted(lessonId: String): Flow<Boolean?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLessonProgress(progress: LessonProgressEntity)

    @Query("DELETE FROM lesson_progress WHERE lessonId = :lessonId")
    suspend fun resetLessonProgress(lessonId: String)

    // Quiz Attempts
    @Query("SELECT * FROM quiz_attempts ORDER BY timestamp DESC")
    fun getAllQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Query("SELECT MAX(percentage) FROM quiz_attempts WHERE quizType = :quizType")
    fun getBestQuizScore(quizType: String): Flow<Int?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizAttempt(attempt: QuizAttemptEntity)

    // Flashcards
    @Query("SELECT * FROM saved_flashcards ORDER BY savedAt DESC")
    fun getAllSavedFlashcards(): Flow<List<SavedFlashcardEntity>>

    @Query("SELECT COUNT(*) FROM saved_flashcards WHERE isMastered = 1")
    fun getMasteredFlashcardsCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFlashcard(flashcard: SavedFlashcardEntity)

    @Query("DELETE FROM saved_flashcards WHERE word = :word")
    suspend fun deleteFlashcard(word: String)

    @Query("UPDATE saved_flashcards SET isMastered = :isMastered WHERE word = :word")
    suspend fun updateFlashcardMastery(word: String, isMastered: Boolean)

    // Notes
    @Query("SELECT * FROM student_notes ORDER BY updatedAt DESC")
    fun getAllNotes(): Flow<List<StudentNoteEntity>>

    @Query("SELECT * FROM student_notes WHERE lessonId = :lessonId LIMIT 1")
    fun getNoteForLesson(lessonId: String): Flow<StudentNoteEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: StudentNoteEntity)

    @Query("DELETE FROM student_notes WHERE id = :id")
    suspend fun deleteNote(id: Int)

    // Profile & Certificate
    @Query("SELECT * FROM user_profile WHERE id = 1 LIMIT 1")
    fun getUserProfile(): Flow<UserProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateProfile(profile: UserProfileEntity)

    @Query("UPDATE user_profile SET studentName = :name WHERE id = 1")
    suspend fun updateStudentName(name: String)

    @Query("UPDATE user_profile SET isDiplomaUnlocked = 1, certificateCode = :code, finalScore = :score, certificateTimestamp = :timestamp WHERE id = 1")
    suspend fun unlockDiploma(code: String, score: Int, timestamp: Long)

    @Query("UPDATE user_profile SET streakDays = streakDays + 1 WHERE id = 1")
    suspend fun incrementStreak()

    @Query("UPDATE user_profile SET totalMinutes = totalMinutes + :minutes WHERE id = 1")
    suspend fun addStudyMinutes(minutes: Int)
}
