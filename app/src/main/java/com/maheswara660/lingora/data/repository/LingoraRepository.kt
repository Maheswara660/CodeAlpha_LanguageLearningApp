package com.maheswara660.lingora.data.repository

import androidx.lifecycle.LiveData
import com.maheswara660.lingora.data.local.LingoraDatabase
import com.maheswara660.lingora.data.local.entity.UserProgressEntity
import com.maheswara660.lingora.data.local.entity.WordEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LingoraRepository(private val database: LingoraDatabase) {

    private val wordDao = database.wordDao()
    private val progressDao = database.userProgressDao()

    val allWordsLiveData: LiveData<List<WordEntity>> = wordDao.allWordsLiveData
    val userProgressLiveData: LiveData<UserProgressEntity> = progressDao.userProgressLiveData
    val customWordsLiveData: LiveData<List<WordEntity>> = wordDao.customWords

    fun getWordsByCategoryLiveData(category: String): LiveData<List<WordEntity>> {
        return wordDao.getWordsByCategory(category)
    }

    suspend fun getAllWordsSync(): List<WordEntity> = withContext(Dispatchers.IO) {
        wordDao.allWordsSync
    }

    suspend fun getWordsByCategorySync(category: String): List<WordEntity> = withContext(Dispatchers.IO) {
        wordDao.getWordsByCategorySync(category)
    }

    suspend fun getRandomUnlearnedWordsSync(): List<WordEntity> = withContext(Dispatchers.IO) {
        wordDao.getRandomUnlearnedWordsSync()
    }

    suspend fun insertWord(word: WordEntity): Long = withContext(Dispatchers.IO) {
        val id = wordDao.insertWord(word)
        id
    }

    suspend fun updateWord(word: WordEntity) = withContext(Dispatchers.IO) {
        wordDao.updateWord(word)
    }

    suspend fun deleteWord(word: WordEntity) = withContext(Dispatchers.IO) {
        wordDao.deleteWord(word)
    }

    suspend fun deleteWordById(id: Int) = withContext(Dispatchers.IO) {
        wordDao.deleteWordById(id)
    }

    suspend fun markWordLearned(word: WordEntity, learned: Boolean) = withContext(Dispatchers.IO) {
        if (word.isLearned != learned) {
            word.isLearned = learned
            wordDao.updateWord(word)
            if (learned) {
                progressDao.addXp(20)
                progressDao.incrementWordsLearned()
            }
        }
    }

    suspend fun toggleFavorite(word: WordEntity) = withContext(Dispatchers.IO) {
        word.isFavorite = !word.isFavorite
        wordDao.updateWord(word)
    }

    suspend fun recordQuizCompletion(score: Int, totalQuestions: Int) = withContext(Dispatchers.IO) {
        val earnedXp = score * 15
        progressDao.addXp(earnedXp)
        progressDao.incrementQuizzesCompleted()
        progressDao.updateHighScore(score * 10)
    }

    suspend fun getCategoryProgress(category: String): Pair<Int, Int> = withContext(Dispatchers.IO) {
        val learned = wordDao.getCategoryLearnedCountSync(category)
        val total = wordDao.getCategoryWordCountSync(category)
        Pair(learned, total)
    }

    suspend fun resetAllProgress() = withContext(Dispatchers.IO) {
        wordDao.resetAllLearnedStatus()
        progressDao.resetProgress()
    }
}
