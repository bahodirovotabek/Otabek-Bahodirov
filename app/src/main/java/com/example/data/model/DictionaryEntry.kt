package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dictionary_entries")
data class DictionaryEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val uzbekWord: String,         // Latin (e.g. "O'qituvchi", "Salom")
    val uzbekCyrillic: String,     // Cyrillic (e.g. "Ўқитувчи", "Салом")
    val englishWord: String,       // English (e.g. "Teacher", "Hello")
    val partOfSpeech: String,      // noun, verb, adjective, adverb, phrase, etc.
    val uzbekIpa: String,          // Phonetic IPA for Uzbek (e.g. "[oʁituwtʃi]")
    val englishIpa: String,        // Phonetic IPA for English (e.g. "[ˈtiːtʃər]")
    val definitionUz: String,      // Uzbek explanation/context
    val definitionEn: String,      // English explanation/context
    val exampleSentenceUz: String, // Example sentence in Uzbek
    val exampleSentenceEn: String, // Example sentence in English
    val category: String,          // Daily Life, Greetings, Travel, etc.
    val level: String = "A1",      // A1, A2, B1, B2, C1
    val synonymsUz: String = "",
    val synonymsEn: String = "",
    val isFavorite: Boolean = false,
    val isCustom: Boolean = false,
    val viewCount: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
)
