package com.example.data.model

data class CourseModule(
    val id: Int,
    val title: String,
    val subtitle: String,
    val description: String,
    val durationMinutes: Int,
    val lessonsCount: Int,
    val iconName: String,
    val accentColorHex: Long,
    val lessons: List<Lesson>,
    val quiz: ModuleQuiz
)

data class Lesson(
    val id: String,
    val moduleId: Int,
    val lessonNumber: String,
    val title: String,
    val cefrLevel: String = "A2",
    val estimatedMinutes: Int = 15,
    val overview: String,
    val grammarTopic: String = "Grammar Application",
    val grammarExplanation: String = "Grammar rules and applied structures for this lesson.",
    val grammarFormula: String? = null,
    val grammarRules: List<GrammarRule> = emptyList(),
    val vocabularyList: List<A2VocabularyItem> = emptyList(),
    val dialogueScript: List<DialogueLine>? = null,
    val readingPassage: ReadingPassage? = null,
    val practiceExercises: List<PracticeExercise> = emptyList(),
    val keyTakeaways: List<String> = emptyList()
)

data class GrammarRule(
    val ruleTitle: String,
    val explanation: String,
    val formulaPattern: String? = null,
    val examples: List<GrammarExample> = emptyList(),
    val table: GrammarTable? = null
)

data class GrammarExample(
    val sentenceEn: String,
    val sentenceTranslation: String,
    val highlightedPart: String
)

data class GrammarTable(
    val title: String,
    val headers: List<String>,
    val rows: List<List<String>>
)

data class A2VocabularyItem(
    val word: String,
    val phonetics: String,
    val partOfSpeech: String,
    val meaningEn: String,
    val meaningUz: String,
    val exampleSentence: String,
    val exampleTranslation: String,
    val topicTag: String = "General"
)

data class DialogueLine(
    val speaker: String,
    val role: String = "",
    val textEn: String,
    val textUz: String,
    val isPrimarySpeaker: Boolean = true
)

data class ReadingPassage(
    val title: String,
    val contentEn: String,
    val contentUz: String,
    val comprehensionQuestions: List<PracticeExercise> = emptyList()
)

data class PracticeExercise(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val hint: String? = null
)

data class ModuleQuiz(
    val moduleId: Int,
    val title: String,
    val passingScorePercent: Int = 75,
    val questions: List<PracticeExercise>
)

data class FinalDiplomaExam(
    val examTitle: String = "Alison Diploma in English (A2 Level) - Comprehensive Final Assessment",
    val totalQuestions: Int = 20,
    val timeLimitMinutes: Int = 30,
    val passingScorePercent: Int = 80,
    val questions: List<PracticeExercise>
)

data class CourseStats(
    val totalLessons: Int,
    val completedLessons: Int,
    val totalModules: Int,
    val completedModules: Int,
    val overallProgressPercent: Int,
    val totalVocabulary: Int,
    val masteredVocabulary: Int,
    val quizzesTaken: Int,
    val isDiplomaEarned: Boolean,
    val certificateCode: String,
    val finalScore: Int
)
