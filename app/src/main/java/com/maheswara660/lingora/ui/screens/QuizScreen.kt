package com.maheswara660.lingora.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.maheswara660.lingora.ui.components.NeonButton
import com.maheswara660.lingora.ui.components.NeonCard
import com.maheswara660.lingora.ui.theme.CyberBackground
import com.maheswara660.lingora.ui.theme.DarkSlateCard
import com.maheswara660.lingora.ui.theme.ElectricPurple
import com.maheswara660.lingora.ui.theme.NeonCyan
import com.maheswara660.lingora.ui.theme.NeonEmerald
import com.maheswara660.lingora.ui.theme.NeonPink
import com.maheswara660.lingora.ui.theme.NeonYellow
import com.maheswara660.lingora.ui.theme.TextMuted
import com.maheswara660.lingora.ui.theme.TextPrimary
import com.maheswara660.lingora.ui.theme.TextSecondary
import com.maheswara660.lingora.ui.viewmodel.LingoraViewModel

@Composable
fun QuizScreen(
    viewModel: LingoraViewModel
) {
    val uiState by viewModel.uiState.collectAsState()

    // Automatically trigger quiz generation if empty
    LaunchedEffect(Unit) {
        if (uiState.activeQuizQuestions.isEmpty()) {
            viewModel.startQuiz("All")
        }
    }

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
                    text = "KNOWLEDGE QUIZ",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = ElectricPurple,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "Auto-generated from database vocabulary",
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }

            IconButton(onClick = { viewModel.startQuiz("All") }) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Restart Quiz",
                    tint = NeonCyan
                )
            }
        }

        if (uiState.isQuizFinished) {
            // QUIZ FINISHED RESULTS SCREEN
            QuizResultView(
                score = uiState.quizScore,
                totalQuestions = uiState.activeQuizQuestions.size,
                onRestart = { viewModel.startQuiz("All") }
            )
        } else if (uiState.activeQuizQuestions.isNotEmpty()) {
            val currentQ = uiState.activeQuizQuestions[uiState.currentQuizIndex]
            val progressRatio = (uiState.currentQuizIndex + 1).toFloat() / uiState.activeQuizQuestions.size

            // PROGRESS BAR & SCORE COUNTER
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "QUESTION ${uiState.currentQuizIndex + 1} OF ${uiState.activeQuizQuestions.size}",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = NeonCyan,
                    fontFamily = FontFamily.Monospace
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = NeonYellow, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Score: ${uiState.quizScore}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = NeonYellow,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            LinearProgressIndicator(
                progress = { progressRatio },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp),
                color = ElectricPurple,
                trackColor = DarkSlateCard
            )

            // QUESTION CARD
            NeonCard(borderColor = ElectricPurple) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = ElectricPurple.copy(alpha = 0.15f),
                        border = BorderStroke(0.5.dp, ElectricPurple)
                    ) {
                        Text(
                            text = currentQ.category.uppercase(),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = ElectricPurple,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            fontFamily = FontFamily.Monospace
                        )
                    }

                    IconButton(onClick = { viewModel.speak(currentQ.questionWord, "Spanish") }) {
                        Icon(imageVector = Icons.Default.VolumeUp, contentDescription = "Play Pronunciation", tint = NeonCyan)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "What is the correct translation for:",
                    fontSize = 13.sp,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = currentQ.questionWord,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = "[${currentQ.phonetic}]",
                    fontSize = 14.sp,
                    color = NeonCyan,
                    fontFamily = FontFamily.Monospace
                )
            }

            // MULTIPLE CHOICE OPTIONS
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                currentQ.options.forEach { option ->
                    val isSelected = uiState.selectedOption == option
                    val isCorrect = option == currentQ.correctTranslation

                    val (borderColor, bgColor) = when {
                        uiState.isAnswerChecked && isCorrect -> Pair(NeonEmerald, NeonEmerald.copy(alpha = 0.15f))
                        uiState.isAnswerChecked && isSelected && !isCorrect -> Pair(NeonPink, NeonPink.copy(alpha = 0.15f))
                        isSelected -> Pair(NeonCyan, NeonCyan.copy(alpha = 0.15f))
                        else -> Pair(DarkSlateCard, DarkSlateCard)
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !uiState.isAnswerChecked) {
                                viewModel.selectQuizOption(option)
                            },
                        shape = RoundedCornerShape(6.dp),
                        colors = CardDefaults.cardColors(containerColor = bgColor),
                        border = BorderStroke(1.5.dp, borderColor)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = option,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )

                            if (uiState.isAnswerChecked && isCorrect) {
                                Icon(imageVector = Icons.Default.Check, contentDescription = "Correct", tint = NeonEmerald)
                            } else if (uiState.isAnswerChecked && isSelected && !isCorrect) {
                                Icon(imageVector = Icons.Default.Close, contentDescription = "Incorrect", tint = NeonPink)
                            }
                        }
                    }
                }
            }

            // CHECK ANSWER & NEXT QUESTION BUTTON
            if (!uiState.isAnswerChecked) {
                NeonButton(
                    text = "CHECK ANSWER",
                    onClick = { viewModel.checkQuizAnswer() },
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = if (uiState.selectedOption != null) NeonCyan else TextMuted,
                    contentColor = CyberBackground
                )
            } else {
                NeonButton(
                    text = if (uiState.currentQuizIndex < uiState.activeQuizQuestions.size - 1) "NEXT QUESTION →" else "SEE QUIZ RESULTS 🎉",
                    onClick = { viewModel.nextQuizQuestion() },
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = ElectricPurple,
                    contentColor = TextPrimary
                )
            }
        } else {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Preparing Quiz...", color = TextSecondary)
            }
        }
    }
}

@Composable
fun QuizResultView(
    score: Int,
    totalQuestions: Int,
    onRestart: () -> Unit
) {
    val percentage = if (totalQuestions > 0) (score * 100) / totalQuestions else 0
    val earnedXp = score * 15

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        NeonCard(borderColor = NeonEmerald) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .background(NeonEmerald.copy(alpha = 0.2f), RoundedCornerShape(32.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = NeonEmerald,
                        modifier = Modifier.size(36.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "QUIZ COMPLETED!",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    color = NeonEmerald,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "Great job testing your memory",
                    fontSize = 13.sp,
                    color = TextSecondary
                )

                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "$score / $totalQuestions",
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Black,
                    color = TextPrimary,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "$percentage% Accuracy • +$earnedXp XP Gained",
                    fontSize = 14.sp,
                    color = ElectricPurple,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(24.dp))
                NeonButton(
                    text = "TAKE ANOTHER QUIZ",
                    onClick = onRestart,
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = NeonCyan,
                    contentColor = CyberBackground
                )
            }
        }
    }
}
