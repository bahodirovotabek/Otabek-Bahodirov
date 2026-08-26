package com.example.data.repository

import com.example.data.db.AppDatabase
import com.example.data.db.DictionaryDao
import com.example.data.model.DictionaryEntry
import com.example.data.model.SearchHistory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class DictionaryRepository(private val dao: DictionaryDao) {

    val allEntries: Flow<List<DictionaryEntry>> = dao.getAllEntries()
    val favoriteEntries: Flow<List<DictionaryEntry>> = dao.getFavoriteEntries()
    val searchHistory: Flow<List<SearchHistory>> = dao.getSearchHistory()

    fun searchEntries(query: String): Flow<List<DictionaryEntry>> {
        return dao.searchEntries(query)
    }

    fun getEntriesByCategory(category: String): Flow<List<DictionaryEntry>> {
        return dao.getEntriesByCategory(category)
    }

    suspend fun getEntryById(id: Int): DictionaryEntry? = withContext(Dispatchers.IO) {
        dao.getEntryById(id)
    }

    suspend fun insertEntry(entry: DictionaryEntry): Long = withContext(Dispatchers.IO) {
        dao.insertEntry(entry)
    }

    suspend fun updateEntry(entry: DictionaryEntry) = withContext(Dispatchers.IO) {
        dao.updateEntry(entry)
    }

    suspend fun toggleFavorite(id: Int, isFavorite: Boolean) = withContext(Dispatchers.IO) {
        dao.toggleFavorite(id, isFavorite)
    }

    suspend fun incrementViewCount(id: Int) = withContext(Dispatchers.IO) {
        dao.incrementViewCount(id)
    }

    suspend fun deleteEntry(id: Int) = withContext(Dispatchers.IO) {
        dao.deleteEntryById(id)
    }

    suspend fun addSearchHistory(query: String) = withContext(Dispatchers.IO) {
        if (query.isNotBlank()) {
            dao.insertSearchHistory(SearchHistory(query = query.trim()))
        }
    }

    suspend fun deleteSearchHistoryItem(id: Int) = withContext(Dispatchers.IO) {
        dao.deleteSearchHistoryById(id)
    }

    suspend fun clearSearchHistory() = withContext(Dispatchers.IO) {
        dao.clearSearchHistory()
    }

    suspend fun checkAndInitializeData() = withContext(Dispatchers.IO) {
        AppDatabase.populateDatabase(dao)
    }
}
