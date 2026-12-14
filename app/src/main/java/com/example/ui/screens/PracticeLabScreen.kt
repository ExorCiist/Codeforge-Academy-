package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.FormatIndentIncrease
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AcademyModule
import com.example.data.ErrorLogChallenge
import com.example.data.PracticeLabData
import com.example.data.PredictChallenge
import com.example.data.UserProgress
import com.example.data.YamlTemplate
import com.example.ui.components.ExecutionTracerCard
import com.example.ui.components.XpBadgePill
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAcademyColors

enum class PracticeLabTool(val title: String, val icon: ImageVector) {
    FLASHCARDS("Flashcards", Icons.Filled.Style),
    BLUEPRINTS("App Builder", Icons.Filled.Build),
    BUG_HUNT("Bug Hunt", Icons.Filled.BugReport),
    LAUNCH_CHECKLIST("Launch List", Icons.Filled.Checklist),
    PREDICT("Predict Output", Icons.Filled.Psychology),
    PLAYGROUND("Playground", Icons.Filled.Terminal),
    TRACER("Line Tracer", Icons.Filled.PlayCircle),
    ERROR_LOGS("Error Logs", Icons.Filled.BugReport),
    SYNTAX("Indent & Order", Icons.Filled.FormatIndentIncrease),
    MODULE_TASKS("Module Tasks", Icons.Filled.TaskAlt),
    YAML_COPY("YAML Copy", Icons.Filled.Code)
}

@Composable
fun PracticeLabScreen(
    modules: List<AcademyModule>,
    yamlTemplates: List<YamlTemplate>,
    progress: UserProgress,
    initialTool: PracticeLabTool = PracticeLabTool.FLASHCARDS,
    onRecordLabCompletion: (String, Int) -> Unit,
    onMarkCardMastered: (String, Int) -> Unit,
    onCardRevisedAgain: () -> Unit,
    onToggleChecklistItem: (String) -> Unit,
    onResetChecklist: () -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val extraColors = LocalAcademyColors.current
    var activeTool by remember(initialTool) { mutableStateOf(initialTool) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Practice Lab",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Flashcards, Mini-App Builder, Bug-Hunt, Launch Checklist & Playground",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    XpBadgePill(xp = progress.practiceLabScore)
                }
            }

            // Tool Switcher Row
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(PracticeLabTool.entries, key = { it.name }) { tool ->
                        val selected = tool == activeTool
                        FilterChip(
                            selected = selected,
                            onClick = { activeTool = tool },
                            modifier = Modifier.testTag("lab_tab_${tool.name.lowercase()}"),
                            label = { Text(tool.title) },
                            leadingIcon = {
                                Icon(tool.icon, contentDescription = null, modifier = Modifier.size(16.dp))
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = extraColors.ciPassContainer,
                                selectedLabelColor = extraColors.ciPassGreen,
                                selectedLeadingIconColor = extraColors.ciPassGreen
                            )
                        )
                    }
                }
            }

            when (activeTool) {
                PracticeLabTool.FLASHCARDS -> {
                    item {
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            FlashcardsDeckSection(
                                progress = progress,
                                onMarkCardMastered = onMarkCardMastered,
                                onCardRevisedAgain = onCardRevisedAgain,
                                onShowMessage = onShowMessage
                            )
                        }
                    }
                }

                PracticeLabTool.BLUEPRINTS -> {
                    item {
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            MiniAppBlueprintsSection(
                                completedLabIds = progress.completedLabIds,
                                onSolved = onRecordLabCompletion,
                                onShowMessage = onShowMessage
                            )
                        }
                    }
                }

                PracticeLabTool.BUG_HUNT -> {
                    item {
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            BugHuntSimulatorSection(
                                completedLabIds = progress.completedLabIds,
                                onSolved = onRecordLabCompletion,
                                onShowMessage = onShowMessage
                            )
                        }
                    }
                }

                PracticeLabTool.LAUNCH_CHECKLIST -> {
                    item {
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            LaunchChecklistSection(
                                completedIds = progress.completedChecklistIds,
                                onToggleItem = onToggleChecklistItem,
                                onResetChecklist = onResetChecklist,
                                onShowMessage = onShowMessage
                            )
                        }
                    }
                }

                PracticeLabTool.PREDICT -> {
                    items(PracticeLabData.predictChallenges, key = { it.id }) { challenge ->
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            PredictOutputCard(
                                challenge = challenge,
                                isCompleted = progress.completedLabIds.contains(challenge.id),
                                onSolved = { id, xp ->
                                    onRecordLabCompletion(id, xp)
                                    onShowMessage("Shabaash! Sahi prediction (+$xp XP saved offline)")
                                }
                            )
                        }
                    }
                }

                PracticeLabTool.PLAYGROUND -> {
                    item {
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            LivePlaygroundSection(
                                onLabComplete = { id, xp ->
                                    onRecordLabCompletion(id, xp)
                                }
                            )
                        }
                    }
                }

                PracticeLabTool.TRACER -> {
                    items(PracticeLabData.labExecutionTraces, key = { it.title }) { trace ->
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            ExecutionTracerCard(
                                trace = trace,
                                onCompletedAllSteps = {
                                    onRecordLabCompletion("trace_${trace.title}", 25)
                                    onShowMessage("Execution trace complete! +25 XP")
                                }
                            )
                        }
                    }
                }

                PracticeLabTool.ERROR_LOGS -> {
                    items(PracticeLabData.errorLogChallenges, key = { it.id }) { challenge ->
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            ErrorLogDetectiveCard(
                                challenge = challenge,
                                isCompleted = progress.completedLabIds.contains(challenge.id),
                                onSolved = { id, xp ->
                                    onRecordLabCompletion(id, xp)
                                    onShowMessage("Error caught like a Pro! +$xp XP")
                                }
                            )
                        }
                    }
                }

                PracticeLabTool.SYNTAX -> {
                    items(PracticeLabData.indentationExercises, key = { it.id }) { ex ->
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            IndentationExerciseCard(
                                exercise = ex,
                                isCompleted = progress.completedLabIds.contains(ex.id),
                                onSolved = { id, xp ->
                                    onRecordLabCompletion(id, xp)
                                    onShowMessage("YAML Indentation Perfect! +$xp XP")
                                }
                            )
                        }
                    }
                    items(PracticeLabData.sequenceExercises, key = { it.id }) { ex ->
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            SequenceReorderCard(
                                exercise = ex,
                                isCompleted = progress.completedLabIds.contains(ex.id),
                                onSolved = { id, xp ->
                                    onRecordLabCompletion(id, xp)
                                    onShowMessage("Workflow Order Perfect! +$xp XP")
                                }
                            )
                        }
                    }
                }

                PracticeLabTool.MODULE_TASKS -> {
                    item {
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            ModuleCapstoneTasksSection(
                                modules = modules,
                                completedLabIds = progress.completedLabIds,
                                onSolved = { id, xp ->
                                    onRecordLabCompletion(id, xp)
                                    onShowMessage("Module Mini-Task Passed! +$xp XP")
                                }
                            )
                        }
                    }
                }

                PracticeLabTool.YAML_COPY -> {
                    items(yamlTemplates, key = { it.id }) { template ->
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            QuickCopyYamlCard(
                                template = template,
                                onCopied = { msg -> onShowMessage(msg) }
                            )
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(14.dp)) }
        }
    }
}

