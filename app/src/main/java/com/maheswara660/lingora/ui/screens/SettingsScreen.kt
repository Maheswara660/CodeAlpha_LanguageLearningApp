package com.maheswara660.lingora.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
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
import com.maheswara660.lingora.ui.theme.TextMuted
import com.maheswara660.lingora.ui.theme.TextPrimary
import com.maheswara660.lingora.ui.theme.TextSecondary
import com.maheswara660.lingora.ui.viewmodel.LingoraViewModel

@Composable
fun SettingsScreen(
    viewModel: LingoraViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    var showResetDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberBackground)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // HEADER
        item {
            Column {
                Text(
                    text = "SETTINGS & SYSTEM",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = NeonCyan,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "App preferences & internship metadata",
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }
        }

        // TTS AUDIO SETTINGS CARD
        item {
            NeonCard(borderColor = NeonCyan) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.VolumeUp, contentDescription = null, tint = NeonCyan)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "PRONUNCIATION SPEED",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = NeonCyan,
                        fontFamily = FontFamily.Monospace
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Speech Rate", fontSize = 14.sp, color = TextPrimary)
                    Text(
                        text = "${String.format("%.1f", uiState.speechRate)}x",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = ElectricPurple,
                        fontFamily = FontFamily.Monospace
                    )
                }

                Slider(
                    value = uiState.speechRate,
                    onValueChange = { viewModel.setSpeechRate(it) },
                    valueRange = 0.5f..1.5f,
                    steps = 10,
                    colors = SliderDefaults.colors(
                        thumbColor = NeonCyan,
                        activeTrackColor = NeonCyan,
                        inactiveTrackColor = DarkSlateCard
                    )
                )
            }
        }

        // RESET PROGRESS CARD
        item {
            NeonCard(borderColor = NeonPink) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Refresh, contentDescription = null, tint = NeonPink)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "DATA MANAGEMENT",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = NeonPink,
                        fontFamily = FontFamily.Monospace
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Reset all learned word marks, XP points, and streak counts back to zero.",
                    fontSize = 12.sp,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(16.dp))

                NeonButton(
                    text = "RESET APP PROGRESS",
                    onClick = { showResetDialog = true },
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = NeonPink,
                    contentColor = TextPrimary
                )
            }
        }

        // CODEALPHA INTERNSHIP APP INFO CARD
        item {
            NeonCard(borderColor = ElectricPurple) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Info, contentDescription = null, tint = ElectricPurple)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "INTERNSHIP METADATA",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = ElectricPurple,
                        fontFamily = FontFamily.Monospace
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
                InfoItemRow(label = "Application", value = "Lingora Language Learning")
                InfoItemRow(label = "Internship Task", value = "CodeAlpha Android Project")
                InfoItemRow(label = "GitHub Repo", value = "CodeAlpha_LanguageLearningApp")
                InfoItemRow(label = "Architecture", value = "MVVM + Jetpack Compose")
                InfoItemRow(label = "Data Layer", value = "Room DB (Java)")
                InfoItemRow(label = "Version", value = "v1.0.0 (Release Build)")
            }
        }

        item { Spacer(modifier = Modifier.height(60.dp)) }
    }

    // CONFIRMATION RESET DIALOG
    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = {
                Text(text = "Reset All Progress?", fontWeight = FontWeight.Bold, color = NeonPink)
            },
            text = {
                Text(
                    text = "This will erase your XP, daily streak, and reset all mastered flashcards. This action cannot be undone.",
                    color = TextSecondary
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.resetProgress()
                        showResetDialog = false
                    }
                ) {
                    Text(text = "Reset Data", color = NeonPink, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(text = "Cancel", color = TextPrimary)
                }
            },
            containerColor = DarkSlateCard,
            shape = RoundedCornerShape(8.dp)
        )
    }
}

@Composable
fun InfoItemRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 13.sp, color = TextSecondary)
        Text(
            text = value,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
            fontFamily = FontFamily.Monospace
        )
    }
}
