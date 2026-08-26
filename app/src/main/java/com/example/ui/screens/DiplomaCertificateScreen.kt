package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CertificatePreviewCard
import com.example.ui.viewmodel.CourseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiplomaCertificateScreen(
    viewModel: CourseViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val profile by viewModel.userProfile.collectAsState()
    val stats by viewModel.courseStats.collectAsState()
    val isEditDialogOpen by viewModel.isEditNameDialogOpen.collectAsState()
    val isVerifyDialogOpen by viewModel.isCertificateVerificationOpen.collectAsState()

    var editedName by remember(profile?.studentName) { mutableStateOf(profile?.studentName ?: "Otabek Bahodirov") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Official Alison Diploma",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                },
                actions = {
                    IconButton(onClick = { viewModel.isEditNameDialogOpen.value = true }) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit Recipient Name")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Status Banner if not unlocked
            if (!stats.isDiplomaEarned) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Preview Mode: Exam Required",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Pass the Final Diploma Exam with ≥80% score to officially issue and unlock your verified certificate.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Button(
                                onClick = { viewModel.startFinalExam() },
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text("Exam")
                            }
                        }
                    }
                }
            }

            // Accredited Certificate Card
            item {
                CertificatePreviewCard(
                    studentName = profile?.studentName ?: "Otabek Bahodirov",
                    certificateCode = profile?.certificateCode ?: "ALN-A2-ENG-9481-OTB",
                    scorePercentage = profile?.finalScore ?: 0,
                    isUnlocked = stats.isDiplomaEarned,
                    onVerifyClick = { viewModel.isCertificateVerificationOpen.value = true }
                )
            }

            // Certificate Action Buttons
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                Toast.makeText(context, "Certificate PDF downloaded to device storage!", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("btn_download_certificate"),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Icon(Icons.Default.Download, contentDescription = "Download")
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Download PDF")
                        }

                        OutlinedButton(
                            onClick = { viewModel.isCertificateVerificationOpen.value = true },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("btn_verify_credential"),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Default.QrCode, contentDescription = "Verify")
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Verify QR")
                        }
                    }

                    OutlinedButton(
                        onClick = { viewModel.isEditNameDialogOpen.value = true },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.Default.Person, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Change Student Name on Certificate")
                    }
                }
            }

            // Accreditation & Verification Details
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Accreditation & Curriculum Summary",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "• Level: Pre-Intermediate English (CEFR A2 Level)\n" +
                                    "• Curriculum: Alison Global ESL Diploma Standards\n" +
                                    "• Lead Instructor: Otabek Bahodirov (Certified ESL Educator)\n" +
                                    "• Core Competencies: Daily Routines, Past Narratives, Food & Commerce, Travel & Transport, Modals & Future Plans, Health & Workplace English\n" +
                                    "• Assessment: 20-question multi-skill examination with verified score record",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 20.sp
                        )
                    }
                }
            }
        }
    }

    // Edit Name Dialog
    if (isEditDialogOpen) {
        AlertDialog(
            onDismissRequest = { viewModel.isEditNameDialogOpen.value = false },
            title = { Text("Customize Certificate Recipient Name", fontWeight = FontWeight.Bold) },
            text = {
                OutlinedTextField(
                    value = editedName,
                    onValueChange = { editedName = it },
                    label = { Text("Student Full Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = { viewModel.updateStudentName(editedName) },
                    enabled = editedName.isNotBlank()
                ) {
                    Text("Update Certificate")
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.isEditNameDialogOpen.value = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Verification QR Modal
    if (isVerifyDialogOpen) {
        AlertDialog(
            onDismissRequest = { viewModel.isCertificateVerificationOpen.value = false },
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.Verified, contentDescription = null, tint = Color(0xFF10B981))
                    Text("Credential Verification Record", fontWeight = FontWeight.Bold)
                }
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Certificate Identifier:\n${profile?.certificateCode ?: "ALN-A2-ENG-9481-OTB"}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "Student: ${profile?.studentName}\nCourse: Diploma in English - A2 Level\nInstructor: Otabek Bahodirov\nStatus: Officially Verified & Accredited\nVerification URL:\nhttps://alison.com/course/diploma-in-english-a2-level",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                Button(onClick = { viewModel.isCertificateVerificationOpen.value = false }) {
                    Text("Close")
                }
            }
        )
    }
}
