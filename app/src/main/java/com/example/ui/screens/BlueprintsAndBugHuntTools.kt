package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.BugHuntChallenge
import com.example.data.ExpertBuilderData
import com.example.data.MiniAppBlueprint
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAcademyColors

@Composable
fun MiniAppBlueprintsSection(
    completedLabIds: Set<String>,
    onSolved: (String, Int) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val extraColors = LocalAcademyColors.current
    val blueprints = ExpertBuilderData.miniAppBlueprints
    var selectedBlueprintId by remember { mutableStateOf(blueprints.first().id) }
    val activeBlueprint = blueprints.find { it.id == selectedBlueprintId } ?: blueprints.first()

    val solvedStepNumbers = remember(activeBlueprint.id) {
        mutableStateListOf<Int>().apply {
            if (completedLabIds.contains(activeBlueprint.id)) {
                addAll(activeBlueprint.steps.map { it.stepNumber })
            }
        }
    }
    val wrongSelections = remember(activeBlueprint.id) { mutableStateMapOf<Int, Int>() }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Blueprint Selector Chips
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(blueprints, key = { it.id }) { bp ->
                val done = completedLabIds.contains(bp.id)
                FilterChip(
                    selected = bp.id == activeBlueprint.id,
                    onClick = { selectedBlueprintId = bp.id },
                    label = { Text(bp.title.substringBefore(" (") + if (done) " ✓" else "") },
                    modifier = Modifier.testTag("blueprint_chip_${bp.id}")
                )
            }
        }

        // Blueprint Header + Progress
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
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = activeBlueprint.difficulty,
                        style = MaterialTheme.typography.labelSmall,
                        color = extraColors.xpAmber,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${solvedStepNumbers.size}/${activeBlueprint.steps.size} Steps Built",
                        style = MaterialTheme.typography.labelMedium,
                        color = extraColors.ciPassGreen,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = activeBlueprint.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = activeBlueprint.subtitleHinglish,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                LinearProgressIndicator(
                    progress = {
                        (solvedStepNumbers.size.toFloat() / activeBlueprint.steps.size.coerceAtLeast(1).toFloat())
                            .coerceIn(0f, 1f)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = extraColors.ciPassGreen,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    strokeCap = StrokeCap.Round
                )
            }
        }

        // Interactive Live Mini-App Preview (features unlock as steps are assembled!)
        LiveMiniAppPreviewCard(
            blueprint = activeBlueprint,
            unlockedSteps = solvedStepNumbers.toSet()
        )

        // 4 Step-by-Step Assembly Cards
        activeBlueprint.steps.forEach { step ->
            val isStepDone = solvedStepNumbers.contains(step.stepNumber)
            val wrongPick = wrongSelections[step.stepNumber]

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("bp_step_${activeBlueprint.id}_${step.stepNumber}"),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(
                    1.dp,
                    if (isStepDone) extraColors.ciPassGreen else extraColors.borderSubtle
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
                            text = step.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        if (isStepDone) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = "Built", tint = extraColors.ciPassGreen)
                        }
                    }

                    Text(
                        text = step.goalHinglish,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        step.options.forEachIndexed { idx, codeOption ->
                            val isCorrectOpt = idx == step.correctOptionIndex
                            val isWrongPicked = wrongPick == idx && !isCorrectOpt
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        if (isCorrectOpt) {
                                            wrongSelections.remove(step.stepNumber)
                                            if (!solvedStepNumbers.contains(step.stepNumber)) {
                                                solvedStepNumbers.add(step.stepNumber)
                                                if (solvedStepNumbers.size == activeBlueprint.steps.size) {
                                                    onSolved(activeBlueprint.id, activeBlueprint.xpReward)
                                                    onShowMessage("Mini-App Built! +${activeBlueprint.xpReward} XP saved offline!")
                                                } else {
                                                    onShowMessage("Unlocked: ${step.unlockedFeatureLabel}!")
                                                }
                                            }
                                        } else {
                                            wrongSelections[step.stepNumber] = idx
                                        }
                                    }
                                    .testTag("bp_opt_${activeBlueprint.id}_${step.stepNumber}_$idx"),
                                shape = RoundedCornerShape(12.dp),
                                color = when {
                                    isStepDone && isCorrectOpt -> extraColors.ciPassContainer
                                    isWrongPicked -> MaterialTheme.colorScheme.errorContainer
                                    else -> extraColors.codeBackground
                                },
                                border = BorderStroke(
                                    1.dp,
                                    when {
                                        isStepDone && isCorrectOpt -> extraColors.ciPassGreen
                                        isWrongPicked -> MaterialTheme.colorScheme.error
                                        else -> extraColors.borderSubtle
                                    }
                                )
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState())
                                        .padding(horizontal = 12.dp, vertical = 11.dp)
                                ) {
                                    Text(
                                        text = codeOption,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 12.sp,
                                        color = if (isStepDone && isCorrectOpt) extraColors.ciPassGreen
                                        else extraColors.codePrimaryText,
                                        softWrap = false
                                    )
                                }
                            }
                        }
                    }

                    if (wrongPick != null && !isStepDone) {
                        Text(
                            text = "Yeh option app mein bug ya error layega — ek baar phir dhyan se code padho!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }

                    AnimatedVisibility(visible = isStepDone) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = extraColors.ciPassContainer
                        ) {
                            Text(
                                text = "✓ ${step.unlockedFeatureLabel}: ${step.explanationHinglish}",
                                style = MaterialTheme.typography.bodySmall,
                                color = extraColors.ciPassGreen,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

private data class DemoExpense(val id: Int, val label: String, val amount: Int)
private data class DemoNote(val id: Int, val text: String)
private data class DemoChatMsg(val id: Int, val isUser: Boolean, val text: String)

@Composable
private fun LiveMiniAppPreviewCard(
    blueprint: MiniAppBlueprint,
    unlockedSteps: Set<Int>
) {
    val extraColors = LocalAcademyColors.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("bp_live_preview_${blueprint.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.5.dp, extraColors.xpAmber.copy(alpha = 0.55f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Build, contentDescription = null, tint = extraColors.xpAmber, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "LIVE MINI-APP PREVIEW",
                        style = MaterialTheme.typography.labelMedium,
                        color = extraColors.xpAmber,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = "${unlockedSteps.size}/4 Features Active",
                    style = MaterialTheme.typography.labelSmall,
                    color = extraColors.ciPassGreen
                )
            }

            when (blueprint.previewType) {
                "expense" -> ExpenseTrackerPreview(unlockedSteps = unlockedSteps)
                "notes" -> QuickNotesPreview(unlockedSteps = unlockedSteps)
                else -> AiChatPreview(unlockedSteps = unlockedSteps)
            }
        }
    }
}

