package com.maheswara660.lingora.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.maheswara660.lingora.data.local.entity.WordEntity
import com.maheswara660.lingora.ui.components.FlashCardItem
import com.maheswara660.lingora.ui.components.NeonButton
import com.maheswara660.lingora.ui.components.NeonOutlinedButton
import com.maheswara660.lingora.ui.theme.CyberBackground
import com.maheswara660.lingora.ui.theme.DarkSlateCard
import com.maheswara660.lingora.ui.theme.ElectricPurple
import com.maheswara660.lingora.ui.theme.NeonCyan
import com.maheswara660.lingora.ui.theme.TextMuted
import com.maheswara660.lingora.ui.theme.TextPrimary
import com.maheswara660.lingora.ui.theme.TextSecondary
import com.maheswara660.lingora.ui.viewmodel.LingoraViewModel

@Composable
fun LessonScreen(
    viewModel: LingoraViewModel,
    initialCategory: String = "All"
) {
    val uiState by viewModel.uiState.collectAsState()
    val allWords: List<WordEntity> by viewModel.allWordsLiveData.observeAsState(emptyList())

    val categories = listOf("All", "Vocabulary", "Phrases", "Grammar")

    // Filter words based on selected category & search query
    val filteredWords = remember(allWords, uiState.selectedCategory, uiState.searchQuery) {
        allWords.filter { word ->
            val matchesCategory = (uiState.selectedCategory == "All" || word.category.equals(uiState.selectedCategory, ignoreCase = true))
            val query = uiState.searchQuery.trim().lowercase()
            val matchesSearch = query.isEmpty() ||
                    word.word.lowercase().contains(query) ||
                    word.translation.lowercase().contains(query)
            matchesCategory && matchesSearch
        }
    }

    var currentIndex by remember(filteredWords.size, uiState.selectedCategory) { mutableStateOf(0) }
    val currentWord: WordEntity? = filteredWords.getOrNull(currentIndex)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberBackground)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // TOP HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "DAILY LESSONS",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = NeonCyan,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "Master words via interactive flashcards",
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }

            if (filteredWords.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = ElectricPurple.copy(alpha = 0.15f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, ElectricPurple)
                ) {
                    Text(
                        text = "${currentIndex + 1} / ${filteredWords.size}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = ElectricPurple,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }

        // CATEGORY SELECTOR CHIPS
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { category ->
                val isSelected = uiState.selectedCategory == category
                Surface(
                    modifier = Modifier.clickable {
                        viewModel.setSelectedCategory(category)
                        currentIndex = 0
                    },
                    shape = RoundedCornerShape(4.dp),
                    color = if (isSelected) NeonCyan else DarkSlateCard,
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (isSelected) NeonCyan else ElectricPurple.copy(alpha = 0.5f)
                    )
                ) {
                    Text(
                        text = category,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) CyberBackground else TextPrimary,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
            }
        }

        // SEARCH BAR
        OutlinedTextField(
            value = uiState.searchQuery,
            onValueChange = { viewModel.setSearchQuery(it) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search words or translations...", color = TextMuted) },
            leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = null, tint = NeonCyan) },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = DarkSlateCard,
                unfocusedContainerColor = DarkSlateCard,
                focusedBorderColor = NeonCyan,
                unfocusedBorderColor = DarkSlateCard,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary
            ),
            shape = RoundedCornerShape(6.dp)
        )

        // FLASHCARD CONTAINER
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            if (filteredWords.isEmpty()) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "No words found in this category",
                        fontSize = 16.sp,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Try changing category or adding a custom word!",
                        fontSize = 12.sp,
                        color = TextMuted
                    )
                }
            } else if (currentWord != null) {
                FlashCardItem(
                    word = currentWord,
                    onSpeak = { text, lang -> viewModel.speak(text, lang) },
                    onToggleLearned = { word, learned -> viewModel.markWordLearned(word, learned) },
                    onToggleFavorite = { word -> viewModel.toggleFavorite(word) }
                )
            }
        }

        // NEXT / PREVIOUS NAVIGATION CONTROLS
        if (filteredWords.isNotEmpty()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NeonOutlinedButton(
                    text = "PREVIOUS",
                    onClick = {
                        if (currentIndex > 0) currentIndex--
                    },
                    icon = Icons.Default.ArrowBack,
                    borderColor = if (currentIndex > 0) NeonCyan else TextMuted,
                    textColor = if (currentIndex > 0) NeonCyan else TextMuted,
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(16.dp))

                NeonButton(
                    text = "NEXT WORD",
                    onClick = {
                        if (currentIndex < filteredWords.size - 1) {
                            currentIndex++
                        } else {
                            currentIndex = 0
                        }
                    },
                    icon = Icons.Default.ArrowForward,
                    containerColor = ElectricPurple,
                    contentColor = TextPrimary,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
