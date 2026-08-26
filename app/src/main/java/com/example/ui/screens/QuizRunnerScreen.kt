package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.PracticeExercise
import com.example.ui.viewmodel.CourseScreen
import com.example.ui.viewmodel.CourseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizRunnerScreen(
    moduleId: Int?, // null for final exam
    viewModel: CourseViewModel,
    modifier: Modifier = Modifier
) {
    val isFinalExam = moduleId == null
    val module = if (moduleId != null) viewModel.modules.find { it.id == moduleId } else null

    val quizTitle = if (isFinalExam) {
        viewModel.finalDiplomaExam.examTitle
    } else {
        module?.quiz?.title ?: "Module Quiz"
    }

    val questions: List<PracticeExercise> = if (isFinalExam) {
        viewModel.finalDiplomaExam.questions
    } else {
        module?.quiz?.questions ?: emptyList()
    }

    val passingThreshold = if (isFinalExam) {
        viewModel.finalDiplomaExam.passingScorePercent
    } else {
        module?.quiz?.passingScorePercent ?: 75
    }

    val activeIndex by viewModel.activeQuestionIndex.collectAsState()
    val selectedAnswers by viewModel.userSelectedAnswers.collectAsState()
    val isSubmitted by viewModel.isQuizSubmitted.collectAsState()
    val scorePercentage by viewModel.quizScorePercentage.collectAsState()
    val isPassed by viewModel.quizPassed.collectAsState()

    val totalQuestions = questions.size
    val currentQuestion = questions.getOrNull(activeIndex)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isFinalExam) "Diploma Final Assessment" else "Module $moduleId Quiz",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        if (isFinalExam) {
                            viewModel.navigateTo(CourseScreen.ModulesOverview)
                        } else {
                            viewModel.navigateTo(CourseScreen.ModuleDetail(moduleId ?: 1))
                        }
                    }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        if (isSubmitted) {
            // Results Summary & Detailed Answer Key
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Score Result Card
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("quiz_result_card"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isPassed) Color(0xFF10B981).copy(alpha = 0.12f) else Color(0xFFEF4444).copy(alpha = 0.12f)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .background(
                                        if (isPassed) Color(0xFF10B981) else Color(0xFFEF4444),
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (isPassed) Icons.Default.WorkspacePremium else Icons.Default.Replay,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(36.dp)
                                )
                            }

                            Text(
                                text = if (isPassed) "Congratulations! Assessment Passed" else "Review & Retake Needed",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (isPassed) Color(0xFF047857) else Color(0xFFB91C1C),
                                textAlign = TextAlign.Center
                            )

                            Text(
                                text = "Your Score: $scorePercentage% (Passing: $passingThreshold%)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )

                            if (isFinalExam && isPassed) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0xFFD4AF37),
                                    modifier = Modifier.padding(top = 4.dp)
                                ) {
                                    Text(
                                        text = "★ Alison Accredited Diploma Unlocked! ★",
                                        color = Color(0xFF071E3D),
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 13.sp,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                if (isFinalExam && isPassed) {
                                    Button(
                                        onClick = { viewModel.navigateTo(CourseScreen.DiplomaCertificate) },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("btn_claim_diploma"),
                                        shape = RoundedCornerShape(10.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F766E))
                                    ) {
                                        Icon(Icons.Default.WorkspacePremium, contentDescription = null, tint = Color(0xFFFFD700))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("View Diploma", fontWeight = FontWeight.Bold)
                                    }
                                }

                                OutlinedButton(
                                    onClick = {
                                        if (isFinalExam) viewModel.startFinalExam()
                                        else viewModel.startModuleQuiz(moduleId ?: 1)
                                    },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Icon(Icons.Default.Refresh, contentDescription = null)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Retake Quiz")
                                }
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "Detailed Answer Key & Explanations",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                itemsIndexed(questions) { index, q ->
                    val chosen = selectedAnswers[index]
                    val isCorrect = chosen == q.correctIndex

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Question ${index + 1}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isCorrect) Color(0xFF10B981) else Color(0xFFEF4444)
                                )
                                Icon(
                                    imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.Default.Cancel,
                                    contentDescription = null,
                                    tint = if (isCorrect) Color(0xFF10B981) else Color(0xFFEF4444)
                                )
                            }

                            Text(
                                text = q.question,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold
                            )

                            q.options.forEachIndexed { optIdx, opt ->
                                val wasChosen = chosen == optIdx
                                val isOptCorrect = optIdx == q.correctIndex

                                val bg = when {
                                    isOptCorrect -> Color(0xFF10B981).copy(alpha = 0.15f)
                                    wasChosen && !isOptCorrect -> Color(0xFFEF4444).copy(alpha = 0.15f)
                                    else -> Color.Transparent
                                }

                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = bg,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = opt,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = if (isOptCorrect || wasChosen) FontWeight.Bold else FontWeight.Normal
                                        )
                                        if (isOptCorrect) {
                                            Text(text = "Correct Answer", color = Color(0xFF047857), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                        } else if (wasChosen) {
                                            Text(text = "Your Choice", color = Color(0xFFB91C1C), fontSize = 11.sp)
                                        }
                                    }
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "💡 ${q.explanation}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                    }
                }
            }
        } else {
            // Active Quiz Flow
            if (currentQuestion == null) return@Scaffold

            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    // Header progress
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Question ${activeIndex + 1} of $totalQuestions",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${((activeIndex + 1) * 100) / totalQuestions}%",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    LinearProgressIndicator(
                        progress = { (activeIndex + 1).toFloat() / totalQuestions },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = MaterialTheme.colorScheme.primary
                    )

                    // Question Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(
                                    text = currentQuestion.question,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )

                                IconButton(onClick = { viewModel.speakEnglish(currentQuestion.question) }) {
                                    Icon(
                                        imageVector = Icons.Default.VolumeUp,
                                        contentDescription = "Read question",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }

                    // Options List
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        val currentSelectedOption = selectedAnswers[activeIndex]

                        currentQuestion.options.forEachIndexed { optIndex, optionText ->
                            val isSelected = currentSelectedOption == optIndex

                            OutlinedCard(
                                onClick = { viewModel.selectQuizAnswer(activeIndex, optIndex) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("quiz_option_${optIndex}"),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.outlinedCardColors(
                                    containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f) else MaterialTheme.colorScheme.surface
                                ),
                                border = ButtonDefaults.outlinedButtonBorder.copy(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    brush = androidx.compose.ui.graphics.SolidColor(
                                        if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                                    )
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .background(
                                                if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                                CircleShape
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = ('A' + optIndex).toString(),
                                            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp
                                        )
                                    }

                                    Text(
                                        text = optionText,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }

                // Bottom Controls (Previous, Next / Submit)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = {
                            if (activeIndex > 0) {
                                viewModel.activeQuestionIndex.value = activeIndex - 1
                            }
                        },
                        enabled = activeIndex > 0,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Previous")
                    }

                    if (activeIndex == totalQuestions - 1) {
                        Button(
                            onClick = {
                                if (isFinalExam) {
                                    viewModel.submitFinalExam()
                                } else if (module != null) {
                                    viewModel.submitModuleQuiz(module)
                                }
                            },
                            modifier = Modifier.testTag("btn_submit_quiz"),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981))
                        ) {
                            Text("Submit Assessment", fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.Default.Check, contentDescription = null)
                        }
                    } else {
                        Button(
                            onClick = {
                                if (activeIndex < totalQuestions - 1) {
                                    viewModel.activeQuestionIndex.value = activeIndex + 1
                                }
                            },
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Next")
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                        }
                    }
                }
            }
        }
    }
}
