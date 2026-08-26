package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CourseModule
import com.example.ui.components.CourseHeroHeader
import com.example.ui.components.ModuleCard
import com.example.ui.viewmodel.CourseScreen
import com.example.ui.viewmodel.CourseViewModel

@Composable
fun CourseOverviewScreen(
    viewModel: CourseViewModel,
    modifier: Modifier = Modifier
) {
    val stats by viewModel.courseStats.collectAsState()
    val profile by viewModel.userProfile.collectAsState()
    val progressList by viewModel.lessonProgressList.collectAsState()
    val quizAttempts by viewModel.quizAttempts.collectAsState()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Course Hero Banner Header
        item {
            CourseHeroHeader(
                stats = stats,
                studentName = profile?.studentName ?: "Otabek Bahodirov",
                onTakeFinalExamClick = { viewModel.startFinalExam() },
                onViewCertificateClick = { viewModel.navigateTo(CourseScreen.DiplomaCertificate) }
            )
        }

        // Quick Stats Row (Streak, Completed, Vocab)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickStatCard(
                    title = "Study Streak",
                    value = "${profile?.streakDays ?: 0} Days",
                    icon = Icons.Default.LocalFireDepartment,
                    iconTint = Color(0xFFF97316),
                    modifier = Modifier.weight(1f)
                )

                QuickStatCard(
                    title = "Study Time",
                    value = "${profile?.totalMinutes ?: 0} Mins",
                    icon = Icons.Default.AccessTime,
                    iconTint = Color(0xFF3B82F6),
                    modifier = Modifier.weight(1f)
                )

                QuickStatCard(
                    title = "Diploma Status",
                    value = if (stats.isDiplomaEarned) "Graduated" else "In Progress",
                    icon = if (stats.isDiplomaEarned) Icons.Default.WorkspacePremium else Icons.Default.School,
                    iconTint = if (stats.isDiplomaEarned) Color(0xFFD4AF37) else Color(0xFF10B981),
                    modifier = Modifier.weight(1.1f)
                )
            }
        }

        // Section Title: Course Curriculum
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Course Curriculum",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "6 Accredited CEFR A2 Modules • 24 In-Depth Lessons",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Module Cards
        items(viewModel.modules) { module ->
            val completedInModule = progressList.count { it.moduleId == module.id && it.isCompleted }
            val bestScore = quizAttempts
                .filter { it.quizType.contains("Module ${module.id}", ignoreCase = true) }
                .maxOfOrNull { it.percentage }

            ModuleCard(
                module = module,
                completedLessonsInModule = completedInModule,
                bestQuizScore = bestScore,
                onClick = { viewModel.openModule(module) },
                onQuizClick = { viewModel.startModuleQuiz(module.id) }
            )
        }

        // Final Exam Card at bottom
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.startFinalExam() }
                    .testTag("card_final_exam_banner"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.WorkspacePremium,
                            contentDescription = "Final Exam",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Comprehensive Final Exam",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "20 Multi-skill questions • Score ≥80% to earn official Diploma",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Button(
                        onClick = { viewModel.startFinalExam() },
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(text = "Start", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickStatCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = title,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1
            )
        }
    }
}
