package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.viewmodel.DictionaryViewModel
import com.example.util.UzbekTransliterator

@Composable
fun AddWordDialog(
    viewModel: DictionaryViewModel,
    onDismiss: () -> Unit
) {
    var uzbekWord by remember { mutableStateOf("") }
    var englishWord by remember { mutableStateOf("") }
    var partOfSpeech by remember { mutableStateOf("noun") }
    var category by remember { mutableStateOf("Daily Life") }
    var uzbekIpa by remember { mutableStateOf("") }
    var englishIpa by remember { mutableStateOf("") }
    var exampleSentenceUz by remember { mutableStateOf("") }
    var exampleSentenceEn by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf<String?>(null) }

    val cyrillicPreview = remember(uzbekWord) {
        if (uzbekWord.isBlank()) "" else UzbekTransliterator.toCyrillic(uzbekWord)
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .clip(RoundedCornerShape(24.dp))
                .testTag("add_word_dialog"),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Yangi so'z qo'shish / Add Word",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Close")
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Uzbek word
                OutlinedTextField(
                    value = uzbekWord,
                    onValueChange = {
                        uzbekWord = it
                        errorText = null
                    },
                    label = { Text("O'zbekcha so'z (Lotin)") },
                    placeholder = { Text("Masalan: Mehnatsevar") },
                    modifier = Modifier.fillMaxWidth().testTag("add_uzbek_input"),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )

                if (cyrillicPreview.isNotBlank()) {
                    Text(
                        text = "Kirillcha: $cyrillicPreview",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(start = 6.dp, top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // English word
                OutlinedTextField(
                    value = englishWord,
                    onValueChange = {
                        englishWord = it
                        errorText = null
                    },
                    label = { Text("English Translation") },
                    placeholder = { Text("E.g.: Hardworking / Industrious") },
                    modifier = Modifier.fillMaxWidth().testTag("add_english_input"),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Part of Speech & Category
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = partOfSpeech,
                        onValueChange = { partOfSpeech = it },
                        label = { Text("So'z turkumi (Part of speech)") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = category,
                        onValueChange = { category = it },
                        label = { Text("Mavzu (Category)") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Example Sentences
                OutlinedTextField(
                    value = exampleSentenceUz,
                    onValueChange = { exampleSentenceUz = it },
                    label = { Text("O'zbekcha misol gap (Uzbek example)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = exampleSentenceEn,
                    onValueChange = { exampleSentenceEn = it },
                    label = { Text("Inglizcha misol gap (English example)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                if (errorText != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = errorText!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = {
                        if (uzbekWord.isBlank() || englishWord.isBlank()) {
                            errorText = "Iltimos, o'zbekcha va inglizcha so'zlarni kiriting."
                        } else {
                            viewModel.addNewWord(
                                uzbekWord = uzbekWord,
                                englishWord = englishWord,
                                partOfSpeech = partOfSpeech,
                                category = category,
                                uzbekIpa = uzbekIpa,
                                englishIpa = englishIpa,
                                definitionUz = "",
                                definitionEn = "",
                                exampleSentenceUz = exampleSentenceUz,
                                exampleSentenceEn = exampleSentenceEn
                            )
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("save_new_word_btn"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Saqlash / Save Word", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
