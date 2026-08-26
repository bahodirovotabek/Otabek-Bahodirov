package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CertificatePreviewCard(
    studentName: String,
    certificateCode: String,
    scorePercentage: Int,
    isUnlocked: Boolean,
    onVerifyClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val goldColor = Color(0xFFD4AF37)
    val goldDark = Color(0xFFAA7C11)
    val navyBlue = Color(0xFF071E3D)
    val parchmentBg = Color(0xFFFCFBF7)

    val formattedDate = SimpleDateFormat("MMMM dd, yyyy", Locale.US).format(Date())

    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(16.dp))
            .testTag("diploma_certificate_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = parchmentBg)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .border(
                    width = 2.5.dp,
                    brush = Brush.linearGradient(listOf(goldColor, goldDark, goldColor)),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Alison Official Header Seal
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.WorkspacePremium,
                        contentDescription = "Alison Crest",
                        tint = goldDark,
                        modifier = Modifier.size(28.dp)
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "ALISON ONLINE ACADEMY",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = navyBlue,
                            letterSpacing = 2.sp
                        )
                        Text(
                            text = "GLOBAL CPD ACCREDITED CERTIFICATION",
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = goldDark,
                            letterSpacing = 1.sp
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.WorkspacePremium,
                        contentDescription = "Alison Crest",
                        tint = goldDark,
                        modifier = Modifier.size(28.dp)
                    )
                }

                HorizontalDivider(
                    thickness = 1.dp,
                    color = goldColor.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth(0.85f)
                )

                Text(
                    text = "THIS IS TO CERTIFY THAT",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Gray,
                    letterSpacing = 1.5.sp
                )

                // Student Name in bold display lettering
                Text(
                    text = studentName,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = navyBlue,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                Text(
                    text = "has successfully completed the comprehensive coursework, audio dialogues, and final assessment for the accredited award of",
                    fontSize = 12.sp,
                    color = Color.DarkGray,
                    textAlign = TextAlign.Center,
                    lineHeight = 16.sp,
                    modifier = Modifier.fillMaxWidth(0.92f)
                )

                // Diploma Title Banner
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = navyBlue,
                    modifier = Modifier.fillMaxWidth(0.95f)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "DIPLOMA IN ENGLISH",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = goldColor,
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = "CEFR A2 LEVEL (PRE-INTERMEDIATE)",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Signatures & Gold Seal Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    // Instructor Signature
                    Column(horizontalAlignment = Alignment.Start) {
                        Text(
                            text = "Otabek Bahodirov",
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = navyBlue
                        )
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = Color.Gray,
                            modifier = Modifier.width(110.dp)
                        )
                        Text(
                            text = "Lead ESL Instructor",
                            fontSize = 9.sp,
                            color = Color.Gray
                        )
                    }

                    // Gold Medallion Seal Center
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .background(
                                Brush.radialGradient(listOf(goldColor, goldDark)),
                                CircleShape
                            )
                            .border(1.5.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.Verified,
                                contentDescription = "Verified Seal",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "CEFR A2",
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    // Issue Date & Alison Seal
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = formattedDate,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = navyBlue
                        )
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = Color.Gray,
                            modifier = Modifier.width(100.dp)
                        )
                        Text(
                            text = "Official Issue Date",
                            fontSize = 9.sp,
                            color = Color.Gray
                        )
                    }
                }

                HorizontalDivider(
                    thickness = 1.dp,
                    color = goldColor.copy(alpha = 0.3f),
                    modifier = Modifier.fillMaxWidth()
                )

                // Certificate Footer (Verification Code & Score)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.QrCode,
                            contentDescription = "QR Code",
                            tint = navyBlue,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "ID: $certificateCode",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = navyBlue
                        )
                    }

                    if (isUnlocked && scorePercentage > 0) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = Color(0xFF10B981)
                        ) {
                            Text(
                                text = "Passed: $scorePercentage% Grade",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    } else if (!isUnlocked) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = Color(0xFFEF4444)
                        ) {
                            Text(
                                text = "Exam Required (≥80%)",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
