package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CurriculumModules4To6
import com.example.data.GlossaryTerm
import com.example.data.Lesson
import com.example.ui.components.ExecutionTracerCard
import com.example.ui.components.IndianAnalogyCard
import com.example.ui.components.InteractiveCodeExplainerCard
import com.example.ui.components.SunoReadAloudButton
import com.example.ui.components.XpBadgePill
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAcademyColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LessonDetailScreen(
    lesson: Lesson,
    isCompleted: Boolean,
    isSpeaking: Boolean,
    onToggleReadAloud: (String) -> Unit,
    onStopReadAloud: () -> Unit,
    onCompleteTask: (Lesson) -> Unit,
    onMarkRead: (Lesson) -> Unit,
    onBack: () -> Unit,
    onOpenNextLesson: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val extraColors = LocalAcademyColors.current
    val nextLesson = remember(lesson.id) { CurriculumModules4To6.findNextLesson(lesson.id) }

    var selectedOptionIndex by remember(lesson.id) { mutableIntStateOf(-1) }
    var isTaskAnswered by remember(lesson.id) { mutableStateOf(isCompleted) }
    var selectedTerm by remember(lesson.id) { mutableStateOf<GlossaryTerm?>(lesson.glossaryTerms.firstOrNull()) }

    BackHandler {
        onStopReadAloud()
        onBack()
    }

    DisposableEffect(lesson.id) {
        onDispose {
            onStopReadAloud()
        }
    }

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
            // Back + Read Aloud Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = {
                                onStopReadAloud()
                                onBack()
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("lesson_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back to Modules"
                            )
                        }
                        Text(
                            text = "Lesson ${lesson.lessonNumber}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    SunoReadAloudButton(
                        isSpeaking = isSpeaking,
                        onToggleSpeak = { onToggleReadAloud(lesson.readAloudScript) }
                    )
                }
            }

            // Title & Summary
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        XpBadgePill(xp = lesson.xpReward)
                        if (isCompleted) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = extraColors.ciPassContainer
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        tint = extraColors.ciPassGreen,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = "Completed",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = extraColors.ciPassGreen
                                    )
                                }
                            }
                        }
                    }

                    Text(
                        text = lesson.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Text(
                        text = lesson.summaryHinglish,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Analogy Card
            item {
                IndianAnalogyCard(
                    title = lesson.indianAnalogyTitle,
                    body = lesson.indianAnalogyBody
                )
            }

            // Key Points
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, extraColors.borderSubtle)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.MenuBook,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "Key Takeaways",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        lesson.keyPoints.forEachIndexed { idx, point ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top
                            ) {
                                Box(
                                    modifier = Modifier
                                        .padding(top = 4.dp)
                                        .size(20.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.tertiaryContainer),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${idx + 1}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.tertiary
                                    )
                                }
                                Spacer(Modifier.width(10.dp))
                                Text(
                                    text = point,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // Glossary Terms
            if (lesson.glossaryTerms.isNotEmpty()) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "Key Terms (Tap to Learn)",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            lesson.glossaryTerms.forEach { itemTerm ->
                                val isSel = selectedTerm?.term == itemTerm.term
                                Surface(
                                    modifier = Modifier
                                        .clickable { selectedTerm = itemTerm }
                                        .testTag("glossary_chip_${itemTerm.term}"),
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (isSel) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(
                                        1.dp,
                                        if (isSel) MaterialTheme.colorScheme.tertiary else extraColors.borderSubtle
                                    )
                                ) {
                                    Text(
                                        text = itemTerm.term,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isSel) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }
                        selectedTerm?.let { term ->
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    text = "${term.term}: ${term.simpleHinglish}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Line-by-Line Code Explainer
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Line-by-Line Code Breakdown",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Kisi bhi line par tap karo aur neeche uska simple Hinglish explanation dekho.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    InteractiveCodeExplainerCard(
                        fileName = lesson.codeFileName,
                        lines = lesson.codeLines
                    )
                }
            }

            // Optional Embedded Step-by-Step Execution Tracer
            lesson.executionTrace?.let { trace ->
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Step-by-Step Execution Tracer",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "'Next Line' dabao aur dekho code chalte waqt variables live kaise badalte hain!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        ExecutionTracerCard(trace = trace)
                    }
                }
            }

            // Quick Mini-Task
            item {
                val task = lesson.miniTask
                val isCorrectChoice = selectedOptionIndex == task.correctOptionIndex

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("mini_task_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(
                        width = 1.5.dp,
                        color = when {
                            isTaskAnswered && (isCorrectChoice || isCompleted) -> extraColors.ciPassGreen
                            selectedOptionIndex != -1 && !isCorrectChoice -> MaterialTheme.colorScheme.error
                            else -> extraColors.xpAmber.copy(alpha = 0.6f)
                        }
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.Build,
                                    contentDescription = null,
                                    tint = extraColors.xpAmber,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "QUICK CHECK: ${task.title}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = extraColors.xpAmber
                                )
                            }
                            Text(
                                text = "+${lesson.xpReward} XP",
                                style = MaterialTheme.typography.labelSmall,
                                color = extraColors.ciPassGreen,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Text(
                            text = task.promptHinglish,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = extraColors.codeBackground,
                            border = BorderStroke(1.dp, extraColors.borderSubtle)
                        ) {
                            Text(
                                text = task.brokenOrBlankSnippet,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 13.sp,
                                color = extraColors.yamlKeyword,
                                modifier = Modifier.padding(14.dp)
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            task.options.forEachIndexed { idx, optionText ->
                                val isPicked = selectedOptionIndex == idx
                                val isAnswerRight = idx == task.correctOptionIndex
                                val bgColor = when {
                                    isPicked && isAnswerRight -> extraColors.ciPassContainer
                                    isPicked && !isAnswerRight -> MaterialTheme.colorScheme.errorContainer
                                    isCompleted && isAnswerRight -> extraColors.ciPassContainer.copy(alpha = 0.6f)
                                    else -> MaterialTheme.colorScheme.surfaceVariant
                                }
                                val borderColor = when {
                                    isPicked && isAnswerRight -> extraColors.ciPassGreen
                                    isPicked && !isAnswerRight -> MaterialTheme.colorScheme.error
                                    isCompleted && isAnswerRight -> extraColors.ciPassGreen.copy(alpha = 0.6f)
                                    else -> extraColors.borderSubtle
                                }

                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            selectedOptionIndex = idx
                                            if (idx == task.correctOptionIndex) {
                                                isTaskAnswered = true
                                                onCompleteTask(lesson)
                                            }
                                        }
                                        .testTag("mini_task_option_$idx"),
                                    shape = RoundedCornerShape(14.dp),
                                    color = bgColor,
                                    border = BorderStroke(1.dp, borderColor)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 14.dp, vertical = 14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = optionText,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.weight(1f)
                                        )
                                        if (isPicked) {
                                            Icon(
                                                imageVector = if (isAnswerRight) Icons.Filled.CheckCircle else Icons.Filled.ErrorOutline,
                                                contentDescription = null,
                                                tint = if (isAnswerRight) extraColors.ciPassGreen else MaterialTheme.colorScheme.error,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        AnimatedVisibility(visible = selectedOptionIndex != -1 || isCompleted) {
                            val showSuccess = isCorrectChoice || (selectedOptionIndex == -1 && isCompleted)
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("mini_task_feedback"),
                                shape = RoundedCornerShape(12.dp),
                                color = if (showSuccess) extraColors.ciPassContainer else MaterialTheme.colorScheme.errorContainer
                            ) {
                                Text(
                                    text = if (showSuccess) task.successFeedbackHinglish else task.wrongFeedbackHinglish,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (showSuccess) extraColors.ciPassGreen else MaterialTheme.colorScheme.error,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Bottom Navigation Buttons
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (!isCompleted) {
                        OutlinedButton(
                            onClick = { onMarkRead(lesson) },
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("mark_lesson_read_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Mark Done")
                        }
                    }
                    if (nextLesson != null) {
                        Button(
                            onClick = {
                                onStopReadAloud()
                                onOpenNextLesson(nextLesson.id)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("next_lesson_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = extraColors.ciPassGreen,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) {
                            Text("Next Lesson", fontWeight = FontWeight.Bold)
                            Spacer(Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}
