package com.maheswara660.lingora.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.maheswara660.lingora.ui.components.NeonButton
import com.maheswara660.lingora.ui.components.NeonCard
import com.maheswara660.lingora.ui.theme.CyberBackground
import com.maheswara660.lingora.ui.theme.DarkSlateCard
import com.maheswara660.lingora.ui.theme.ElectricPurple
import com.maheswara660.lingora.ui.theme.NeonCyan
import com.maheswara660.lingora.ui.theme.NeonPink
import com.maheswara660.lingora.ui.theme.TextMuted
import com.maheswara660.lingora.ui.theme.TextPrimary
import com.maheswara660.lingora.ui.theme.TextSecondary
import com.maheswara660.lingora.ui.viewmodel.LingoraViewModel

@Composable
fun CustomWordsScreen(
    viewModel: LingoraViewModel
) {
    val customWords: List<WordEntity> by viewModel.customWordsLiveData.observeAsState(emptyList())

    var wordInput by remember { mutableStateOf("") }
    var translationInput by remember { mutableStateOf("") }
    var phoneticInput by remember { mutableStateOf("") }
    var categoryInput by remember { mutableStateOf("Vocabulary") }
    var exampleInput by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberBackground)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // TOP HEADER
        item {
            Column {
                Text(
                    text = "CUSTOM VOCABULARY",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = NeonCyan,
                    fontFamily = FontFamily.Monospace
                )
                Text(
                    text = "Add, edit & delete your personal words/phrases",
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }
        }

        // CREATE NEW WORD FORM CARD
        item {
            NeonCard(borderColor = NeonCyan) {
                Text(
                    text = "ADD NEW WORD / PHRASE",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = NeonCyan,
                    fontFamily = FontFamily.Monospace
                )
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = wordInput,
                    onValueChange = { wordInput = it },
                    label = { Text("Word / Phrase (e.g. Cerveza)", color = TextSecondary) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = DarkSlateCard,
                        unfocusedContainerColor = DarkSlateCard,
                        focusedBorderColor = NeonCyan,
                        unfocusedBorderColor = DarkSlateCard,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = translationInput,
                    onValueChange = { translationInput = it },
                    label = { Text("Translation (e.g. Beer)", color = TextSecondary) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = DarkSlateCard,
                        unfocusedContainerColor = DarkSlateCard,
                        focusedBorderColor = NeonCyan,
                        unfocusedBorderColor = DarkSlateCard,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = phoneticInput,
                        onValueChange = { phoneticInput = it },
                        label = { Text("Phonetic (e.g. sehr-be-sah)", color = TextSecondary) },
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = DarkSlateCard,
                            unfocusedContainerColor = DarkSlateCard,
                            focusedBorderColor = NeonCyan,
                            unfocusedBorderColor = DarkSlateCard,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        )
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = exampleInput,
                    onValueChange = { exampleInput = it },
                    label = { Text("Example Sentence (Optional)", color = TextSecondary) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = DarkSlateCard,
                        unfocusedContainerColor = DarkSlateCard,
                        focusedBorderColor = NeonCyan,
                        unfocusedBorderColor = DarkSlateCard,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                NeonButton(
                    text = "SAVE TO DICTIONARY",
                    onClick = {
                        viewModel.addCustomWord(
                            wordStr = wordInput,
                            translationStr = translationInput,
                            phoneticStr = phoneticInput,
                            categoryStr = categoryInput,
                            languageStr = "Spanish",
                            exampleStr = exampleInput,
                            explanationStr = "Custom entry"
                        )
                        wordInput = ""
                        translationInput = ""
                        phoneticInput = ""
                        exampleInput = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    icon = Icons.Default.Add,
                    containerColor = NeonCyan,
                    contentColor = CyberBackground
                )
            }
        }

        // CUSTOM WORDS LIST HEADER
        item {
            Text(
                text = "YOUR CUSTOM ENTRIES (${customWords.size})",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = TextSecondary,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        if (customWords.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No custom words created yet.\nUse the form above to add your first word!",
                        color = TextMuted,
                        fontSize = 14.sp
                    )
                }
            }
        } else {
            items(customWords) { wordItem ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(6.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkSlateCard),
                    border = BorderStroke(1.dp, ElectricPurple.copy(alpha = 0.6f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = wordItem.word,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = ElectricPurple.copy(alpha = 0.15f),
                                    border = BorderStroke(0.5.dp, ElectricPurple)
                                ) {
                                    Text(
                                        text = "CUSTOM",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = ElectricPurple,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                        fontFamily = FontFamily.Monospace
                                    )
                                }
                            }

                            Text(
                                text = wordItem.translation,
                                fontSize = 14.sp,
                                color = NeonCyan
                            )

                            if (wordItem.exampleSentence.isNotBlank()) {
                                Text(
                                    text = "\"${wordItem.exampleSentence}\"",
                                    fontSize = 12.sp,
                                    color = TextSecondary
                                )
                            }
                        }

                        Row {
                            IconButton(onClick = { viewModel.speak(wordItem.word, wordItem.language) }) {
                                Icon(imageVector = Icons.Default.VolumeUp, contentDescription = null, tint = NeonCyan)
                            }
                            IconButton(onClick = { viewModel.deleteWord(wordItem) }) {
                                Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = NeonPink)
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(60.dp)) }
    }
}
