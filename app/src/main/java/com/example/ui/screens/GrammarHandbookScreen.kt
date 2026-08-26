package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.GrammarRule
import com.example.ui.components.GrammarRuleCard
import com.example.ui.viewmodel.CourseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GrammarHandbookScreen(
    viewModel: CourseViewModel,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    val categories = listOf("All", "Tenses", "Modals", "Conditionals", "Comparatives", "Quantifiers")

    // Extract all grammar rules across all lessons
    val allGrammarRules = remember(viewModel.modules) {
        viewModel.modules.flatMap { module ->
            module.lessons.flatMap { lesson ->
                lesson.grammarRules
            }
        }
    }

    val filteredRules = allGrammarRules.filter { rule ->
        val matchesSearch = searchQuery.isBlank() ||
                rule.ruleTitle.contains(searchQuery, ignoreCase = true) ||
                rule.explanation.contains(searchQuery, ignoreCase = true) ||
                (rule.formulaPattern != null && rule.formulaPattern.contains(searchQuery, ignoreCase = true))

        val matchesCategory = when (selectedCategory) {
            "Tenses" -> rule.ruleTitle.contains("Present", true) || rule.ruleTitle.contains("Past", true) || rule.ruleTitle.contains("Future", true) || rule.ruleTitle.contains("Tense", true)
            "Modals" -> rule.ruleTitle.contains("Modal", true) || rule.ruleTitle.contains("Must", true) || rule.ruleTitle.contains("Should", true) || rule.ruleTitle.contains("Can", true)
            "Conditionals" -> rule.ruleTitle.contains("Conditional", true) || rule.ruleTitle.contains("If", true)
            "Comparatives" -> rule.ruleTitle.contains("Comparative", true) || rule.ruleTitle.contains("Superlative", true)
            "Quantifiers" -> rule.ruleTitle.contains("Quantifier", true) || rule.ruleTitle.contains("Countable", true)
            else -> true
        }

        matchesSearch && matchesCategory
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "A2 Grammar Handbook",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Search Input
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search grammar rules, formulas, tenses...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("grammar_search_input")
            )

            // Category Chips Row
            ScrollableTabRow(
                selectedTabIndex = categories.indexOf(selectedCategory).coerceAtLeast(0),
                edgePadding = 0.dp,
                containerColor = MaterialTheme.colorScheme.surface,
                divider = {}
            ) {
                categories.forEach { cat ->
                    Tab(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        text = {
                            Text(
                                text = cat,
                                fontWeight = if (selectedCategory == cat) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    )
                }
            }

            // Results List
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredRules) { rule ->
                    GrammarRuleCard(rule = rule)
                }
            }
        }
    }
}
