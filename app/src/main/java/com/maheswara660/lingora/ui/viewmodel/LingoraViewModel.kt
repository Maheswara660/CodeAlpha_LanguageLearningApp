package com.maheswara660.lingora.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.maheswara660.lingora.data.local.LingoraDatabase
import com.maheswara660.lingora.data.local.entity.UserProgressEntity
import com.maheswara660.lingora.data.local.entity.WordEntity
import com.maheswara660.lingora.data.repository.LingoraRepository
import com.maheswara660.lingora.util.TtsManager
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class QuizQuestion(
    val wordId: Int,
    val questionWord: String,
    val phonetic: String,
    val correctTranslation: String,
    val options: List<String>,
    val explanation: String,
    val category: String
)

data class CategoryStat(
    val categoryName: String,
    val learnedCount: Int,
    val totalCount: Int
)

data class LingoraUiState(
    val selectedCategory: String = "All",
    val searchQuery: String = "",
    val activeQuizQuestions: List<QuizQuestion> = emptyList(),
    val currentQuizIndex: Int = 0,
    val quizScore: Int = 0,
    val isQuizFinished: Boolean = false,
    val selectedOption: String? = null,
    val isAnswerChecked: Boolean = false,
    val categoryStats: List<CategoryStat> = emptyList(),
    val speechRate: Float = 0.9f
)

class LingoraViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: LingoraRepository
    val ttsManager: TtsManager = TtsManager(application)

    val allWordsLiveData: LiveData<List<WordEntity>>
    val userProgressLiveData: LiveData<UserProgressEntity>
    val customWordsLiveData: LiveData<List<WordEntity>>

    private val _uiState = MutableStateFlow(LingoraUiState())
    val uiState: StateFlow<LingoraUiState> = _uiState.asStateFlow()

    private val _toastEvent = MutableSharedFlow<String>()
    val toastEvent: SharedFlow<String> = _toastEvent.asSharedFlow()

    init {
        val db = LingoraDatabase.getInstance(application)
        repository = LingoraRepository(db)
        allWordsLiveData = repository.allWordsLiveData
        userProgressLiveData = repository.userProgressLiveData
        customWordsLiveData = repository.customWordsLiveData

        refreshCategoryStats()
    }

    fun setSelectedCategory(category: String) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun refreshCategoryStats() {
        viewModelScope.launch {
            val categories = listOf("Vocabulary", "Grammar", "Phrases")
            val stats = categories.map { category ->
                val (learned, total) = repository.getCategoryProgress(category)
                CategoryStat(category, learned, total)
            }
            _uiState.update { it.copy(categoryStats = stats) }
        }
    }

    fun speak(text: String, language: String = "Spanish") {
        ttsManager.speak(text, language)
    }

    fun setSpeechRate(rate: Float) {
        ttsManager.setSpeechRate(rate)
        _uiState.update { it.copy(speechRate = rate) }
    }

    fun markWordLearned(word: WordEntity, learned: Boolean) {
        viewModelScope.launch {
            repository.markWordLearned(word, learned)
            refreshCategoryStats()
            val msg = if (learned) "Mastered '${word.word}'! +20 XP" else "Marked as unlearned"
            _toastEvent.emit(msg)
        }
    }

    fun toggleFavorite(word: WordEntity) {
        viewModelScope.launch {
            repository.toggleFavorite(word)
        }
    }

    fun addCustomWord(
        wordStr: String,
        translationStr: String,
        phoneticStr: String,
        categoryStr: String,
        languageStr: String,
        exampleStr: String,
        explanationStr: String
    ) {
        if (wordStr.isBlank() || translationStr.isBlank()) {
            viewModelScope.launch {
                _toastEvent.emit("Please enter both Word and Translation!")
            }
            return
        }

        viewModelScope.launch {
            val newWord = WordEntity(
                0,
                wordStr.trim(),
                translationStr.trim(),
                if (phoneticStr.isBlank()) wordStr.lowercase() else phoneticStr.trim(),
                if (categoryStr.isBlank()) "Vocabulary" else categoryStr,
                if (languageStr.isBlank()) "Spanish" else languageStr,
                exampleStr.trim(),
                explanationStr.trim(),
                false,
                false,
                true,
                0,
                System.currentTimeMillis()
            )
            repository.insertWord(newWord)
            refreshCategoryStats()
            _toastEvent.emit("Added '${newWord.word}' to your custom words!")
        }
    }

    fun deleteWord(word: WordEntity) {
        viewModelScope.launch {
            repository.deleteWord(word)
            refreshCategoryStats()
            _toastEvent.emit("Deleted '${word.word}'")
        }
    }

    // --- QUIZ GENERATOR ---
    fun startQuiz(categoryFilter: String = "All") {
        viewModelScope.launch {
            val allWords = if (categoryFilter == "All") {
                repository.getAllWordsSync()
            } else {
                repository.getWordsByCategorySync(categoryFilter)
            }

            if (allWords.size < 2) {
                _toastEvent.emit("Need at least 2 words to generate a Quiz!")
                return@launch
            }

            val shuffledWords = allWords.shuffled()
            val questions = shuffledWords.take(5).map { targetWord ->
                val wrongOptions = allWords
                    .filter { it.id != targetWord.id }
                    .map { it.translation }
                    .distinct()
                    .shuffled()
                    .take(3)

                val options = (wrongOptions + targetWord.translation).shuffled()

                QuizQuestion(
                    wordId = targetWord.id,
                    questionWord = targetWord.word,
                    phonetic = targetWord.phonetic,
                    correctTranslation = targetWord.translation,
                    options = options,
                    explanation = targetWord.explanation.ifBlank { targetWord.exampleSentence },
                    category = targetWord.category
                )
            }

            _uiState.update {
                it.copy(
                    activeQuizQuestions = questions,
                    currentQuizIndex = 0,
                    quizScore = 0,
                    isQuizFinished = false,
                    selectedOption = null,
                    isAnswerChecked = false
                )
            }
        }
    }

    fun selectQuizOption(option: String) {
        if (_uiState.value.isAnswerChecked) return
        _uiState.update { it.copy(selectedOption = option) }
    }

    fun checkQuizAnswer() {
        val state = _uiState.value
        val currentQ = state.activeQuizQuestions.getOrNull(state.currentQuizIndex) ?: return
        val isCorrect = state.selectedOption == currentQ.correctTranslation

        val newScore = if (isCorrect) state.quizScore + 1 else state.quizScore

        _uiState.update {
            it.copy(
                quizScore = newScore,
                isAnswerChecked = true
            )
        }
    }

    fun nextQuizQuestion() {
        val state = _uiState.value
        val nextIndex = state.currentQuizIndex + 1

        if (nextIndex >= state.activeQuizQuestions.size) {
            // Quiz finished
            viewModelScope.launch {
                repository.recordQuizCompletion(state.quizScore, state.activeQuizQuestions.size)
                refreshCategoryStats()
            }
            _uiState.update {
                it.copy(
                    isQuizFinished = true,
                    isAnswerChecked = false,
                    selectedOption = null
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    currentQuizIndex = nextIndex,
                    selectedOption = null,
                    isAnswerChecked = false
                )
            }
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
            refreshCategoryStats()
            _toastEvent.emit("App progress has been reset.")
        }
    }

    override fun onCleared() {
        super.onCleared()
        ttsManager.shutdown()
    }
}