@Composable
private fun PredictOutputCard(
    challenge: PredictChallenge,
    isCompleted: Boolean,
    onSolved: (String, Int) -> Unit
) {
    val extraColors = LocalAcademyColors.current
    var pickedIndex by remember(challenge.id) { mutableIntStateOf(-1) }
    var revealed by remember(challenge.id) { mutableStateOf(isCompleted) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("predict_card_${challenge.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            if (isCompleted) extraColors.ciPassGreen.copy(alpha = 0.6f) else extraColors.borderSubtle
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer
                ) {
                    Text(
                        text = challenge.category,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                if (isCompleted) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = "Done", tint = extraColors.ciPassGreen)
                } else {
                    Text(
                        text = "+${challenge.xpReward} XP",
                        style = MaterialTheme.typography.labelSmall,
                        color = extraColors.xpAmber,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                text = challenge.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = extraColors.codeBackground,
                border = BorderStroke(1.dp, extraColors.borderSubtle)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(12.dp)
                ) {
                    Text(
                        text = challenge.codeSnippet,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 12.5.sp,
                        lineHeight = 18.sp,
                        color = extraColors.codePrimaryText,
                        softWrap = false
                    )
                }
            }

            Text(
                text = challenge.questionHinglish,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                challenge.options.forEachIndexed { idx, opt ->
                    val isPicked = pickedIndex == idx
                    val isAnswer = idx == challenge.correctOptionIndex
                    val bg = when {
                        revealed && isAnswer -> extraColors.ciPassContainer
                        revealed && isPicked && !isAnswer -> MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }
                    val border = when {
                        revealed && isAnswer -> extraColors.ciPassGreen
                        revealed && isPicked && !isAnswer -> MaterialTheme.colorScheme.error
                        else -> extraColors.borderSubtle
                    }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                pickedIndex = idx
                                revealed = true
                                if (isAnswer) onSolved(challenge.id, challenge.xpReward)
                            }
                            .testTag("predict_opt_${challenge.id}_$idx"),
                        shape = RoundedCornerShape(12.dp),
                        color = bg,
                        border = BorderStroke(1.dp, border)
                    ) {
                        Text(
                            text = opt,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                        )
                    }
                }
            }

            AnimatedVisibility(visible = revealed) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = extraColors.codeExplanationBg,
                    border = BorderStroke(1.dp, extraColors.ciPassGreen.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Actual Output: ${challenge.actualOutput}",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = extraColors.ciPassGreen
                        )
                        Text(
                            text = challenge.explanationHinglish,
                            style = MaterialTheme.typography.bodySmall,
                            color = extraColors.codePrimaryText
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ErrorLogDetectiveCard(
    challenge: ErrorLogChallenge,
    isCompleted: Boolean,
    onSolved: (String, Int) -> Unit
) {
    val extraColors = LocalAcademyColors.current
    var tappedLineIndex by remember(challenge.id) { mutableIntStateOf(-1) }
    var pickedReasonIndex by remember(challenge.id) { mutableIntStateOf(-1) }
    val lineRight = tappedLineIndex == challenge.errorLineIndex
    val reasonRight = pickedReasonIndex == challenge.correctReasonIndex

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("error_log_card_${challenge.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            if (isCompleted || (lineRight && reasonRight)) extraColors.ciPassGreen else extraColors.borderSubtle
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = challenge.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = challenge.contextHinglish,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Realistic tappable terminal log
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = extraColors.codeBackground,
                border = BorderStroke(1.dp, extraColors.borderSubtle)
            ) {
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    challenge.logLines.forEachIndexed { idx, logLine ->
                        val isTapped = tappedLineIndex == idx
                        val bg = when {
                            isTapped && idx == challenge.errorLineIndex -> extraColors.codeSelectedLine
                            isTapped -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f)
                            else -> Color.Transparent
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(bg)
                                .clickable { tappedLineIndex = idx }
                                .testTag("err_line_${challenge.id}_$idx")
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${idx + 1}",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 11.sp,
                                color = extraColors.codeLineNumber,
                                modifier = Modifier.width(20.dp)
                            )
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .horizontalScroll(rememberScrollState())
                            ) {
                                Text(
                                    text = logLine,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.5.sp,
                                    color = if (logLine.contains("error", ignoreCase = true) ||
                                        logLine.contains("denied", ignoreCase = true) ||
                                        logLine.contains("FAILED", ignoreCase = true) ||
                                        logLine.contains("not found", ignoreCase = true) ||
                                        logLine.contains("not implemented", ignoreCase = true) ||
                                        logLine.contains("401")
                                    ) MaterialTheme.colorScheme.error else extraColors.codePrimaryText,
                                    softWrap = false
                                )
                            }
                        }
                    }
                }
            }

            if (tappedLineIndex != -1) {
                Text(
                    text = if (lineRight) "Step 1 Done! Sahi error line pakdi — ab neeche exact reason chuno:"
                    else "Yeh normal info line hai — asli ERROR / Permission denied / 401 wali line par tap karo!",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (lineRight) extraColors.ciPassGreen else MaterialTheme.colorScheme.error
                )
            }

            AnimatedVisibility(visible = lineRight || isCompleted) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    challenge.reasonOptions.forEachIndexed { idx, opt ->
                        val isPicked = pickedReasonIndex == idx
                        val isAns = idx == challenge.correctReasonIndex
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    pickedReasonIndex = idx
                                    if (isAns) onSolved(challenge.id, challenge.xpReward)
                                }
                                .testTag("err_reason_${challenge.id}_$idx"),
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                isPicked && isAns -> extraColors.ciPassContainer
                                isPicked && !isAns -> MaterialTheme.colorScheme.errorContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            },
                            border = BorderStroke(
                                1.dp,
                                when {
                                    isPicked && isAns -> extraColors.ciPassGreen
                                    isPicked && !isAns -> MaterialTheme.colorScheme.error
                                    else -> extraColors.borderSubtle
                                }
                            )
                        ) {
                            Text(
                                text = opt,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    if (reasonRight || isCompleted) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = extraColors.ciPassContainer
                        ) {
                            Text(
                                text = challenge.fixExplanationHinglish,
                                style = MaterialTheme.typography.bodySmall,
                                color = extraColors.ciPassGreen,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickCopyYamlCard(
    template: YamlTemplate,
    onCopied: (String) -> Unit
) {
    val context = LocalContext.current
    val extraColors = LocalAcademyColors.current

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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = template.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = template.filePath,
                        style = MaterialTheme.typography.labelSmall,
                        color = extraColors.yamlKey
                    )
                }
                Button(
                    onClick = {
                        val cb = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        cb.setPrimaryClip(ClipData.newPlainText(template.filePath, template.rawCopyableCode))
                        onCopied("${template.filePath} copy ho gaya!")
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = extraColors.ciPassGreen,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Icon(Icons.Filled.ContentCopy, contentDescription = "Copy", modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Copy", fontWeight = FontWeight.Bold)
                }
            }
            Text(
                text = template.descriptionHinglish,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = extraColors.codeBackground,
                border = BorderStroke(1.dp, extraColors.borderSubtle)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(12.dp)
                ) {
                    Text(
                        text = template.rawCopyableCode,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.5.sp,
                        lineHeight = 18.sp,
                        color = extraColors.codePrimaryText,
                        softWrap = false
                    )
                }
            }
        }
    }
}
