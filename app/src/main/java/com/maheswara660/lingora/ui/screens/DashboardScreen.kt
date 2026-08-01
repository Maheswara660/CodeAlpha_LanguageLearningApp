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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.maheswara660.lingora.data.local.entity.UserProgressEntity
import com.maheswara660.lingora.data.local.entity.WordEntity
import com.maheswara660.lingora.ui.components.NeonCard
import com.maheswara660.lingora.ui.components.StatBadge
import com.maheswara660.lingora.ui.theme.CyberBackground
import com.maheswara660.lingora.ui.theme.DarkSlateCard
import com.maheswara660.lingora.ui.theme.ElectricPurple
import com.maheswara660.lingora.ui.theme.NeonCyan
import com.maheswara660.lingora.ui.theme.NeonEmerald
import com.maheswara660.lingora.ui.theme.NeonPink
import com.maheswara660.lingora.ui.theme.NeonYellow
import com.maheswara660.lingora.ui.theme.TextPrimary
import com.maheswara660.lingora.ui.theme.TextSecondary
import com.maheswara660.lingora.ui.viewmodel.LingoraViewModel

@Composable
fun DashboardScreen(
    viewModel: LingoraViewModel,
    onNavigateToLesson: (String) -> Unit,
    onNavigateToQuiz: () -> Unit,
    onNavigateToAddWord: () -> Unit
) {
    val progressState by viewModel.userProgressLiveData.observeAsState()
    val wordsState: List<WordEntity> by viewModel.allWordsLiveData.observeAsState(emptyList())
    val progress = progressState ?: UserProgressEntity.createInitial()

    val totalWords = wordsState.size
    val learnedWords = wordsState.count { it.isLearned }
    val progressRatio = if (totalWords > 0) learnedWords.toFloat() / totalWords else 0f

    Box(modifier = Modifier.fillMaxSize().background(CyberBackground)) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { Spacer(modifier = Modifier.height(8.dp)) }

            // TOP APP HEADER
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "LINGORA",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = NeonCyan,
                            fontFamily = FontFamily.Monospace,
                            letterSpacing = 2.sp
                        )
                        Text(
                            text = "Cyber Language Learning Lab",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = ElectricPurple.copy(alpha = 0.15f),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ElectricPurple)
                    ) {
                        Text(
                            text = "SPANISH",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = ElectricPurple,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }
            }

            // STATS OVERVIEW CARDS
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatBadge(
                        title = "STREAK",
                        value = "${progress.streakDays}d",
                        icon = Icons.Default.LocalFireDepartment,
                        accentColor = NeonYellow,
                        modifier = Modifier.weight(1f)
                    )
                    StatBadge(
                        title = "TOTAL XP",
                        value = "${progress.totalXp}",
                        icon = Icons.Default.Star,
                        accentColor = ElectricPurple,
                        modifier = Modifier.weight(1f)
                    )
                    StatBadge(
                        title = "MASTERED",
                        value = "$learnedWords",
                        icon = Icons.Default.CheckCircle,
                        accentColor = NeonEmerald,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // OVERALL PROGRESS CARD
            item {
                NeonCard(borderColor = NeonCyan) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "COURSE PROGRESS",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = NeonCyan,
                                fontFamily = FontFamily.Monospace
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "$learnedWords of $totalWords Words Mastered",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        }

                        Text(
                            text = "${(progressRatio * 100).toInt()}%",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = NeonCyan,
                            fontFamily = FontFamily.Monospace
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    LinearProgressIndicator(
                        progress = { progressRatio },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        color = NeonCyan,
                        trackColor = CyberBackground
                    )
                }
            }

            // QUICK QUIZ BANNER
            item {
                NeonCard(
                    borderColor = ElectricPurple,
                    onClick = onNavigateToQuiz
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(ElectricPurple.copy(alpha = 0.2f), RoundedCornerShape(6.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = ElectricPurple,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "DAILY KNOWLEDGE QUIZ",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Text(
                                text = "Test your memory & earn +75 XP",
                                fontSize = 12.sp,
                                color = TextSecondary
                            )
                        }
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "Start Quiz",
                            tint = ElectricPurple,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }

            // CATEGORIES SECTION
            item {
                Text(
                    text = "LEARNING MODULES",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextSecondary,
                    fontFamily = FontFamily.Monospace
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    CategoryItemRow(
                        title = "Vocabulary",
                        description = "Essential daily words, objects & nature",
                        icon = Icons.Default.Book,
                        accentColor = NeonCyan,
                        learnedCount = wordsState.count { word -> word.category == "Vocabulary" && word.isLearned },
                        totalCount = wordsState.count { word -> word.category == "Vocabulary" },
                        onClick = { onNavigateToLesson("Vocabulary") }
                    )
                    CategoryItemRow(
                        title = "Phrases",
                        description = "Travel, greetings & conversational expressions",
                        icon = Icons.Default.Chat,
                        accentColor = ElectricPurple,
                        learnedCount = wordsState.count { word -> word.category == "Phrases" && word.isLearned },
                        totalCount = wordsState.count { word -> word.category == "Phrases" },
                        onClick = { onNavigateToLesson("Phrases") }
                    )
                    CategoryItemRow(
                        title = "Grammar",
                        description = "Verb conjugations, sentence structures & rules",
                        icon = Icons.Default.School,
                        accentColor = NeonPink,
                        learnedCount = wordsState.count { word -> word.category == "Grammar" && word.isLearned },
                        totalCount = wordsState.count { word -> word.category == "Grammar" },
                        onClick = { onNavigateToLesson("Grammar") }
                    )
                }
            }

            // RECENT WORDS CAROUSEL
            if (wordsState.isNotEmpty()) {
                item {
                    Text(
                        text = "FEATURED WORDS",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextSecondary,
                        fontFamily = FontFamily.Monospace,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                item {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(wordsState.take(6)) { word ->
                            RecentWordCard(
                                word = word,
                                onSpeak = { w, lang -> viewModel.speak(w, lang) },
                                onClick = { onNavigateToLesson(word.category) }
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(80.dp)) }
        }

        // FAB FOR ADDING CUSTOM WORDS
        FloatingActionButton(
            onClick = onNavigateToAddWord,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = NeonCyan,
            contentColor = CyberBackground,
            shape = RoundedCornerShape(8.dp)
        ) {
            Row(modifier = Modifier.padding(horizontal = 16.dp)) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add Word")
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = "Add Custom Word", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun CategoryItemRow(
    title: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accentColor: Color,
    learnedCount: Int,
    totalCount: Int,
    onClick: () -> Unit
) {
    NeonCard(
        borderColor = accentColor,
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(accentColor.copy(alpha = 0.15f), RoundedCornerShape(6.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = title, tint = accentColor, modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                Text(text = description, fontSize = 12.sp, color = TextSecondary)
            }
            Surface(
                shape = RoundedCornerShape(4.dp),
                color = DarkSlateCard,
                border = androidx.compose.foundation.BorderStroke(1.dp, accentColor)
            ) {
                Text(
                    text = "$learnedCount/$totalCount",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = accentColor,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}

@Composable
fun RecentWordCard(
    word: WordEntity,
    onSpeak: (String, String) -> Unit,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .width(160.dp)
            .height(110.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(6.dp),
        color = DarkSlateCard,
        border = androidx.compose.foundation.BorderStroke(1.dp, NeonCyan.copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = word.category.uppercase(),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    color = NeonCyan,
                    fontFamily = FontFamily.Monospace
                )
                IconButton(
                    onClick = { onSpeak(word.word, word.language) },
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(imageVector = Icons.Default.VolumeUp, contentDescription = null, tint = NeonCyan, modifier = Modifier.size(16.dp))
                }
            }

            Column {
                Text(text = word.word, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                Text(text = word.translation, fontSize = 13.sp, color = ElectricPurple)
            }
        }
    }
}
