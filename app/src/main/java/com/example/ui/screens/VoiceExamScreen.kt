package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.R
import com.example.data.AcademyModule
import com.example.data.UserProgress
import com.example.data.VivaAndTemplatesData
import com.example.data.VivaEvaluation
import com.example.ui.theme.LocalAcademyColors
import com.example.viewmodel.VivaSessionState

@Composable
fun VoiceExamScreen(
    modules: List<AcademyModule>,
    vivaState: VivaSessionState,
    progress: UserProgress,
    isSpeaking: Boolean,
    isListening: Boolean,
    speechStatusMessage: String?,
    onSelectVivaModule: (String) -> Unit,
    onSpeakText: (String) -> Unit,
    onStopAudio: () -> Unit,
    onStartListening: () -> Unit,
    onStopListening: () -> Unit,
    onAnswerTextChange: (String) -> Unit,
    onSubmitAnswer: () -> VivaEvaluation,
    onNextQuestion: () -> Unit,
    onToggleHint: () -> Unit,
    onToggleSampleAnswer: () -> Unit,
    onRestartViva: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val extraColors = LocalAcademyColors.current
    var permissionDeniedNote by remember { mutableStateOf(false) }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            permissionDeniedNote = false
            onStartListening()
        } else {
            permissionDeniedNote = true
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            onStopAudio()
            onStopListening()
        }
    }

    val pulseTransition = rememberInfiniteTransition(label = "micPulse")
    val pulseScale by pulseTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.14f,
        animationSpec = infiniteRepeatable(
            animation = tween(650),
            repeatMode = RepeatMode.Reverse
        ),
        label = "micScale"
    )

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Studio Viva Header Banner
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, extraColors.borderSubtle)
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_viva_stage_1797190584293),
                            contentDescription = "Voice Exam Viva microphone studio",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(112.dp)
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(112.dp)
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color(0x550D1117), Color(0xEC0D1117))
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Voice Exam (Viva Mode)",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = Color(0xFFF0F6FC)
                                )
                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = Color(0xFF332308)
                                ) {
                                    Text(
                                        text = "Best: ${progress.bestVivaScoreOutOfTen}/10",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFF59E0B),
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Text(
                                text = "Har Module ya Final Exam chuno — sawal suno aur Mic par Hinglish mein jawab do!",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFC9D1D9)
                            )
                        }
                    }
                }
            }

            // Per-Module & Final Exam Selector Chips
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        val isAll = vivaState.selectedModuleFilter == "all"
                        FilterChip(
                            selected = isAll,
                            onClick = { onSelectVivaModule("all") },
                            label = { Text("Final Exam (All ${VivaAndTemplatesData.vivaQuestions.size})") },
                            modifier = Modifier.testTag("viva_filter_all"),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = extraColors.ciPassContainer,
                                selectedLabelColor = extraColors.ciPassGreen
                            )
                        )
                    }
                    items(modules, key = { it.id }) { mod ->
                        val isSel = vivaState.selectedModuleFilter == mod.id
                        FilterChip(
                            selected = isSel,
                            onClick = { onSelectVivaModule(mod.id) },
                            label = { Text("Mod ${mod.number}: ${mod.badgeLabel}") },
                            modifier = Modifier.testTag("viva_filter_${mod.id}"),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = extraColors.ciPassContainer,
                                selectedLabelColor = extraColors.ciPassGreen
                            )
                        )
                    }
                }
            }

            if (vivaState.isSessionComplete) {
                item {
                    Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                        VivaSessionSummaryCard(
                            averageScore = vivaState.averageScoreOutOfTen,
                            totalQuestions = vivaState.questions.size,
                            onRestart = onRestartViva
                        )
                    }
                }
            } else {
                val question = vivaState.currentQuestion
                val stepProgress = (vivaState.currentIndex + 1).toFloat() / vivaState.questions.size.toFloat()

                // Question Card
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .testTag("viva_question_card"),
                        shape = RoundedCornerShape(20.dp),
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
                                Text(
                                    text = "Q${vivaState.currentIndex + 1}/${vivaState.questions.size} • ${question.moduleTag}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = extraColors.xpAmber,
                                    modifier = Modifier.weight(1f)
                                )
                                FilledTonalButton(
                                    onClick = {
                                        if (isSpeaking) onStopAudio()
                                        else onSpeakText(question.spokenPrompt)
                                    },
                                    modifier = Modifier.testTag("viva_speak_question_button"),
                                    shape = RoundedCornerShape(12.dp),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Icon(
                                        imageVector = if (isSpeaking) Icons.Filled.Stop else Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Listen to question",
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (isSpeaking) "Stop" else "Ask Aloud")
                                }
                            }

                            LinearProgressIndicator(
                                progress = { stepProgress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(5.dp)
                                    .clip(RoundedCornerShape(999.dp)),
                                color = extraColors.ciPassGreen,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                strokeCap = StrokeCap.Round
                            )

                            Text(
                                text = question.questionHinglish,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                TextButton(
                                    onClick = onToggleHint,
                                    modifier = Modifier.testTag("viva_hint_button")
                                ) {
                                    Icon(Icons.Filled.HelpOutline, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (vivaState.showHint) "Hide Hint" else "Hint")
                                }
                                TextButton(
                                    onClick = onToggleSampleAnswer,
                                    modifier = Modifier.testTag("viva_sample_button")
                                ) {
                                    Icon(Icons.Filled.Visibility, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (vivaState.showSampleAnswer) "Hide Sample" else "Sample Answer")
                                }
                            }

                            AnimatedVisibility(visible = vivaState.showHint) {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    color = extraColors.xpAmberContainer.copy(alpha = 0.7f)
                                ) {
                                    Text(
                                        text = "Hint: ${question.hintHinglish}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = extraColors.xpAmber,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }

                            AnimatedVisibility(visible = vivaState.showSampleAnswer) {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant
                                ) {
                                    Text(
                                        text = "Sample Answer: ${question.sampleIdealAnswer}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Mic + Live Transcript + Text Fallback Card
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(
                            1.dp,
                            if (isListening) extraColors.ciPassGreen else extraColors.borderSubtle
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.size(92.dp)
                            ) {
                                if (isListening) {
                                    Box(
                                        modifier = Modifier
                                            .size(86.dp)
                                            .scale(pulseScale)
                                            .clip(CircleShape)
                                            .background(extraColors.ciPassGreen.copy(alpha = 0.22f))
                                    )
                                }
                                Button(
                                    onClick = {
                                        if (isListening) {
                                            onStopListening()
                                        } else {
                                            val hasPerm = ContextCompat.checkSelfPermission(
                                                context,
                                                Manifest.permission.RECORD_AUDIO
                                            ) == PackageManager.PERMISSION_GRANTED
                                            if (hasPerm) {
                                                onStartListening()
                                            } else {
                                                micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                            }
                                        }
                                    },
                                    modifier = Modifier
                                        .size(74.dp)
                                        .testTag("viva_mic_button"),
                                    shape = CircleShape,
                                    contentPadding = PaddingValues(0.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isListening) MaterialTheme.colorScheme.error else extraColors.ciPassGreen,
                                        contentColor = if (isListening) Color.White else MaterialTheme.colorScheme.onPrimary
                                    )
                                ) {
                                    Icon(
                                        imageVector = if (isListening) Icons.Filled.Stop else Icons.Filled.Mic,
                                        contentDescription = if (isListening) "Stop Mic" else "Tap Mic to speak",
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                            }

                            Text(
                                text = when {
                                    isListening -> "Sun raha hoon... Hinglish ya English mein bolo!"
                                    permissionDeniedNote -> "Mic permission deny hui — neeche Text Box mein apna jawab type karo!"
                                    speechStatusMessage != null -> speechStatusMessage
                                    else -> "Tap Mic button to speak your answer aloud"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isListening) extraColors.ciPassGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )

                            OutlinedTextField(
                                value = vivaState.answerText,
                                onValueChange = onAnswerTextChange,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("viva_answer_input"),
                                label = { Text("Live Transcript / Text Input Fallback") },
                                placeholder = { Text("Mic nahi chal raha? Yahan apna Hinglish jawab likho...") },
                                minLines = 3,
                                maxLines = 5,
                                shape = RoundedCornerShape(14.dp)
                            )

                            Button(
                                onClick = {
                                    onStopListening()
                                    val eval = onSubmitAnswer()
                                    onSpeakText(eval.feedbackHinglish)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("viva_submit_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = extraColors.ciPassGreen,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                )
                            ) {
                                Text("Evaluate Answer", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // Evaluation Feedback Card
                vivaState.currentEvaluation?.let { evaluation ->
                    item {
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            VivaEvaluationCard(
                                evaluation = evaluation,
                                isLastQuestion = vivaState.currentIndex + 1 >= vivaState.questions.size,
                                onReplayFeedback = { onSpeakText(evaluation.feedbackHinglish) },
                                onNextQuestion = {
                                    onStopAudio()
                                    onNextQuestion()
                                }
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
private fun VivaEvaluationCard(
    evaluation: VivaEvaluation,
    isLastQuestion: Boolean,
    onReplayFeedback: () -> Unit,
    onNextQuestion: () -> Unit
) {
    val extraColors = LocalAcademyColors.current
    val scoreColor = when {
        evaluation.scoreOutOfTen >= 8 -> extraColors.ciPassGreen
        evaluation.scoreOutOfTen >= 5 -> extraColors.xpAmber
        else -> MaterialTheme.colorScheme.error
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("viva_evaluation_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.5.dp, scoreColor.copy(alpha = 0.7f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "VIVA SCORE",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "${evaluation.scoreOutOfTen} / 10",
                        style = MaterialTheme.typography.displaySmall,
                        color = scoreColor
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    if (evaluation.xpEarned > 0) {
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = extraColors.xpAmberContainer
                        ) {
                            Text(
                                text = "+${evaluation.xpEarned} XP",
                                style = MaterialTheme.typography.labelMedium,
                                color = extraColors.xpAmber,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                    OutlinedButton(
                        onClick = onReplayFeedback,
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Replay feedback", modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Listen")
                    }
                }
            }

            Text(
                text = evaluation.feedbackHinglish,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (evaluation.matchedConcepts.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Matched Concepts:",
                        style = MaterialTheme.typography.labelMedium,
                        color = extraColors.ciPassGreen
                    )
                    evaluation.matchedConcepts.forEach { concept ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = extraColors.ciPassGreen, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(concept, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }
            }

            if (evaluation.missedConcepts.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Also Mention Next Time:",
                        style = MaterialTheme.typography.labelMedium,
                        color = extraColors.xpAmber
                    )
                    evaluation.missedConcepts.forEach { concept ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.RadioButtonUnchecked, contentDescription = null, tint = extraColors.xpAmber, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(concept, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            Button(
                onClick = onNextQuestion,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("viva_next_question_button"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(if (isLastQuestion) "Finish Viva" else "Next Question")
                Spacer(Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun VivaSessionSummaryCard(
    averageScore: Int,
    totalQuestions: Int,
    onRestart: () -> Unit
) {
    val extraColors = LocalAcademyColors.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("viva_summary_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, extraColors.ciPassGreen)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(extraColors.xpAmberContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.EmojiEvents,
                    contentDescription = "Viva Complete Trophy",
                    tint = extraColors.xpAmber,
                    modifier = Modifier.size(34.dp)
                )
            }
            Text(
                text = "Viva Complete! Shabaash!",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Average Score: $averageScore / 10 ($totalQuestions questions)",
                style = MaterialTheme.typography.titleMedium,
                color = extraColors.ciPassGreen,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Aapka score offline save ho gaya hai! Ab koi doosra module select karo ya Practice Lab mein coding test karo.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Button(
                onClick = onRestart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("viva_restart_button"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Filled.Refresh, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Retake Viva")
            }
        }
    }
}
