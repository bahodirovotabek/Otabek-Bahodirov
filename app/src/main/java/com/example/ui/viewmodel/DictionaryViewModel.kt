package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.AudioPronunciationManager
import com.example.data.db.AppDatabase
import com.example.data.model.DictionaryEntry
import com.example.data.model.SearchHistory
import com.example.data.repository.DictionaryRepository
import com.example.util.UzbekTransliterator
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

enum class SearchLanguageMode {
    ALL,
    UZBEK_TO_ENGLISH,
    ENGLISH_TO_UZBEK
}

enum class ScriptFilter {
    BOTH,
    LATIN,
    CYRILLIC
}

data class QuizQuestion(
    val entry: DictionaryEntry,
    val options: List<String>,
    val correctIndex: Int,
    val isEnglishToUzbek: Boolean
)

data class QuizState(
    val currentQuestion: QuizQuestion? = null,
    val selectedOptionIndex: Int? = null,
    val isAnswerChecked: Boolean = false,
    val isCorrect: Boolean = false,
    val score: Int = 0,
    val streak: Int = 0,
    val totalAnswered: Int = 0
)

class DictionaryViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: DictionaryRepository
    val audioManager: AudioPronunciationManager = AudioPronunciationManager(application)

    init {
        val db = AppDatabase.getDatabase(application, viewModelScope)
        repository = DictionaryRepository(db.dictionaryDao())
        viewModelScope.launch {
            repository.checkAndInitializeData()
        }
    }

    val isSpeaking: StateFlow<Boolean> = audioManager.isSpeaking
    val activeWord: StateFlow<String?> = audioManager.activeWord

    val isSlowAudioMode = MutableStateFlow(false)
    val searchQuery = MutableStateFlow("")
    val selectedCategory = MutableStateFlow<String?>(null)
    val languageMode = MutableStateFlow(SearchLanguageMode.ALL)
    val scriptFilter = MutableStateFlow(ScriptFilter.BOTH)

    val selectedEntryForDetail = MutableStateFlow<DictionaryEntry?>(null)
    val isAddWordDialogOpen = MutableStateFlow(false)

    // Transliterator screen state
    val transliteratorInput = MutableStateFlow("")
    val isTransliteratorLatinToCyrillic = MutableStateFlow(true)

    // All entries
    val allEntries: StateFlow<List<DictionaryEntry>> = repository.allEntries
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteEntries: StateFlow<List<DictionaryEntry>> = repository.favoriteEntries
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val searchHistory: StateFlow<List<SearchHistory>> = repository.searchHistory
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Word of the day based on day of year
    val wordOfTheDay: StateFlow<DictionaryEntry?> = allEntries.combine(MutableStateFlow(Unit)) { entries, _ ->
        if (entries.isNotEmpty()) {
            val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
            entries[dayOfYear % entries.size]
        } else null
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // Filtered entries
    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val filteredEntries: StateFlow<List<DictionaryEntry>> = combine(
        searchQuery.debounce(150),
        selectedCategory,
        languageMode,
        allEntries
    ) { query, category, langMode, entries ->
        var list = entries

        if (!category.isNullOrBlank()) {
            list = list.filter { it.category.equals(category, ignoreCase = true) }
        }

        if (query.isNotBlank()) {
            val cleanQuery = query.trim().lowercase()
            val cyrillicQuery = UzbekTransliterator.toCyrillic(cleanQuery)
            val latinQuery = UzbekTransliterator.toLatin(cleanQuery)

            list = list.filter { entry ->
                when (langMode) {
                    SearchLanguageMode.UZBEK_TO_ENGLISH -> {
                        entry.uzbekWord.lowercase().contains(cleanQuery) ||
                                entry.uzbekWord.lowercase().contains(latinQuery) ||
                                entry.uzbekCyrillic.lowercase().contains(cleanQuery) ||
                                entry.uzbekCyrillic.lowercase().contains(cyrillicQuery)
                    }
                    SearchLanguageMode.ENGLISH_TO_UZBEK -> {
                        entry.englishWord.lowercase().contains(cleanQuery) ||
                                entry.definitionEn.lowercase().contains(cleanQuery)
                    }
                    SearchLanguageMode.ALL -> {
                        entry.uzbekWord.lowercase().contains(cleanQuery) ||
                                entry.uzbekWord.lowercase().contains(latinQuery) ||
                                entry.uzbekCyrillic.lowercase().contains(cleanQuery) ||
                                entry.uzbekCyrillic.lowercase().contains(cyrillicQuery) ||
                                entry.englishWord.lowercase().contains(cleanQuery) ||
                                entry.definitionEn.lowercase().contains(cleanQuery) ||
                                entry.definitionUz.lowercase().contains(cleanQuery)
                    }
                }
            }
        }

        list
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Quiz State
    private val _quizState = MutableStateFlow(QuizState())
    val quizState: StateFlow<QuizState> = _quizState.asStateFlow()

    fun startOrNextQuiz() {
        val entries = allEntries.value
        if (entries.size < 4) return

        val isEnglishToUzbek = (0..1).random() == 0
        val targetEntry = entries.random()
        val otherEntries = entries.filter { it.id != targetEntry.id }.shuffled().take(3)

        val optionsList: List<String>
        val correctIndex: Int

        if (isEnglishToUzbek) {
            val options = (otherEntries.map { it.uzbekWord } + targetEntry.uzbekWord).shuffled()
            correctIndex = options.indexOf(targetEntry.uzbekWord)
            optionsList = options
        } else {
            val options = (otherEntries.map { it.englishWord } + targetEntry.englishWord).shuffled()
            correctIndex = options.indexOf(targetEntry.englishWord)
            optionsList = options
        }

        val question = QuizQuestion(
            entry = targetEntry,
            options = optionsList,
            correctIndex = correctIndex,
            isEnglishToUzbek = isEnglishToUzbek
        )

        _quizState.value = _quizState.value.copy(
            currentQuestion = question,
            selectedOptionIndex = null,
            isAnswerChecked = false,
            isCorrect = false
        )
    }

    fun selectQuizAnswer(index: Int) {
        val current = _quizState.value.currentQuestion ?: return
        if (_quizState.value.isAnswerChecked) return

        val isCorrect = index == current.correctIndex
        val newScore = if (isCorrect) _quizState.value.score + 10 else _quizState.value.score
        val newStreak = if (isCorrect) _quizState.value.streak + 1 else 0

        _quizState.value = _quizState.value.copy(
            selectedOptionIndex = index,
            isAnswerChecked = true,
            isCorrect = isCorrect,
            score = newScore,
            streak = newStreak,
            totalAnswered = _quizState.value.totalAnswered + 1
        )

        // Pronounce the correct word for learning
        if (current.isEnglishToUzbek) {
            audioManager.speakUzbek(current.entry.uzbekWord, isSlowAudioMode.value)
        } else {
            audioManager.speakEnglish(current.entry.englishWord, isSlowAudioMode.value)
        }
    }

    fun playUzbekAudio(word: String) {
        audioManager.speakUzbek(word, isSlowAudioMode.value)
    }

    fun playEnglishAudio(word: String) {
        audioManager.speakEnglish(word, isSlowAudioMode.value)
    }

    fun toggleSlowAudioMode() {
        isSlowAudioMode.value = !isSlowAudioMode.value
    }

    fun toggleFavorite(entry: DictionaryEntry) {
        viewModelScope.launch {
            repository.toggleFavorite(entry.id, !entry.isFavorite)
            if (selectedEntryForDetail.value?.id == entry.id) {
                selectedEntryForDetail.value = selectedEntryForDetail.value?.copy(
                    isFavorite = !entry.isFavorite
                )
            }
        }
    }

    fun recordSearch(query: String) {
        if (query.isNotBlank()) {
            viewModelScope.launch {
                repository.addSearchHistory(query)
            }
        }
    }

    fun clearSearchHistory() {
        viewModelScope.launch {
            repository.clearSearchHistory()
        }
    }

    fun deleteHistoryItem(id: Int) {
        viewModelScope.launch {
            repository.deleteSearchHistoryItem(id)
        }
    }

    fun selectEntry(entry: DictionaryEntry) {
        selectedEntryForDetail.value = entry
        viewModelScope.launch {
            repository.incrementViewCount(entry.id)
        }
    }

    fun addNewWord(
        uzbekWord: String,
        englishWord: String,
        partOfSpeech: String,
        category: String,
        uzbekIpa: String,
        englishIpa: String,
        definitionUz: String,
        definitionEn: String,
        exampleSentenceUz: String,
        exampleSentenceEn: String
    ) {
        viewModelScope.launch {
            val cyrillic = UzbekTransliterator.toCyrillic(uzbekWord)
            val newEntry = DictionaryEntry(
                uzbekWord = uzbekWord.trim(),
                uzbekCyrillic = cyrillic,
                englishWord = englishWord.trim(),
                partOfSpeech = partOfSpeech.ifBlank { "noun" },
                uzbekIpa = uzbekIpa.ifBlank { "[${uzbekWord.lowercase()}]" },
                englishIpa = englishIpa.ifBlank { "[${englishWord.lowercase()}]" },
                definitionUz = definitionUz.trim(),
                definitionEn = definitionEn.trim(),
                exampleSentenceUz = exampleSentenceUz.trim(),
                exampleSentenceEn = exampleSentenceEn.trim(),
                category = category.ifBlank { "Custom" },
                isCustom = true
            )
            repository.insertEntry(newEntry)
            isAddWordDialogOpen.value = false
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioManager.destroy()
    }
}
