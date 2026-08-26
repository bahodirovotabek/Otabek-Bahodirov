package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.DictionaryEntry
import com.example.data.model.SearchHistory
import kotlinx.coroutines.flow.Flow

@Dao
interface DictionaryDao {

    @Query("SELECT * FROM dictionary_entries ORDER BY uzbekWord ASC")
    fun getAllEntries(): Flow<List<DictionaryEntry>>

    @Query("SELECT * FROM dictionary_entries WHERE isFavorite = 1 ORDER BY uzbekWord ASC")
    fun getFavoriteEntries(): Flow<List<DictionaryEntry>>

    @Query("SELECT * FROM dictionary_entries WHERE id = :id")
    suspend fun getEntryById(id: Int): DictionaryEntry?

    @Query("""
        SELECT * FROM dictionary_entries 
        WHERE uzbekWord LIKE '%' || :query || '%' 
           OR uzbekCyrillic LIKE '%' || :query || '%' 
           OR englishWord LIKE '%' || :query || '%'
           OR definitionEn LIKE '%' || :query || '%'
        ORDER BY 
           CASE 
             WHEN uzbekWord LIKE :query || '%' THEN 1
             WHEN englishWord LIKE :query || '%' THEN 2
             WHEN uzbekCyrillic LIKE :query || '%' THEN 3
             ELSE 4
           END,
           uzbekWord ASC
    """)
    fun searchEntries(query: String): Flow<List<DictionaryEntry>>

    @Query("SELECT * FROM dictionary_entries WHERE category = :category ORDER BY uzbekWord ASC")
    fun getEntriesByCategory(category: String): Flow<List<DictionaryEntry>>

    @Query("SELECT COUNT(*) FROM dictionary_entries")
    suspend fun getEntryCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntries(entries: List<DictionaryEntry>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: DictionaryEntry): Long

    @Update
    suspend fun updateEntry(entry: DictionaryEntry)

    @Query("UPDATE dictionary_entries SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun toggleFavorite(id: Int, isFavorite: Boolean)

    @Query("UPDATE dictionary_entries SET viewCount = viewCount + 1 WHERE id = :id")
    suspend fun incrementViewCount(id: Int)

    @Query("DELETE FROM dictionary_entries WHERE id = :id")
    suspend fun deleteEntryById(id: Int)

    // Search History
    @Query("SELECT * FROM search_history ORDER BY timestamp DESC LIMIT 20")
    fun getSearchHistory(): Flow<List<SearchHistory>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSearchHistory(item: SearchHistory)

    @Query("DELETE FROM search_history WHERE id = :id")
    suspend fun deleteSearchHistoryById(id: Int)

    @Query("DELETE FROM search_history")
    suspend fun clearSearchHistory()
}
