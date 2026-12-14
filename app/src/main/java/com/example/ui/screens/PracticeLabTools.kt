package com.example.ui.screens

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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AcademyModule
import com.example.data.IndentationExercise
import com.example.data.PlaygroundRunResult
import com.example.data.PracticeLabData
import com.example.data.SequenceExercise
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAcademyColors

@Composable
fun QuickSymbolBar(
    onInsertSymbol: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val extraColors = LocalAcademyColors.current
    LazyRow(
        modifier = modifier
            .fillMaxWidth()
            .testTag("quick_symbol_bar"),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        contentPadding = PaddingValues(vertical = 2.dp)
    ) {
        items(PracticeLabData.quickSymbols) { symbol ->
            val label = if (symbol == "  ") "2sp" else symbol
            Surface(
                modifier = Modifier
                    .clickable { onInsertSymbol(symbol) }
                    .testTag("symbol_btn_$label"),
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                border = BorderStroke(1.dp, extraColors.borderSubtle)
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 13.dp, vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = extraColors.yamlKey
                    )
                }
            }
        }
    }
}

fun insertTextAtSelection(current: TextFieldValue, insert: String): TextFieldValue {
    val rawStart = current.selection.start.coerceIn(0, current.text.length)
    val rawEnd = current.selection.end.coerceIn(0, current.text.length)
    val start = minOf(rawStart, rawEnd)
    val end = maxOf(rawStart, rawEnd)
    val updatedText = current.text.substring(0, start) + insert + current.text.substring(end)
    val newCursor = start + insert.length
    return TextFieldValue(text = updatedText, selection = TextRange(newCursor))
}