@Composable
private fun ExpenseTrackerPreview(unlockedSteps: Set<Int>) {
    val extraColors = LocalAcademyColors.current
    val expenses = remember {
        mutableStateListOf(
            DemoExpense(1, "Cutting Chai", 20),
            DemoExpense(2, "Metro Card", 100)
        )
    }
    var nextId by remember { mutableIntStateOf(3) }
    val step1 = unlockedSteps.contains(1)
    val step2 = unlockedSteps.contains(2)
    val step3 = unlockedSteps.contains(3)
    val step4 = unlockedSteps.contains(4)

    if (!step1) {
        LockedPreviewBanner("Step 1 complete karo to activate Kharcha Book state!")
        return
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (step3) {
            val total = expenses.sumOf { it.amount }
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = extraColors.ciPassContainer
            ) {
                Text(
                    text = "Total Kharcha: ₹$total (${expenses.size} items)",
                    style = MaterialTheme.typography.titleSmall,
                    color = extraColors.ciPassGreen,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }

        if (step2) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { expenses.add(DemoExpense(nextId++, "Samosa + Chai", 35)) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Chai ₹35", fontSize = 12.sp)
                }
                Button(
                    onClick = { expenses.add(DemoExpense(nextId++, "Auto Fare", 60)) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Auto ₹60", fontSize = 12.sp)
                }
            }
        } else {
            LockedPreviewBanner("Step 2 solve karo to unlock Add Expense buttons!")
        }

        expenses.forEach { item ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(item.label, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                    Text("₹${item.amount}", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = extraColors.xpAmber)
                    if (step4) {
                        IconButton(onClick = { expenses.removeAll { it.id == item.id } }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Delete expense", tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickNotesPreview(unlockedSteps: Set<Int>) {
    val extraColors = LocalAcademyColors.current
    val notes = remember {
        mutableStateListOf(
            DemoNote(1, "GitHub Actions mein chmod +x gradlew yaad rakhna"),
            DemoNote(2, "Release build ke liye bundleRelease (.aab) chalana")
        )
    }
    var nextId by remember { mutableIntStateOf(3) }
    var draft by remember { mutableStateOf("") }
    var search by remember { mutableStateOf("") }

    val step1 = unlockedSteps.contains(1)
    val step2 = unlockedSteps.contains(2)
    val step3 = unlockedSteps.contains(3)
    val step4 = unlockedSteps.contains(4)

    if (!step1) {
        LockedPreviewBanner("Step 1 complete karo to unlock Note Composer!")
        return
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (step3) {
            Text(
                text = "✓ localStorage Auto-Save Active",
                style = MaterialTheme.typography.labelSmall,
                color = extraColors.ciPassGreen
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = draft,
                onValueChange = { draft = it },
                placeholder = { Text("Naya note likho...", fontSize = 12.sp) },
                singleLine = true,
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp)
            )
            Button(
                onClick = {
                    if (draft.trim().isNotEmpty()) {
                        notes.add(0, DemoNote(nextId++, draft.trim()))
                        draft = ""
                    }
                },
                enabled = step2,
                modifier = Modifier.height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(if (step2) "Save" else "Step 2")
            }
        }

        if (step4) {
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, modifier = Modifier.size(18.dp)) },
                placeholder = { Text("Search notes...", fontSize = 12.sp) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
        }

        val visibleNotes = if (step4 && search.isNotBlank()) {
            notes.filter { it.text.contains(search.trim(), ignoreCase = true) }
        } else notes

        visibleNotes.take(4).forEach { note ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surface
            ) {
                Text(
                    text = "• ${note.text}",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}

@Composable
private fun AiChatPreview(unlockedSteps: Set<Int>) {
    val extraColors = LocalAcademyColors.current
    var persona by remember { mutableStateOf("Coding Guru") }
    var input by remember { mutableStateOf("") }
    var dailyCount by remember { mutableIntStateOf(27) }
    val messages = remember {
        mutableStateListOf(
            DemoChatMsg(1, false, "Namaste! Main aapka Hinglish AI Mentor hoon. Koi bhi coding doubt poochho!")
        )
    }
    var nextId by remember { mutableIntStateOf(2) }

    val step1 = unlockedSteps.contains(1)
    val step2 = unlockedSteps.contains(2)
    val step3 = unlockedSteps.contains(3)
    val step4 = unlockedSteps.contains(4)

    if (!step1) {
        LockedPreviewBanner("Step 1 complete karo to activate AI Persona & Chat Preview!")
        return
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = persona == "Coding Guru", onClick = { persona = "Coding Guru" }, label = { Text("Coding Guru") })
            FilterChip(selected = persona == "APK Guide", onClick = { persona = "APK Guide" }, label = { Text("APK Guide") })
        }

        if (step4) {
            Text(
                text = "Daily Free Limit: $dailyCount / 30 messages (Cost Protected!)",
                style = MaterialTheme.typography.labelSmall,
                color = if (dailyCount >= 30) MaterialTheme.colorScheme.error else extraColors.ciPassGreen
            )
        }

        if (step2) {
            messages.takeLast(3).forEach { msg ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (msg.isUser) extraColors.ciPassContainer else MaterialTheme.colorScheme.surface
                    ) {
                        Text(
                            text = msg.text,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        } else {
            LockedPreviewBanner("Step 2 solve karo to display Chat Bubbles!")
        }

        if (step3) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    placeholder = { Text("Test proxy chat...", fontSize = 12.sp) },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                )
                Button(
                    onClick = {
                        val trimmed = input.trim()
                        if (trimmed.isEmpty()) return@Button
                        if (step4 && dailyCount >= 30) {
                            messages.add(DemoChatMsg(nextId++, false, "429 Limit Guard: Aaj ke 30 free messages poore ho gaye!"))
                            return@Button
                        }
                        messages.add(DemoChatMsg(nextId++, true, trimmed))
                        dailyCount++
                        val reply = if (persona == "APK Guide") {
                            "[$persona via /api/chat]: '$trimmed' ke liye pehle npm run build aur npx cap sync android chalao!"
                        } else {
                            "[$persona via /api/chat]: Badhiya sawaal! '$trimmed' ko chhote reusable React component mein tod kar banao!"
                        }
                        messages.add(DemoChatMsg(nextId++, false, reply))
                        input = ""
                    },
                    modifier = Modifier.height(50.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send preview message", modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
private fun LockedPreviewBanner(message: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Filled.Lock, contentDescription = "Locked", modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.width(8.dp))
            Text(message, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun BugHuntSimulatorSection(
    completedLabIds: Set<String>,
    onSolved: (String, Int) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val extraColors = LocalAcademyColors.current
    val challenges = ExpertBuilderData.bugHuntChallenges
    var selectedChallengeId by remember { mutableStateOf(challenges.first().id) }
    val challenge: BugHuntChallenge = challenges.find { it.id == selectedChallengeId } ?: challenges.first()

    val fixedBugLines = remember(challenge.id) {
        mutableStateListOf<Int>().apply {
            if (completedLabIds.contains(challenge.id)) {
                addAll(challenge.bugs.map { it.lineIndex })
            }
        }
    }
    var activeLineIndex by remember(challenge.id) { mutableIntStateOf(-1) }
    var tapFeedback by remember(challenge.id) { mutableStateOf<String?>(null) }

    val bugByLine = remember(challenge.id) { challenge.bugs.associateBy { it.lineIndex } }
    val activeBug = bugByLine[activeLineIndex]
    val allFixed = fixedBugLines.size == challenge.bugs.size

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(challenges, key = { it.id }) { item ->
                val done = completedLabIds.contains(item.id)
                FilterChip(
                    selected = item.id == challenge.id,
                    onClick = { selectedChallengeId = item.id },
                    label = { Text(item.title + if (done) " ✓" else "") },
                    modifier = Modifier.testTag("bughunt_chip_${item.id}")
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, if (allFixed) extraColors.ciPassGreen else extraColors.borderSubtle)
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
                        Text(challenge.title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                        Text(challenge.fileName, fontFamily = JetBrainsMonoFontFamily, fontSize = 11.5.sp, color = extraColors.yamlKey)
                    }
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = if (allFixed) extraColors.ciPassContainer else MaterialTheme.colorScheme.errorContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (allFixed) Icons.Filled.CheckCircle else Icons.Filled.BugReport,
                                contentDescription = null,
                                tint = if (allFixed) extraColors.ciPassGreen else MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = "${fixedBugLines.size}/${challenge.bugs.size} Fixed",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (allFixed) extraColors.ciPassGreen else MaterialTheme.colorScheme.error,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Text(
                    text = challenge.contextHinglish,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // Interactive Tappable Code Editor
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = extraColors.codeBackground,
                    border = BorderStroke(1.dp, extraColors.borderSubtle)
                ) {
                    Column(modifier = Modifier.padding(vertical = 8.dp)) {
                        challenge.codeLines.forEachIndexed { idx, rawLine ->
                            val bugSpec = bugByLine[idx]
                            val isFixed = fixedBugLines.contains(idx)
                            val isSelected = activeLineIndex == idx
                            val displayCode = if (bugSpec != null && isFixed) bugSpec.fixedLineCode else rawLine

                            val rowBg = when {
                                bugSpec != null && isFixed -> extraColors.ciPassContainer.copy(alpha = 0.35f)
                                isSelected && bugSpec != null -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f)
                                bugSpec != null -> MaterialTheme.colorScheme.error.copy(alpha = 0.14f)
                                else -> Color.Transparent
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(rowBg)
                                    .clickable {
                                        activeLineIndex = idx
                                        tapFeedback = if (bugSpec == null) {
                                            "Line ${idx + 1} bilkul clean hai! Red highlight wali buggy lines par tap karo."
                                        } else if (isFixed) {
                                            "Line ${idx + 1} (${bugSpec.bugTitle}) already fixed hai!"
                                        } else {
                                            "Bug mila: ${bugSpec.bugTitle} — neeche sahi fix select karo!"
                                        }
                                    }
                                    .testTag("bughunt_line_${challenge.id}_$idx")
                                    .padding(horizontal = 10.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${idx + 1}",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.sp,
                                    color = extraColors.codeLineNumber,
                                    modifier = Modifier.width(22.dp)
                                )
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .horizontalScroll(rememberScrollState())
                                ) {
                                    Text(
                                        text = displayCode,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 12.sp,
                                        color = when {
                                            bugSpec != null && isFixed -> extraColors.ciPassGreen
                                            bugSpec != null -> MaterialTheme.colorScheme.error
                                            else -> extraColors.codePrimaryText
                                        },
                                        softWrap = false
                                    )
                                }
                                if (bugSpec != null) {
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        text = if (isFixed) "FIXED" else "BUG",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isFixed) extraColors.ciPassGreen else MaterialTheme.colorScheme.error,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                tapFeedback?.let { msg ->
                    Text(
                        text = msg,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (activeBug != null && !fixedBugLines.contains(activeLineIndex)) extraColors.xpAmber
                        else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Fix Picker Panel when an unfixed buggy line is selected
                if (activeBug != null && !fixedBugLines.contains(activeBug.lineIndex)) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        border = BorderStroke(1.dp, extraColors.xpAmber.copy(alpha = 0.55f))
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Fix Line ${activeBug.lineIndex + 1}: ${activeBug.bugTitle}",
                                style = MaterialTheme.typography.titleSmall,
                                color = extraColors.xpAmber,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = activeBug.hintHinglish,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            activeBug.fixOptions.forEachIndexed { optIdx, optCode ->
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            if (optIdx == activeBug.correctFixIndex) {
                                                if (!fixedBugLines.contains(activeBug.lineIndex)) {
                                                    fixedBugLines.add(activeBug.lineIndex)
                                                }
                                                tapFeedback = activeBug.explanationHinglish
                                                if (fixedBugLines.size == challenge.bugs.size) {
                                                    onSolved(challenge.id, challenge.xpReward)
                                                    onShowMessage("All 3 Bugs Fixed! +${challenge.xpReward} XP saved offline!")
                                                } else {
                                                    onShowMessage("Bug Fixed! (${fixedBugLines.size}/${challenge.bugs.size})")
                                                }
                                            } else {
                                                tapFeedback = "Galat fix! Hint dobara padho aur safe production option chuno."
                                            }
                                        }
                                        .testTag("bughunt_fix_${challenge.id}_${activeBug.lineIndex}_$optIdx"),
                                    shape = RoundedCornerShape(10.dp),
                                    color = extraColors.codeBackground,
                                    border = BorderStroke(1.dp, extraColors.borderSubtle)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .horizontalScroll(rememberScrollState())
                                            .padding(10.dp)
                                    ) {
                                        Text(
                                            text = optCode,
                                            fontFamily = JetBrainsMonoFontFamily,
                                            fontSize = 11.5.sp,
                                            color = extraColors.codePrimaryText,
                                            softWrap = false
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (allFixed) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = extraColors.ciPassContainer
                    ) {
                        Text(
                            text = "Shabaash Debugger! Saare 3 bugs fix ho gaye aur code production-ready ho gaya (+${challenge.xpReward} XP)!",
                            style = MaterialTheme.typography.bodySmall,
                            color = extraColors.ciPassGreen,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}
