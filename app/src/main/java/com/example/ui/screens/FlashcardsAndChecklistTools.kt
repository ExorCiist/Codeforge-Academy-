package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ExpertBuilderData
import com.example.data.UserProgress
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAcademyColors

@Composable
fun FlashcardsDeckSection(
    progress: UserProgress,
    onMarkCardMastered: (String, Int) -> Unit,
    onCardRevisedAgain: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val extraColors = LocalAcademyColors.current
    val context = LocalContext.current
    val allCards = ExpertBuilderData.revisionFlashcards

    var onlyPending by remember { mutableStateOf(false) }
    var sessionSeed by remember { mutableIntStateOf(0) }

    val deckQueue = remember(onlyPending, sessionSeed) {
        val source = if (onlyPending) {
            allCards.filter { !progress.masteredFlashcardIds.contains(it.id) }.ifEmpty { allCards }
        } else {
            allCards
        }
        mutableStateListOf(*source.toTypedArray())
    }

    var isFlipped by remember(sessionSeed) { mutableStateOf(false) }
    var sessionReviewedCount by remember(sessionSeed) { mutableIntStateOf(0) }
    val streakDays = progress.activeStreakForDay()
    val masteredTotal = progress.masteredFlashcardIds.size
    val masteryFraction = (masteredTotal.toFloat() / allCards.size.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Daily Streak & Mastery Summary Banner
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
                            text = "5-Min Spaced Revision",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Roz 5 minute revise karo — jo card bhoolo, woh queue mein peeche aake dobara practice karwayega!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = extraColors.xpAmberContainer,
                        border = BorderStroke(1.dp, extraColors.xpAmber.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Bolt,
                                contentDescription = "Daily Streak",
                                tint = extraColors.xpAmber,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = if (streakDays > 0) "$streakDays Day Streak" else "Start Streak",
                                style = MaterialTheme.typography.labelMedium,
                                color = extraColors.xpAmber,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                LinearProgressIndicator(
                    progress = { masteryFraction },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = extraColors.ciPassGreen,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    strokeCap = StrokeCap.Round
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$masteredTotal / ${allCards.size} Cards Mastered • Queue: ${deckQueue.size} left",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = !onlyPending,
                            onClick = { onlyPending = false },
                            label = { Text("All (${allCards.size})") }
                        )
                        FilterChip(
                            selected = onlyPending,
                            onClick = { onlyPending = true },
                            label = { Text("Weak Only") }
                        )
                    }
                }
            }
        }

        val currentCard = deckQueue.firstOrNull()
        if (currentCard == null) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("flashcard_session_complete"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = extraColors.ciPassContainer),
                border = BorderStroke(1.dp, extraColors.ciPassGreen)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Session Complete",
                        tint = extraColors.ciPassGreen,
                        modifier = Modifier.size(44.dp)
                    )
                    Text(
                        text = "Shabaash! Revision Session Complete!",
                        style = MaterialTheme.typography.titleLarge,
                        color = extraColors.ciPassGreen
                    )
                    Text(
                        text = "Aapne $sessionReviewedCount cards revise kiye aur apna Daily Streak active rakha!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Button(
                        onClick = { sessionSeed++ },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("flashcard_restart_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Restart Full Deck")
                    }
                }
            }
        } else {
            val isAlreadyMastered = progress.masteredFlashcardIds.contains(currentCard.id)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isFlipped = !isFlipped }
                    .testTag("flashcard_active_card"),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isFlipped) extraColors.codeExplanationBg else MaterialTheme.colorScheme.surface
                ),
                border = BorderStroke(
                    width = 1.5.dp,
                    color = if (isFlipped) extraColors.ciPassGreen else extraColors.borderSubtle
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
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
                                text = currentCard.moduleTag,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            if (isAlreadyMastered) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = "Mastered",
                                    tint = extraColors.ciPassGreen,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Icon(
                                imageVector = Icons.Filled.Flip,
                                contentDescription = "Tap to flip card",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = if (isFlipped) "ANSWER" else "TAP TO FLIP",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isFlipped) extraColors.ciPassGreen else extraColors.xpAmber,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Text(
                        text = currentCard.frontTitle,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isFlipped) extraColors.codePrimaryText else MaterialTheme.colorScheme.onSurface
                    )

                    if (!isFlipped) {
                        Text(
                            text = currentCard.frontQuestionHinglish,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(6.dp))
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = "Pehle mann mein jawab socho, phir is card par tap karke Hinglish answer + code dekho!",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    } else {
                        Text(
                            text = currentCard.backAnswerHinglish,
                            style = MaterialTheme.typography.bodyMedium,
                            color = extraColors.codePrimaryText
                        )

                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = extraColors.codeBackground,
                            border = BorderStroke(1.dp, extraColors.borderSubtle)
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState())
                                ) {
                                    Text(
                                        text = currentCard.exampleCode,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 12.sp,
                                        lineHeight = 18.sp,
                                        color = extraColors.codePrimaryText,
                                        softWrap = false
                                    )
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    TextButton(
                                        onClick = {
                                            val cb = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                            cb.setPrimaryClip(ClipData.newPlainText(currentCard.frontTitle, currentCard.exampleCode))
                                            onShowMessage("Code snippet copy ho gaya!")
                                        }
                                    ) {
                                        Icon(Icons.Filled.ContentCopy, contentDescription = "Copy snippet", modifier = Modifier.size(15.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("Copy Snippet")
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Action Buttons (Spaced Repetition Queue Controls)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        val card = deckQueue.removeAt(0)
                        deckQueue.add(card) // Re-queue at end for Spaced Repetition!
                        isFlipped = false
                        sessionReviewedCount++
                        onCardRevisedAgain()
                        onShowMessage("Card queue mein peeche add ho gaya — thodi der baad phir poochhenge!")
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("flashcard_revise_again_btn"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Phir Se Revise")
                }

                Button(
                    onClick = {
                        val card = deckQueue.removeAt(0)
                        isFlipped = false
                        sessionReviewedCount++
                        onMarkCardMastered(card.id, card.xpReward)
                        if (!isAlreadyMastered) {
                            onShowMessage("Yaad ho gaya! +${card.xpReward} XP + Daily Streak updated!")
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("flashcard_mastered_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = extraColors.ciPassGreen,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Yaad Hai ✓", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun LaunchChecklistSection(
    completedIds: Set<String>,
    onToggleItem: (String) -> Unit,
    onResetChecklist: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val extraColors = LocalAcademyColors.current
    val items = ExpertBuilderData.launchChecklistItems
    val stages = remember { items.groupBy { it.stageNumber to it.stageTitle } }
    var expandedTipId by remember { mutableStateOf<String?>(null) }

    val doneCount = items.count { completedIds.contains(it.id) }
    val pct = ((doneCount.toFloat() / items.size.coerceAtLeast(1).toFloat()) * 100f).toInt()
    val isReady = doneCount == items.size

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("launch_checklist_summary"),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isReady) extraColors.ciPassContainer else MaterialTheme.colorScheme.surface
            ),
            border = BorderStroke(
                1.dp,
                if (isReady) extraColors.ciPassGreen else extraColors.borderSubtle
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
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        Icon(
                            imageVector = Icons.Filled.RocketLaunch,
                            contentDescription = "Launch Readiness",
                            tint = extraColors.ciPassGreen,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(
                                text = if (isReady) "100% Play Store Ready!" else "App Launch Checklist",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "$doneCount / ${items.size} steps complete ($pct%) • Offline saved",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    if (doneCount > 0) {
                        TextButton(
                            onClick = {
                                onResetChecklist()
                                onShowMessage("Checklist reset ho gayi — naye app launch ke liye ready!")
                            }
                        ) {
                            Text("Reset")
                        }
                    }
                }

                LinearProgressIndicator(
                    progress = { (doneCount.toFloat() / items.size.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = extraColors.ciPassGreen,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    strokeCap = StrokeCap.Round
                )
            }
        }

        stages.forEach { (stagePair, stageItems) ->
            val stageDone = stageItems.count { completedIds.contains(it.id) }
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, extraColors.borderSubtle)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stagePair.second,
                            style = MaterialTheme.typography.titleSmall,
                            color = extraColors.xpAmber,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "$stageDone/${stageItems.size}",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (stageDone == stageItems.size) extraColors.ciPassGreen else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    stageItems.forEach { item ->
                        val checked = completedIds.contains(item.id)
                        val isTipOpen = expandedTipId == item.id
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = if (checked) extraColors.ciPassContainer.copy(alpha = 0.65f) else MaterialTheme.colorScheme.surfaceVariant,
                            border = BorderStroke(
                                1.dp,
                                if (checked) extraColors.ciPassGreen.copy(alpha = 0.5f) else extraColors.borderSubtle
                            )
                        ) {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onToggleItem(item.id) }
                                        .testTag("checklist_item_${item.id}")
                                        .padding(horizontal = 12.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (checked) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                                        contentDescription = if (checked) "Checked" else "Unchecked",
                                        tint = if (checked) extraColors.ciPassGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Spacer(Modifier.width(10.dp))
                                    Text(
                                        text = item.title,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = if (checked) FontWeight.SemiBold else FontWeight.Normal,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Icon(
                                        imageVector = if (isTipOpen) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                        contentDescription = "Toggle Hinglish tip",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clickable {
                                                expandedTipId = if (isTipOpen) null else item.id
                                            }
                                            .padding(4.dp)
                                    )
                                }
                                AnimatedVisibility(visible = isTipOpen) {
                                    Text(
                                        text = "Tip: ${item.hinglishTip}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(start = 44.dp, end = 12.dp, bottom = 12.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
