package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AcademyModule
import com.example.data.ExpertBuilderData
import com.example.data.Lesson
import com.example.data.UserProgress
import com.example.ui.components.SectionHeaderRow
import com.example.ui.components.moduleIconForKey
import com.example.ui.theme.LocalAcademyColors

@Composable
fun HomeScreen(
    modules: List<AcademyModule>,
    allLessons: List<Lesson>,
    progress: UserProgress,
    onContinueLearning: () -> Unit,
    onOpenModule: (String) -> Unit,
    onOpenPracticeLab: (PracticeLabTool) -> Unit,
    onOpenVoiceExam: () -> Unit,
    modifier: Modifier = Modifier
) {
    val extraColors = LocalAcademyColors.current
    val totalLessons = allLessons.size.coerceAtLeast(1)
    val completedCount = progress.completedLessonIds.size
    val overallProgress = (completedCount.toFloat() / totalLessons.toFloat()).coerceIn(0f, 1f)
    val nextLesson = allLessons.firstOrNull { !progress.completedLessonIds.contains(it.id) } ?: allLessons.first()
    val streakDays = progress.activeStreakForDay()
    val totalCards = ExpertBuilderData.revisionFlashcards.size
    val totalChecklist = ExpertBuilderData.launchChecklistItems.size

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Hero Banner Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("hero_continue_card"),
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(1.dp, extraColors.borderSubtle),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_banner_1797190582436),
                            contentDescription = "CodeForge Zero to APK and AI Apps hero artwork",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(214.dp)
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(214.dp)
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color(0x660D1117),
                                            Color(0xCC0D1117),
                                            Color(0xF50D1117)
                                        )
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = Color(0xFF132E1E),
                                    border = BorderStroke(1.dp, Color(0x883FB950))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.OfflinePin,
                                            contentDescription = null,
                                            tint = Color(0xFF3FB950),
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(Modifier.width(4.dp))
                                        Text(
                                            text = "Offline Progress",
                                            style = MaterialTheme.typography.labelSmall.copy(color = Color(0xFF3FB950))
                                        )
                                    }
                                }
                                Text(
                                    text = progress.levelTitleHinglish,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color(0xFFF59E0B),
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(Modifier.height(10.dp))

                            Text(
                                text = "Zero to APK & AI Apps",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFF8B949E)
                            )
                            Text(
                                text = nextLesson.title,
                                style = MaterialTheme.typography.titleLarge,
                                color = Color(0xFFF0F6FC)
                            )

                            LinearProgressIndicator(
                                progress = { overallProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(999.dp)),
                                color = Color(0xFF3FB950),
                                trackColor = Color(0xFF2D3748),
                                strokeCap = StrokeCap.Round
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "$completedCount / $totalLessons Lessons Done",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFC9D1D9)
                                )
                                Button(
                                    onClick = onContinueLearning,
                                    modifier = Modifier.testTag("continue_learning_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF3FB950),
                                        contentColor = Color(0xFF041C0A)
                                    )
                                ) {
                                    Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = if (completedCount == 0) "Start Now" else "Continue",
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 4 Quick Stat Tiles (including Daily Streak!)
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StatMiniCard(
                        icon = Icons.Filled.Bolt,
                        label = "Streak",
                        value = "${streakDays}d",
                        accent = extraColors.xpAmber,
                        modifier = Modifier.weight(1f)
                    )
                    StatMiniCard(
                        icon = Icons.Rounded.AutoStories,
                        label = "Lessons",
                        value = "$completedCount/$totalLessons",
                        accent = extraColors.ciPassGreen,
                        modifier = Modifier.weight(1f)
                    )
                    StatMiniCard(
                        icon = Icons.Rounded.Code,
                        label = "Lab XP",
                        value = "${progress.practiceLabScore}",
                        accent = extraColors.xpAmber,
                        modifier = Modifier.weight(1f)
                    )
                    StatMiniCard(
                        icon = Icons.Filled.Mic,
                        label = "Viva",
                        value = "${progress.bestVivaScoreOutOfTen}/10",
                        accent = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Expert Builder Hub (Features 1, 2, 3, 6 + Lab/Voice)
            item {
                SectionHeaderRow(
                    title = "Expert Builder Hub",
                    subtitle = "Roz 5-min revision, real mini-app builds, bug hunting & Play Store launch tracker"
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickActionCard(
                            title = "5-Min Flashcards",
                            subtitle = "${progress.masteredFlashcardIds.size}/$totalCards mastered",
                            icon = Icons.Filled.Style,
                            accent = extraColors.xpAmber,
                            onClick = { onOpenPracticeLab(PracticeLabTool.FLASHCARDS) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("home_flashcards_card")
                        )
                        QuickActionCard(
                            title = "App Blueprints",
                            subtitle = "Build 3 real mini-apps",
                            icon = Icons.Filled.Build,
                            accent = extraColors.ciPassGreen,
                            onClick = { onOpenPracticeLab(PracticeLabTool.BLUEPRINTS) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("home_blueprints_card")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickActionCard(
                            title = "Bug-Hunt Lab",
                            subtitle = "Fix 3 broken app files",
                            icon = Icons.Filled.BugReport,
                            accent = MaterialTheme.colorScheme.error,
                            onClick = { onOpenPracticeLab(PracticeLabTool.BUG_HUNT) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("home_bughunt_card")
                        )
                        QuickActionCard(
                            title = "Launch Checklist",
                            subtitle = "${progress.completedChecklistIds.size}/$totalChecklist Play Store ready",
                            icon = Icons.Filled.Checklist,
                            accent = MaterialTheme.colorScheme.tertiary,
                            onClick = { onOpenPracticeLab(PracticeLabTool.LAUNCH_CHECKLIST) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("home_checklist_card")
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickActionCard(
                            title = "Code Playground",
                            subtitle = "JS, HTML, YAML & JSON",
                            icon = Icons.Filled.Science,
                            accent = extraColors.ciPassGreen,
                            onClick = { onOpenPracticeLab(PracticeLabTool.PLAYGROUND) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("home_practice_lab_card")
                        )
                        QuickActionCard(
                            title = "Voice Exam",
                            subtitle = "Module & Final Viva",
                            icon = Icons.Filled.Mic,
                            accent = MaterialTheme.colorScheme.tertiary,
                            onClick = onOpenVoiceExam,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("home_voice_viva_card")
                        )
                    }
                }
            }

            // 8-Module Learning Roadmap
            item {
                SectionHeaderRow(
                    title = "8-Module Roadmap",
                    subtitle = "Coding Basics se AI Apps, Release APK & Monetization tak"
                )
            }

            items(modules, key = { it.id }) { module ->
                val doneInModule = module.lessons.count { progress.completedLessonIds.contains(it.id) }
                val totalInModule = module.lessons.size.coerceAtLeast(1)
                val isModuleDone = doneInModule == totalInModule

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenModule(module.id) }
                        .testTag("roadmap_module_${module.number}"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (isModuleDone) extraColors.ciPassGreen.copy(alpha = 0.5f) else extraColors.borderSubtle
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    if (isModuleDone) extraColors.ciPassContainer
                                    else MaterialTheme.colorScheme.surfaceVariant
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isModuleDone) Icons.Filled.CheckCircle else moduleIconForKey(module.iconKey),
                                contentDescription = module.title,
                                tint = if (isModuleDone) extraColors.ciPassGreen else MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "MODULE ${module.number}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = extraColors.xpAmber
                                )
                                Text(
                                    text = "• $doneInModule/$totalInModule done",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isModuleDone) extraColors.ciPassGreen else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = module.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = module.hinglishSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(8.dp))
                            LinearProgressIndicator(
                                progress = { doneInModule.toFloat() / totalInModule.toFloat() },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(5.dp)
                                    .clip(RoundedCornerShape(999.dp)),
                                color = extraColors.ciPassGreen,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                strokeCap = StrokeCap.Round
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open module",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun StatMiniCard(
    icon: ImageVector,
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val extraColors = LocalAcademyColors.current
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, extraColors.borderSubtle)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = label, tint = accent, modifier = Modifier.size(20.dp))
            Spacer(Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun QuickActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = title, tint = accent, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(10.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
