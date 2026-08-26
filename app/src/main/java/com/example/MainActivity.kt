package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.AudioWaveIndicator
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.CourseScreen
import com.example.ui.viewmodel.CourseViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: CourseViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainAppCourseScreen(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppCourseScreen(viewModel: CourseViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val isSpeaking by viewModel.isSpeaking.collectAsState()

    val navItems = listOf(
        CourseNavItem("Course", Icons.Filled.School, Icons.Outlined.School, "nav_course"),
        CourseNavItem("Flashcards", Icons.Filled.Style, Icons.Outlined.Style, "nav_flashcards"),
        CourseNavItem("Grammar", Icons.Filled.AutoStories, Icons.Outlined.AutoStories, "nav_grammar"),
        CourseNavItem("Diploma", Icons.Filled.WorkspacePremium, Icons.Outlined.WorkspacePremium, "nav_diploma"),
        CourseNavItem("Profile", Icons.Filled.Person, Icons.Outlined.Person, "nav_profile")
    )

    // Compute which bottom nav tab is active
    val activeNavIndex = when (currentScreen) {
        is CourseScreen.ModulesOverview,
        is CourseScreen.ModuleDetail,
        is CourseScreen.LessonView,
        is CourseScreen.ModuleQuizView,
        is CourseScreen.FinalExamView -> 0
        is CourseScreen.FlashcardsTrainer -> 1
        is CourseScreen.GrammarHandbook -> 2
        is CourseScreen.DiplomaCertificate -> 3
        is CourseScreen.StudentProfileAndNotes -> 4
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            // Show global top app bar only on top-level root screens
            if (currentScreen is CourseScreen.ModulesOverview) {
                TopAppBar(
                    title = {
                        Text(
                            text = "Diploma in English - A2 Level + Otabek",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    },
                    actions = {
                        if (isSpeaking) {
                            AudioWaveIndicator(
                                isSpeaking = true,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(end = 16.dp)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            }
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                navItems.forEachIndexed { index, item ->
                    val isSelected = activeNavIndex == index
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            when (index) {
                                0 -> viewModel.navigateTo(CourseScreen.ModulesOverview)
                                1 -> viewModel.navigateTo(CourseScreen.FlashcardsTrainer)
                                2 -> viewModel.navigateTo(CourseScreen.GrammarHandbook)
                                3 -> viewModel.navigateTo(CourseScreen.DiplomaCertificate)
                                4 -> viewModel.navigateTo(CourseScreen.StudentProfileAndNotes)
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = item.title,
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        label = {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        modifier = Modifier.testTag(item.testTag)
                    )
                }
            }
        }
    ) { innerPadding ->
        when (val screen = currentScreen) {
            is CourseScreen.ModulesOverview -> CourseOverviewScreen(
                viewModel = viewModel,
                modifier = Modifier.padding(innerPadding)
            )
            is CourseScreen.ModuleDetail -> ModuleDetailScreen(
                moduleId = screen.moduleId,
                viewModel = viewModel,
                modifier = Modifier.padding(innerPadding)
            )
            is CourseScreen.LessonView -> LessonDetailScreen(
                lessonId = screen.lessonId,
                viewModel = viewModel,
                modifier = Modifier.padding(innerPadding)
            )
            is CourseScreen.ModuleQuizView -> QuizRunnerScreen(
                moduleId = screen.moduleId,
                viewModel = viewModel,
                modifier = Modifier.padding(innerPadding)
            )
            is CourseScreen.FinalExamView -> QuizRunnerScreen(
                moduleId = null,
                viewModel = viewModel,
                modifier = Modifier.padding(innerPadding)
            )
            is CourseScreen.FlashcardsTrainer -> FlashcardsScreen(
                viewModel = viewModel,
                modifier = Modifier.padding(innerPadding)
            )
            is CourseScreen.GrammarHandbook -> GrammarHandbookScreen(
                viewModel = viewModel,
                modifier = Modifier.padding(innerPadding)
            )
            is CourseScreen.DiplomaCertificate -> DiplomaCertificateScreen(
                viewModel = viewModel,
                modifier = Modifier.padding(innerPadding)
            )
            is CourseScreen.StudentProfileAndNotes -> StudentProfileScreen(
                viewModel = viewModel,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

data class CourseNavItem(
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)
