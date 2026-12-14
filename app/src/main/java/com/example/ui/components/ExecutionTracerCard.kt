package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ExecutionTrace
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAcademyColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExecutionTracerCard(
    trace: ExecutionTrace,
    modifier: Modifier = Modifier,
    onCompletedAllSteps: (() -> Unit)? = null
) {
    val extraColors = LocalAcademyColors.current
    var stepIndex by remember(trace.title) { mutableIntStateOf(0) }
    val currentStep = trace.steps[stepIndex.coerceIn(0, trace.steps.lastIndex)]
    val isLastStep = stepIndex >= trace.steps.lastIndex

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("execution_tracer_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = extraColors.codeBackground),
        border = BorderStroke(1.dp, extraColors.borderSubtle)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(extraColors.codeHeaderBackground)
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(
                        imageVector = Icons.Filled.PlayCircle,
                        contentDescription = null,
                        tint = extraColors.ciPassGreen,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = trace.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = extraColors.codePrimaryText
                    )
                }
                Text(
                    text = "Step ${stepIndex + 1}/${trace.steps.size}",
                    style = MaterialTheme.typography.labelSmall,
                    color = extraColors.xpAmber,
                    fontWeight = FontWeight.Bold
                )
            }

            HorizontalDivider(color = extraColors.borderSubtle)

            // Code lines with active execution highlight
            val codeScroll = rememberScrollState()
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                trace.codeLines.forEachIndexed { idx, line ->
                    val isActive = idx == currentStep.activeLineIndex
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (isActive) extraColors.codeSelectedLine else Color.Transparent)
                            .padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isActive) "▶" else "${idx + 1}",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 12.sp,
                            color = if (isActive) extraColors.ciPassGreen else extraColors.codeLineNumber,
                            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
                            modifier = Modifier.width(24.dp)
                        )
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .horizontalScroll(codeScroll)
                        ) {
                            Text(
                                text = line,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 12.5.sp,
                                color = if (isActive) extraColors.ciPassGreen else extraColors.codePrimaryText,
                                fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Normal,
                                softWrap = false
                            )
                        }
                    }
                }
            }

            HorizontalDivider(color = extraColors.borderSubtle)

            // Live Variable & State Watch Panel
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(extraColors.codeExplanationBg)
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Memory,
                        contentDescription = null,
                        tint = extraColors.xpAmber,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Live Memory / State:",
                        style = MaterialTheme.typography.labelMedium,
                        color = extraColors.xpAmber,
                        fontWeight = FontWeight.Bold
                    )
                }

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    currentStep.variables.forEach { (k, v) ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, extraColors.borderSubtle)
                        ) {
                            Text(
                                text = "$k = $v",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 12.sp,
                                color = extraColors.yamlKey,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }

                if (currentStep.consoleOutput.isNotBlank()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        color = extraColors.codeBackground,
                        border = BorderStroke(1.dp, extraColors.ciPassGreen.copy(alpha = 0.4f))
                    ) {
                        Text(
                            text = "Output:\n${currentStep.consoleOutput}",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 12.sp,
                            color = extraColors.ciPassGreen,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }

                Text(
                    text = currentStep.hinglishNote,
                    style = MaterialTheme.typography.bodyMedium,
                    color = extraColors.codePrimaryText
                )

                // Controls: Reset & Next Line ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { stepIndex = 0 },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("tracer_reset_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.Replay, contentDescription = "Reset tracer", modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Reset")
                    }

                    Button(
                        onClick = {
                            if (!isLastStep) {
                                stepIndex += 1
                                if (stepIndex == trace.steps.lastIndex) {
                                    onCompletedAllSteps?.invoke()
                                }
                            } else {
                                stepIndex = 0
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("tracer_next_line_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = extraColors.ciPassGreen,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    ) {
                        Text(
                            text = if (isLastStep) "Restart Trace" else "Next Line",
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.width(6.dp))
                        Icon(
                            imageVector = if (isLastStep) Icons.Filled.Replay else Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}
