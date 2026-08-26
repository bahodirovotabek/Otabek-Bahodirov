package com.example.data.repository

import com.example.data.db.CourseCurriculumData
import com.example.data.db.CourseDao
import com.example.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class CourseRepository(private val courseDao: CourseDao) {

    val modules: List<CourseModule> = CourseCurriculumData.getAllModules()

    val finalDiplomaExam: FinalDiplomaExam = CourseCurriculumData.getFinalDiplomaExam()

    fun getModule(moduleId: Int): CourseModule? {
        return modules.find { it.id == moduleId }
    }

    fun getLesson(lessonId: String): Lesson? {
        for (m in modules) {
            val found = m.lessons.find { it.id == lessonId }
            if (found != null) return found
        }
        return null
    }

    // Room Flows
    val allLessonProgress: Flow<List<LessonProgressEntity>> = courseDao.getAllLessonProgress()
    val completedLessonsCount: Flow<Int> = courseDao.getCompletedLessonsCount()
    val allQuizAttempts: Flow<List<QuizAttemptEntity>> = courseDao.getAllQuizAttempts()
    val allSavedFlashcards: Flow<List<SavedFlashcardEntity>> = courseDao.getAllSavedFlashcards()
    val masteredFlashcardsCount: Flow<Int> = courseDao.getMasteredFlashcardsCount()
    val allNotes: Flow<List<StudentNoteEntity>> = courseDao.getAllNotes()
    val userProfile: Flow<UserProfileEntity?> = courseDao.getUserProfile()

    // Aggregate stats calculation
    fun getCourseStats(
        progressList: List<LessonProgressEntity>,
        masteredCount: Int,
        attemptsCount: Int,
        profile: UserProfileEntity?
    ): CourseStats {
        val totalLessons = modules.sumOf { it.lessons.size }
        val completedCount = progressList.count { it.isCompleted }
        val totalModules = modules.size
        val completedModules = modules.count { module ->
            module.lessons.all { lesson ->
                progressList.any { it.lessonId == lesson.id && it.isCompleted }
            }
        }
        val progressPercent = if (totalLessons > 0) (completedCount * 100) / totalLessons else 0
        val totalVocab = CourseCurriculumData.getComprehensiveFlashcards().size

        return CourseStats(
            totalLessons = totalLessons,
            completedLessons = completedCount,
            totalModules = totalModules,
            completedModules = completedModules,
            overallProgressPercent = progressPercent,
            totalVocabulary = totalVocab,
            masteredVocabulary = masteredCount,
            quizzesTaken = attemptsCount,
            isDiplomaEarned = profile?.isDiplomaUnlocked ?: false,
            certificateCode = profile?.certificateCode ?: "ALN-A2-ENG-9481-OTB",
            finalScore = profile?.finalScore ?: 0
        )
    }

    suspend fun completeLesson(lessonId: String, moduleId: Int, score: Int = 100) {
        courseDao.insertLessonProgress(
            LessonProgressEntity(
                lessonId = lessonId,
                moduleId = moduleId,
                isCompleted = true,
                completedAt = System.currentTimeMillis(),
                score = score
            )
        )
        courseDao.addStudyMinutes(15)
    }

    suspend fun resetLesson(lessonId: String) {
        courseDao.resetLessonProgress(lessonId)
    }

    suspend fun recordQuizAttempt(quizType: String, score: Int, total: Int, percentage: Int, passed: Boolean) {
        courseDao.insertQuizAttempt(
            QuizAttemptEntity(
                quizType = quizType,
                score = score,
                totalQuestions = total,
                percentage = percentage,
                passed = passed,
                timestamp = System.currentTimeMillis()
            )
        )
        courseDao.addStudyMinutes(10)
    }

    suspend fun toggleFlashcardMastery(word: String, currentMastered: Boolean) {
        courseDao.updateFlashcardMastery(word, !currentMastered)
    }

    suspend fun saveFlashcard(flashcard: SavedFlashcardEntity) {
        courseDao.insertFlashcard(flashcard)
    }

    suspend fun deleteFlashcard(word: String) {
        courseDao.deleteFlashcard(word)
    }

    fun getNoteForLesson(lessonId: String): Flow<StudentNoteEntity?> {
        return courseDao.getNoteForLesson(lessonId)
    }

    suspend fun saveNote(lessonId: String, lessonTitle: String, content: String) {
        courseDao.insertNote(
            StudentNoteEntity(
                lessonId = lessonId,
                lessonTitle = lessonTitle,
                noteContent = content,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun deleteNote(id: Int) {
        courseDao.deleteNote(id)
    }

    suspend fun updateStudentName(name: String) {
        courseDao.updateStudentName(name)
    }

    suspend fun unlockDiploma(score: Int) {
        val uniqueCode = "ALN-A2-" + UUID.randomUUID().toString().substring(0, 8).uppercase() + "-OTB"
        courseDao.unlockDiploma(uniqueCode, score, System.currentTimeMillis())
    }

    suspend fun addStudyMinutes(minutes: Int) {
        courseDao.addStudyMinutes(minutes)
    }
}
