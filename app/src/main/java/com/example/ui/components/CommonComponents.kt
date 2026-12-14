package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Source
import androidx.compose.material.icons.filled.StopCircle
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.theme.LocalAcademyColors

fun moduleIconForKey(key: String): ImageVector = when (key) {
    "rocket" -> Icons.Filled.RocketLaunch
    "code" -> Icons.Filled.Code
    "branch" -> Icons.Filled.Source
    "bolt" -> Icons.Filled.Bolt
    "android" -> Icons.Filled.Android
    "ai" -> Icons.Filled.AutoAwesome
    "release" -> Icons.Filled.VerifiedUser
    "power" -> Icons.Filled.Security
    else -> Icons.Filled.Code
}

@Composable
fun XpBadgePill(
    xp: Int,
    modifier: Modifier = Modifier
) {
    val extraColors = LocalAcademyColors.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(999.dp),
        color = extraColors.xpAmberContainer,
        border = BorderStroke(1.dp, extraColors.xpAmber.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Rounded.WorkspacePremium,
                contentDescription = "XP points",
                tint = extraColors.xpAmber,
                modifier = Modifier.size(15.dp)
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = "$xp XP",
                style = MaterialTheme.typography.labelMedium.copy(
                    color = extraColors.xpAmber,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}

@Composable
fun StreakBadgePill(
    streakDays: Int,
    modifier: Modifier = Modifier
) {
    val extraColors = LocalAcademyColors.current
    val isActive = streakDays > 0
    val accent = if (isActive) extraColors.xpAmber else MaterialTheme.colorScheme.onSurfaceVariant
    val bg = if (isActive) extraColors.xpAmberContainer else MaterialTheme.colorScheme.surfaceVariant
    Surface(
        modifier = modifier.testTag("daily_streak_pill"),
        shape = RoundedCornerShape(999.dp),
        color = bg,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.Bolt,
                contentDescription = "Daily study streak",
                tint = accent,
                modifier = Modifier.size(15.dp)
            )
            Spacer(Modifier.width(3.dp))
            Text(
                text = if (isActive) "${streakDays}d" else "0d",
                style = MaterialTheme.typography.labelMedium.copy(
                    color = accent,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}

@Composable
fun SunoReadAloudButton(
    isSpeaking: Boolean,
    onToggleSpeak: () -> Unit,
    modifier: Modifier = Modifier,
    idleLabel: String = "Read Aloud"
) {
    val extraColors = LocalAcademyColors.current
    FilledTonalButton(
        onClick = onToggleSpeak,
        modifier = modifier.testTag("suno_read_aloud_button"),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = if (isSpeaking) MaterialTheme.colorScheme.errorContainer else extraColors.ciPassContainer,
            contentColor = if (isSpeaking) MaterialTheme.colorScheme.error else extraColors.ciPassGreen
        )
    ) {
        Icon(
            imageVector = if (isSpeaking) Icons.Filled.StopCircle else Icons.AutoMirrored.Filled.VolumeUp,
            contentDescription = if (isSpeaking) "Stop Read Aloud" else "Listen to Lesson",
            modifier = Modifier.size(18.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = if (isSpeaking) "Stop" else idleLabel,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
fun IndianAnalogyCard(
    title: String,
    body: String,
    modifier: Modifier = Modifier
) {
    val extraColors = LocalAcademyColors.current
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = extraColors.xpAmberContainer.copy(alpha = 0.65f)),
        border = BorderStroke(1.dp, extraColors.xpAmber.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(extraColors.xpAmber.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Lightbulb,
                    contentDescription = "Real life example",
                    tint = extraColors.xpAmber,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "REAL-LIFE ANALOGY: $title",
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = extraColors.xpAmber,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
            }
        }
    }
}

@Composable
fun SectionHeaderRow(
    title: String,
    subtitle: String? = null,
    trailing: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            if (subtitle != null) {
                Spacer(Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        if (trailing != null) {
            Spacer(Modifier.width(8.dp))
            trailing()
        }
    }
}
