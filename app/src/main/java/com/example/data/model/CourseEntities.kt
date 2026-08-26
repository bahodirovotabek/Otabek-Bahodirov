package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val moduleId: Int,
    val isCompleted: Boolean = true,
    val completedAt: Long = System.currentTimeMillis(),
    val score: Int = 100
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val quizType: String, // e.g. "MODULE_1", "FINAL_EXAM"
    val score: Int,
    val totalQuestions: Int,
    val percentage: Int,
    val passed: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "saved_flashcards")
data class SavedFlashcardEntity(
    @PrimaryKey val word: String,
    val phonetics: String,
    val meaningEn: String,
    val meaningUz: String,
    val partOfSpeech: String,
    val exampleSentence: String,
    val isMastered: Boolean = false,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "student_notes")
data class StudentNoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val lessonId: String,
    val lessonTitle: String,
    val noteContent: String,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val studentName: String = "Otabek Bahodirov",
    val email: String = "student@alison.course",
    val streakDays: Int = 7,
    val totalMinutes: Int = 320,
    val isDiplomaUnlocked: Boolean = false,
    val certificateCode: String = "AC-A2-ENG-8421-OTB",
    val finalScore: Int = 0,
    val certificateTimestamp: Long = 0L
)