@Composable
fun LivePlaygroundSection(
    onLabComplete: (String, Int) -> Unit
) {
    val extraColors = LocalAcademyColors.current
    val starters = PracticeLabData.playgroundStarters
    var selectedStarterId by remember { mutableStateOf(starters.first().id) }
    val activeStarter = starters.find { it.id == selectedStarterId } ?: starters.first()

    var editorValue by remember(activeStarter.id) {
        mutableStateOf(TextFieldValue(activeStarter.starterCode))
    }
    var runResult by remember(activeStarter.id) {
        mutableStateOf<PlaygroundRunResult?>(null)
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(starters, key = { it.id }) { starter ->
                FilterChip(
                    selected = starter.id == activeStarter.id,
                    onClick = { selectedStarterId = starter.id },
                    label = { Text(starter.title) },
                    modifier = Modifier.testTag("pg_starter_${starter.id}")
                )
            }
        }

        Text(
            text = activeStarter.descriptionHinglish,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Quick-Symbol Bar right above the code editor
        QuickSymbolBar(
            onInsertSymbol = { sym ->
                editorValue = insertTextAtSelection(editorValue, sym)
            }
        )

        OutlinedTextField(
            value = editorValue,
            onValueChange = { editorValue = it },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("playground_code_editor"),
            textStyle = TextStyle(
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 13.sp,
                lineHeight = 19.sp,
                color = extraColors.codePrimaryText
            ),
            minLines = 7,
            maxLines = 12,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = extraColors.codeBackground,
                unfocusedContainerColor = extraColors.codeBackground,
                focusedBorderColor = extraColors.ciPassGreen,
                unfocusedBorderColor = extraColors.borderSubtle
            )
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = {
                    editorValue = TextFieldValue(activeStarter.starterCode)
                    runResult = null
                },
                modifier = Modifier.height(48.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Filled.Refresh, contentDescription = "Reset code", modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Reset")
            }

            Button(
                onClick = {
                    val result = PracticeLabData.runPlaygroundCode(activeStarter.mode, editorValue.text)
                    runResult = result
                    if (result.isSuccess) {
                        onLabComplete("lab_${activeStarter.id}", 30)
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("playground_run_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = extraColors.ciPassGreen,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Run / Validate", fontWeight = FontWeight.Bold)
            }
        }

        runResult?.let { result ->
            PlaygroundOutputBanner(result = result)
        }
    }
}

@Composable
fun PlaygroundOutputBanner(result: PlaygroundRunResult) {
    val extraColors = LocalAcademyColors.current
    val accent = if (result.isSuccess) extraColors.ciPassGreen else MaterialTheme.colorScheme.error
    val container = if (result.isSuccess) extraColors.ciPassContainer else MaterialTheme.colorScheme.errorContainer

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("playground_output_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = container),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.55f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = result.title,
                style = MaterialTheme.typography.titleSmall,
                color = accent,
                fontWeight = FontWeight.Bold
            )
            result.outputLines.forEach { line ->
                Text(
                    text = line,
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Text(
                text = result.hinglishFeedback,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun IndentationExerciseCard(
    exercise: IndentationExercise,
    isCompleted: Boolean,
    onSolved: (String, Int) -> Unit
) {
    val extraColors = LocalAcademyColors.current
    val spaces = remember(exercise.id) {
        mutableStateListOf(*exercise.lines.map { it.initialSpaces }.toTypedArray())
    }
    var checked by remember(exercise.id) { mutableStateOf(false) }
    var isAllRight by remember(exercise.id) { mutableStateOf(isCompleted) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("indent_card_${exercise.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            if (isAllRight) extraColors.ciPassGreen else extraColors.borderSubtle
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
                Text(
                    text = exercise.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                if (isAllRight) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Solved",
                        tint = extraColors.ciPassGreen
                    )
                }
            }
            Text(
                text = exercise.instructionHinglish,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = extraColors.codeBackground,
                border = BorderStroke(1.dp, extraColors.borderSubtle)
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    exercise.lines.forEachIndexed { idx, line ->
                        val curSpaces = spaces[idx]
                        val lineMatches = curSpaces == line.expectedSpaces
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    when {
                                        checked && lineMatches -> extraColors.codeSelectedLine
                                        checked && !lineMatches -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.5f)
                                        else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.0f)
                                    },
                                    RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 6.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .horizontalScroll(rememberScrollState())
                            ) {
                                Text(
                                    text = "${"·".repeat(curSpaces)}${line.text}",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 12.5.sp,
                                    color = extraColors.codePrimaryText,
                                    softWrap = false
                                )
                            }
                            Surface(
                                modifier = Modifier
                                    .clickable {
                                        if (spaces[idx] >= 2) spaces[idx] = spaces[idx] - 2
                                    }
                                    .testTag("indent_minus_${exercise.id}_$idx"),
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    text = "-2",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)
                                )
                            }
                            Spacer(Modifier.width(4.dp))
                            Surface(
                                modifier = Modifier
                                    .clickable {
                                        if (spaces[idx] <= 6) spaces[idx] = spaces[idx] + 2
                                    }
                                    .testTag("indent_plus_${exercise.id}_$idx"),
                                shape = RoundedCornerShape(8.dp),
                                color = extraColors.ciPassContainer
                            ) {
                                Text(
                                    text = "+2",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = extraColors.ciPassGreen,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            Button(
                onClick = {
                    checked = true
                    val ok = exercise.lines.indices.all { i -> spaces[i] == exercise.lines[i].expectedSpaces }
                    isAllRight = ok
                    if (ok) onSolved(exercise.id, exercise.xpReward)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("indent_check_${exercise.id}"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Check Indentation (+${exercise.xpReward} XP)")
            }

            if (checked) {
                Text(
                    text = if (isAllRight) exercise.explanationHinglish
                    else "Abhi red lines ki spaces sahi nahi hain — 0, 2, 4 space hierarchy check karo!",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isAllRight) extraColors.ciPassGreen else MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
fun SequenceReorderCard(
    exercise: SequenceExercise,
    isCompleted: Boolean,
    onSolved: (String, Int) -> Unit
) {
    val extraColors = LocalAcademyColors.current
    val itemsList = remember(exercise.id) {
        mutableStateListOf(*exercise.initialSteps.toTypedArray())
    }
    var checked by remember(exercise.id) { mutableStateOf(false) }
    var isCorrect by remember(exercise.id) { mutableStateOf(isCompleted) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("seq_card_${exercise.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            if (isCorrect) extraColors.ciPassGreen else extraColors.borderSubtle
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = exercise.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = exercise.instructionHinglish,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            itemsList.forEachIndexed { idx, stepText ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(1.dp, extraColors.borderSubtle)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stepText,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = {
                                if (idx > 0) {
                                    val tmp = itemsList[idx - 1]
                                    itemsList[idx - 1] = itemsList[idx]
                                    itemsList[idx] = tmp
                                }
                            },
                            enabled = idx > 0
                        ) {
                            Icon(Icons.Filled.ArrowUpward, contentDescription = "Move step up", modifier = Modifier.size(18.dp))
                        }
                        IconButton(
                            onClick = {
                                if (idx < itemsList.lastIndex) {
                                    val tmp = itemsList[idx + 1]
                                    itemsList[idx + 1] = itemsList[idx]
                                    itemsList[idx] = tmp
                                }
                            },
                            enabled = idx < itemsList.lastIndex
                        ) {
                            Icon(Icons.Filled.ArrowDownward, contentDescription = "Move step down", modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }

            Button(
                onClick = {
                    checked = true
                    val ok = itemsList.toList() == exercise.correctOrder
                    isCorrect = ok
                    if (ok) onSolved(exercise.id, exercise.xpReward)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("seq_check_${exercise.id}"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Verify Sequence (+${exercise.xpReward} XP)")
            }

            if (checked) {
                Text(
                    text = if (isCorrect) exercise.explanationHinglish
                    else "Order abhi galat hai — step numbers aur logical flow (Build -> Sync -> Gradle -> Upload) check karo!",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isCorrect) extraColors.ciPassGreen else MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
fun ModuleCapstoneTasksSection(
    modules: List<AcademyModule>,
    completedLabIds: Set<String>,
    onSolved: (String, Int) -> Unit
) {
    val extraColors = LocalAcademyColors.current
    var selectedModId by remember { mutableStateOf(modules.first().id) }
    val activeModule = modules.find { it.id == selectedModId } ?: modules.first()
    val task = activeModule.moduleMiniTask

    var codeValue by remember(task.id) { mutableStateOf(TextFieldValue(task.starterCode)) }
    var result by remember(task.id) { mutableStateOf<PlaygroundRunResult?>(null) }
    var showSolution by remember(task.id) { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(modules, key = { it.id }) { mod ->
                val done = completedLabIds.contains(mod.moduleMiniTask.id)
                FilterChip(
                    selected = mod.id == activeModule.id,
                    onClick = { selectedModId = mod.id },
                    label = { Text("Mod ${mod.number}" + if (done) " ✓" else "") }
                )
            }
        }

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
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = task.taskBriefHinglish,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                QuickSymbolBar(
                    onInsertSymbol = { sym -> codeValue = insertTextAtSelection(codeValue, sym) }
                )

                OutlinedTextField(
                    value = codeValue,
                    onValueChange = { codeValue = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("capstone_editor_${task.id}"),
                    textStyle = TextStyle(
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 12.5.sp,
                        lineHeight = 18.sp,
                        color = extraColors.codePrimaryText
                    ),
                    minLines = 6,
                    maxLines = 10,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = extraColors.codeBackground,
                        unfocusedContainerColor = extraColors.codeBackground
                    )
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = { showSolution = !showSolution },
                        modifier = Modifier.height(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(if (showSolution) "Hide Solution" else "See Solution")
                    }
                    Button(
                        onClick = {
                            val check = PracticeLabData.validateCapstoneTask(task, codeValue.text)
                            result = check
                            if (check.isSuccess) onSolved(task.id, task.xpReward)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("capstone_validate_${task.id}"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = extraColors.ciPassGreen,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    ) {
                        Text("Check Task (+${task.xpReward} XP)", fontWeight = FontWeight.Bold)
                    }
                }

                if (showSolution) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = extraColors.codeBackground,
                        border = BorderStroke(1.dp, extraColors.borderSubtle)
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Solution Code:",
                                style = MaterialTheme.typography.labelSmall,
                                color = extraColors.xpAmber
                            )
                            Text(
                                text = task.solutionCode,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 12.sp,
                                color = extraColors.codePrimaryText
                            )
                        }
                    }
                }

                result?.let { PlaygroundOutputBanner(result = it) }
            }
        }
    }
}
