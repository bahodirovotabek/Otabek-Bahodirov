package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.AudioPronunciationManager
import com.example.data.db.AppDatabase
import com.example.data.db.CourseCurriculumData
import com.example.data.model.*
import com.example.data.repository.CourseRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class CourseScreen {
    object ModulesOverview : CourseScreen()
    data class ModuleDetail(val moduleId: Int) : CourseScreen()
    data class LessonView(val lessonId: String) : CourseScreen()
    data class ModuleQuizView(val moduleId: Int) : CourseScreen()
    object FinalExamView : CourseScreen()
    object FlashcardsTrainer : CourseScreen()
    object GrammarHandbook : CourseScreen()
    object DiplomaCertificate : CourseScreen()
    object StudentProfileAndNotes : CourseScreen()
}

class CourseViewModel(application: Application) : AndroidViewModel(application) {

    private val courseDao = AppDatabase.getDatabase(application, viewModelScope).courseDao()
    private val repository = CourseRepository(courseDao)
    val audioManager = AudioPronunciationManager(application)

    val modules: List<CourseModule> = repository.modules
    val finalDiplomaExam: FinalDiplomaExam = repository.finalDiplomaExam

    // Navigation & Current Screen
    private val _currentScreen = MutableStateFlow<CourseScreen>(CourseScreen.ModulesOverview)
    val currentScreen: StateFlow<CourseScreen> = _currentScreen.asStateFlow()

    // Active Selection State
    val selectedLesson = MutableStateFlow<Lesson?>(null)
    val selectedModule = MutableStateFlow<CourseModule?>(null)

    // Speech Audio States
    val isSpeaking: StateFlow<Boolean> = audioManager.isSpeaking
    val activeSpeakingWord: StateFlow<String?> = audioManager.activeWord

