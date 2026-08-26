package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DictionaryEntry
import com.example.ui.components.AudioWaveIndicator
import com.example.ui.components.CategoryChips
import com.example.ui.viewmodel.DictionaryViewModel
import com.example.ui.viewmodel.SearchLanguageMode

@Composable
fun DictionaryScreen(
    viewModel: DictionaryViewModel,
    modifier: Modifier = Modifier
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val languageMode by viewModel.languageMode.collectAsState()
    val entries by viewModel.filteredEntries.collectAsState()
    val wordOfTheDay by viewModel.wordOfTheDay.collectAsState()
    val isSpeaking by viewModel.isSpeaking.collectAsState()
    val activeWord by viewModel.activeWord.collectAsState()
    val isSlowAudio by viewModel.isSlowAudioMode.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top Search Bar Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(top = 8.dp, bottom = 4.dp)
        ) {
            // Search Text Field
            OutlinedTextField(
                value = searchQuery,
                onValueChange = {
                    viewModel.searchQuery.value = it
                    if (it.length >= 3) {
                        viewModel.recordSearch(it)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .testTag("search_text_field"),
                placeholder = {
                    Text(
                        text = "So'z qidiring / Search words...",
                        style = MaterialTheme.typography.bodyMedium
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                trailingIcon = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { viewModel.searchQuery.value = "" }) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = "Clear search",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        // Slow mode toggle
                        IconButton(
                            onClick = { viewModel.toggleSlowAudioMode() },
                            modifier = Modifier.testTag("speed_toggle_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Speed,
                                contentDescription = "Toggle audio speed",
                                tint = if (isSlowAudio) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline
                            )
                        }
                    }
                },
                shape = RoundedCornerShape(16.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Direction Tabs
            val tabs = listOf(
                SearchLanguageMode.ALL to "Hammasi / All",
                SearchLanguageMode.UZBEK_TO_ENGLISH to "🇺🇿 UZ → 🇬🇧 EN",
                SearchLanguageMode.ENGLISH_TO_UZBEK to "🇬🇧 EN → 🇺🇿 UZ"
            )

            TabRow(
                selectedTabIndex = tabs.indexOfFirst { it.first == languageMode }.coerceAtLeast(0),
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.surface,
                divider = {}
            ) {
                tabs.forEachIndexed { index, pair ->
                    Tab(
                        selected = languageMode == pair.first,
                        onClick = { viewModel.languageMode.value = pair.first },
                        text = {
                            Text(
                                text = pair.second,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (languageMode == pair.first) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        modifier = Modifier.testTag("lang_tab_$index")
                    )
                }
            }

            // Categories
            CategoryChips(
                selectedCategory = selectedCategory,
                onCategorySelected = { viewModel.selectedCategory.value = it }
            )
        }

        // List of entries or Word of the Day + List
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("dictionary_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Show Word of the Day Hero card when not actively searching
            if (searchQuery.isBlank() && selectedCategory == null && wordOfTheDay != null) {
                item(key = "word_of_the_day_hero") {
                    WordOfTheDayHeroCard(
                        entry = wordOfTheDay!!,
                        viewModel = viewModel,
                        isSpeaking = isSpeaking,
                        activeWord = activeWord,
                        onCardClick = { viewModel.selectEntry(wordOfTheDay!!) }
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Barcha so'zlar (${entries.size})",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 4.dp, bottom = 4.dp)
                    )
                }
            } else {
                item(key = "search_results_header") {
                    Text(
                        text = "${entries.size} ta so'z topildi",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 4.dp, bottom = 2.dp)
                    )
                }
            }

            if (entries.isEmpty()) {
                item(key = "empty_state") {
                    EmptySearchState(
                        query = searchQuery,
                        onAddWord = { viewModel.isAddWordDialogOpen.value = true }
                    )
                }
            } else {
                items(
                    items = entries,
                    key = { it.id }
                ) { entry ->
                    DictionaryEntryCard(
                        entry = entry,
                        isSpeaking = isSpeaking,
                        activeWord = activeWord,
                        onCardClick = { viewModel.selectEntry(entry) },
                        onPlayUzbek = { viewModel.playUzbekAudio(entry.uzbekWord) },
                        onPlayEnglish = { viewModel.playEnglishAudio(entry.englishWord) },
                        onToggleFavorite = { viewModel.toggleFavorite(entry) }
                    )
                }
            }
        }
    }
}

@Composable
fun WordOfTheDayHeroCard(
    entry: DictionaryEntry,
    viewModel: DictionaryViewModel,
    isSpeaking: Boolean,
    activeWord: String?,
    onCardClick: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onCardClick)
            .testTag("word_of_the_day_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f)
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primaryContainer,
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                        )
                    )
                )
                .padding(18.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Lightbulb,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "KUN SO'ZI / WORD OF THE DAY",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = entry.partOfSpeech.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = entry.uzbekWord,
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "Кирилл: ${entry.uzbekCyrillic}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "🇬🇧 ${entry.englishWord}",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    // Audio play buttons
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilledTonalIconButton(
                            onClick = { viewModel.playUzbekAudio(entry.uzbekWord) },
                            modifier = Modifier
                                .size(44.dp)
                                .testTag("hero_play_uzbek_btn")
                        ) {
                            if (isSpeaking && activeWord == entry.uzbekWord) {
                                AudioWaveIndicator(
                                    isSpeaking = true,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.VolumeUp,
                                    contentDescription = "Pronounce Uzbek",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        FilledTonalIconButton(
                            onClick = { viewModel.playEnglishAudio(entry.englishWord) },
                            modifier = Modifier
                                .size(44.dp)
                                .testTag("hero_play_english_btn")
                        ) {
                            if (isSpeaking && activeWord == entry.englishWord) {
                                AudioWaveIndicator(
                                    isSpeaking = true,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.VolumeUp,
                                    contentDescription = "Pronounce English",
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                    }
                }

                if (entry.exampleSentenceUz.isNotBlank()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "“${entry.exampleSentenceUz}”",
                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
fun DictionaryEntryCard(
    entry: DictionaryEntry,
    isSpeaking: Boolean,
    activeWord: String?,
    onCardClick: () -> Unit,
    onPlayUzbek: () -> Unit,
    onPlayEnglish: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onCardClick)
            .testTag("entry_card_${entry.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Top row with word and favorite
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = entry.uzbekWord,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "(${entry.uzbekCyrillic})",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            text = entry.partOfSpeech,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }

                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = if (entry.isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (entry.isFavorite) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.outline,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // English Translation and Audio Action Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = entry.englishWord,
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "${entry.uzbekIpa}  •  ${entry.englishIpa}",
                        style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Dual Audio Buttons (Uzbek & English)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    // Uzbek Audio
                    FilledTonalIconButton(
                        onClick = onPlayUzbek,
                        modifier = Modifier
                            .size(38.dp)
                            .testTag("card_play_uzbek_${entry.id}")
                    ) {
                        if (isSpeaking && activeWord == entry.uzbekWord) {
                            AudioWaveIndicator(
                                isSpeaking = true,
                                color = MaterialTheme.colorScheme.primary
                            )
                        } else {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("🇺🇿", fontSize = 12.sp)
                                Icon(
                                    imageVector = Icons.Default.VolumeUp,
                                    contentDescription = "Play Uzbek",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }

                    // English Audio
                    FilledTonalIconButton(
                        onClick = onPlayEnglish,
                        modifier = Modifier
                            .size(38.dp)
                            .testTag("card_play_english_${entry.id}")
                    ) {
                        if (isSpeaking && activeWord == entry.englishWord) {
                            AudioWaveIndicator(
                                isSpeaking = true,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        } else {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("🇬🇧", fontSize = 12.sp)
                                Icon(
                                    imageVector = Icons.Default.VolumeUp,
                                    contentDescription = "Play English",
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EmptySearchState(
    query: String,
    onAddWord: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Outlined.SearchOff,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.outline
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = if (query.isNotBlank()) "“$query” bo'yicha so'z topilmadi" else "Hech narsa topilmadi",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Lotin yoki kirill alifbosida izlab ko'ring, yoki yangi so'z qo'shing.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(18.dp))

        FilledTonalButton(
            onClick = onAddWord,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.testTag("empty_add_word_btn")
        ) {
            Icon(imageVector = Icons.Default.Add, contentDescription = null)
            Spacer(modifier = Modifier.width(6.dp))
            Text("Yangi so'z qo'shish")
        }
    }
}
