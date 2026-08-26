package com.example.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

val DICTIONARY_CATEGORIES = listOf(
    "All",
    "Greetings",
    "Education",
    "Verbs",
    "Culture & Values",
    "Food & Dining",
    "Nature & Weather",
    "Travel & Places",
    "Technology",
    "Adjectives",
    "Family & Relations",
    "Time & Numbers",
    "Idioms & Expressions"
)

@Composable
fun CategoryChips(
    selectedCategory: String?,
    onCategorySelected: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        DICTIONARY_CATEGORIES.forEach { category ->
            val isSelected = (category == "All" && selectedCategory == null) ||
                    (selectedCategory == category)

            FilterChip(
                selected = isSelected,
                onClick = {
                    if (category == "All") {
                        onCategorySelected(null)
                    } else {
                        onCategorySelected(if (isSelected) null else category)
                    }
                },
                label = { Text(category) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    }
}