    // Database Observables
    val lessonProgressList = repository.allLessonProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val quizAttempts = repository.allQuizAttempts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedFlashcards = repository.allSavedFlashcards
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val studentNotes = repository.allNotes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val userProfile = repository.userProfile
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            UserProfileEntity(
                id = 1,
                studentName = "Otabek Bahodirov",
                email = "bahodirovotabek367@gmail.com",
                streakDays = 5,
                totalMinutes = 240,
                isDiplomaUnlocked = false,
                certificateCode = "ALN-A2-ENG-9481-OTB"
            )
        )

    val courseStats: StateFlow<CourseStats> = combine(
        lessonProgressList,
        savedFlashcards,
        quizAttempts,
        userProfile
    ) { progress, flashcards, attempts, profile ->
        val mastered = flashcards.count { it.isMastered }
        repository.getCourseStats(progress, mastered, attempts.size, profile)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        CourseStats(
            totalLessons = 24,
            completedLessons = 0,
            totalModules = 6,
            completedModules = 0,
            overallProgressPercent = 0,
            totalVocabulary = 18,
            masteredVocabulary = 0,
            quizzesTaken = 0,
            isDiplomaEarned = false,
            certificateCode = "ALN-A2-ENG-9481-OTB",
            finalScore = 0
        )
    )

    // Quiz & Exam Session State
    val activeQuestionIndex = MutableStateFlow(0)
    val userSelectedAnswers = MutableStateFlow<Map<Int, Int>>(emptyMap()) // QuestionIndex -> OptionIndex
    val isQuizSubmitted = MutableStateFlow(false)
    val quizScorePercentage = MutableStateFlow(0)
    val quizPassed = MutableStateFlow(false)

    // Flashcard Trainer State
    val flashcardCurrentIndex = MutableStateFlow(0)
    val isFlashcardFlipped = MutableStateFlow(false)
    val flashcardFilterMastered = MutableStateFlow(false)

    // Grammar Handbook Search
    val grammarSearchQuery = MutableStateFlow("")

    // Notes for active lesson
    val activeLessonNoteText = MutableStateFlow("")

    // Dialog Controls
    val isEditNameDialogOpen = MutableStateFlow(false)
    val isCertificateVerificationOpen = MutableStateFlow(false)

    init {
        // Pre-select first module if needed
        selectedModule.value = modules.firstOrNull()
    }

    // Navigation Helpers
    fun navigateTo(screen: CourseScreen) {
        audioManager.stop()
        _currentScreen.value = screen
    }

    fun openModule(module: CourseModule) {
        selectedModule.value = module
        navigateTo(CourseScreen.ModuleDetail(module.id))
    }

    fun openLesson(lesson: Lesson) {
        selectedLesson.value = lesson
        selectedModule.value = repository.getModule(lesson.moduleId)
        // Load note if any
        viewModelScope.launch {
            repository.getNoteForLesson(lesson.id).collect { note ->
                activeLessonNoteText.value = note?.noteContent ?: ""
            }
        }
        navigateTo(CourseScreen.LessonView(lesson.id))
    }

    fun startModuleQuiz(moduleId: Int) {
        val module = repository.getModule(moduleId) ?: return
        selectedModule.value = module
        activeQuestionIndex.value = 0
        userSelectedAnswers.value = emptyMap()
        isQuizSubmitted.value = false
        quizScorePercentage.value = 0
        quizPassed.value = false
        navigateTo(CourseScreen.ModuleQuizView(moduleId))
    }

    fun startFinalExam() {
        activeQuestionIndex.value = 0
        userSelectedAnswers.value = emptyMap()
        isQuizSubmitted.value = false
        quizScorePercentage.value = 0
        quizPassed.value = false
        navigateTo(CourseScreen.FinalExamView)
    }

    fun selectQuizAnswer(questionIndex: Int, optionIndex: Int) {
        if (!isQuizSubmitted.value) {
            val updated = userSelectedAnswers.value.toMutableMap()
            updated[questionIndex] = optionIndex
            userSelectedAnswers.value = updated
        }
    }

    fun submitModuleQuiz(module: CourseModule) {
        val questions = module.quiz.questions
        var correctCount = 0
        questions.forEachIndexed { index, q ->
            val chosen = userSelectedAnswers.value[index]
            if (chosen != null && chosen == q.correctIndex) {
                correctCount++
            }
        }
        val percentage = if (questions.isNotEmpty()) (correctCount * 100) / questions.size else 0
        val passed = percentage >= module.quiz.passingScorePercent

        quizScorePercentage.value = percentage
        quizPassed.value = passed
        isQuizSubmitted.value = true

        viewModelScope.launch {
            repository.recordQuizAttempt(
                quizType = "Module ${module.id}",
                score = correctCount,
                total = questions.size,
                percentage = percentage,
                passed = passed
            )
        }
    }

    fun submitFinalExam() {
        val questions = finalDiplomaExam.questions
        var correctCount = 0
        questions.forEachIndexed { index, q ->
            val chosen = userSelectedAnswers.value[index]
            if (chosen != null && chosen == q.correctIndex) {
                correctCount++
            }
        }
        val percentage = if (questions.isNotEmpty()) (correctCount * 100) / questions.size else 0
        val passed = percentage >= finalDiplomaExam.passingScorePercent

        quizScorePercentage.value = percentage
        quizPassed.value = passed
        isQuizSubmitted.value = true

        viewModelScope.launch {
            repository.recordQuizAttempt(
                quizType = "FINAL_DIPLOMA_EXAM",
                score = correctCount,
                total = questions.size,
                percentage = percentage,
                passed = passed
            )
            if (passed) {
                repository.unlockDiploma(percentage)
            }
        }
    }

    fun completeCurrentLesson() {
        val lesson = selectedLesson.value ?: return
        viewModelScope.launch {
            repository.completeLesson(lesson.id, lesson.moduleId, 100)
        }
    }

    fun toggleLessonStatus(lessonId: String, moduleId: Int, currentlyCompleted: Boolean) {
        viewModelScope.launch {
            if (currentlyCompleted) {
                repository.resetLesson(lessonId)
            } else {
                repository.completeLesson(lessonId, moduleId)
            }
        }
    }

    // Audio & TTS Actions
    fun speakEnglish(text: String, isSlow: Boolean = false) {
        audioManager.speakEnglish(text, isSlow)
    }

    fun speakUzbek(text: String, isSlow: Boolean = false) {
        audioManager.speakUzbek(text, isSlow)
    }

    fun stopAudio() {
        audioManager.stop()
    }

    // Flashcard Actions
    fun flipFlashcard() {
        isFlashcardFlipped.value = !isFlashcardFlipped.value
    }

    fun nextFlashcard(deckSize: Int) {
        if (deckSize > 0) {
            isFlashcardFlipped.value = false
            flashcardCurrentIndex.value = (flashcardCurrentIndex.value + 1) % deckSize
        }
    }

    fun prevFlashcard(deckSize: Int) {
        if (deckSize > 0) {
            isFlashcardFlipped.value = false
            flashcardCurrentIndex.value = if (flashcardCurrentIndex.value - 1 < 0) deckSize - 1 else flashcardCurrentIndex.value - 1
        }
    }

    fun toggleFlashcardMastery(word: String, currentMastered: Boolean) {
        viewModelScope.launch {
            repository.toggleFlashcardMastery(word, currentMastered)
        }
    }

    fun addCustomFlashcard(word: String, phonetics: String, meaningEn: String, meaningUz: String, partOfSpeech: String, example: String) {
        viewModelScope.launch {
            repository.saveFlashcard(
                SavedFlashcardEntity(
                    word = word.trim(),
                    phonetics = phonetics.trim(),
                    meaningEn = meaningEn.trim(),
                    meaningUz = meaningUz.trim(),
                    partOfSpeech = partOfSpeech.trim(),
                    exampleSentence = example.trim(),
                    isMastered = false
                )
            )
        }
    }

    fun deleteFlashcard(word: String) {
        viewModelScope.launch {
            repository.deleteFlashcard(word)
        }
    }

    // Notes Actions
    fun saveActiveLessonNote(content: String) {
        val lesson = selectedLesson.value ?: return
        viewModelScope.launch {
            repository.saveNote(lesson.id, "${lesson.lessonNumber}: ${lesson.title}", content)
        }
    }

    fun deleteNote(id: Int) {
        viewModelScope.launch {
            repository.deleteNote(id)
        }
    }

    fun updateStudentName(name: String) {
        viewModelScope.launch {
            repository.updateStudentName(name.trim())
            isEditNameDialogOpen.value = false
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioManager.destroy()
    }
}
