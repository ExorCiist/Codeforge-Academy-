package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CodeLine
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalAcademyColors

@Composable
fun InteractiveCodeExplainerCard(
    fileName: String,
    lines: List<CodeLine>,
    modifier: Modifier = Modifier,
    initialSelectedIndex: Int = 0
) {
    val extraColors = LocalAcademyColors.current
    var selectedIndex by remember(fileName, lines) {
        mutableIntStateOf(initialSelectedIndex.coerceIn(0, (lines.size - 1).coerceAtLeast(0)))
    }
    val selectedLine = lines.getOrNull(selectedIndex)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("code_explainer_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = extraColors.codeBackground),
        border = BorderStroke(1.dp, extraColors.borderSubtle)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Adaptive Light/Dark Code Header Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(extraColors.codeHeaderBackground)
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(Color(0xFFEF4444)))
                    Spacer(Modifier.width(6.dp))
                    Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(Color(0xFFF59E0B)))
                    Spacer(Modifier.width(6.dp))
                    Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(Color(0xFF22C55E)))
                    Spacer(Modifier.width(10.dp))
                    Icon(
                        imageVector = Icons.Filled.Code,
                        contentDescription = null,
                        tint = extraColors.yamlKey,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = fileName,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = extraColors.codePrimaryText,
                            fontSize = 12.sp
                        )
                    )
                }

                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = extraColors.ciPassContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.TouchApp,
                            contentDescription = null,
                            tint = extraColors.ciPassGreen,
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = "Tap any line",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = extraColors.ciPassGreen,
                                fontSize = 10.sp
                            )
                        )
                    }
                }
            }

            HorizontalDivider(color = extraColors.borderSubtle, thickness = 1.dp)

            val codeScrollState = rememberScrollState()
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                lines.forEachIndexed { index, codeLine ->
                    val isSelected = index == selectedIndex
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                if (isSelected) extraColors.codeSelectedLine else Color.Transparent
                            )
                            .clickable { selectedIndex = index }
                            .testTag("code_line_${codeLine.lineNumber}")
                            .padding(horizontal = 12.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = codeLine.lineNumber.toString().padStart(2, ' '),
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 12.sp,
                            color = if (isSelected) extraColors.ciPassGreen else extraColors.codeLineNumber,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            modifier = Modifier.width(26.dp)
                        )
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .horizontalScroll(codeScrollState)
                        ) {
                            Text(
                                text = formatCodeLineAnnotated(
                                    raw = codeLine.code,
                                    defaultText = extraColors.codePrimaryText,
                                    keyColor = extraColors.yamlKey,
                                    valueColor = extraColors.yamlValue,
                                    commentColor = extraColors.yamlComment,
                                    keywordColor = extraColors.yamlKeyword
                                ),
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 12.5.sp,
                                lineHeight = 18.sp,
                                softWrap = false
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(
                visible = selectedLine != null,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                if (selectedLine != null) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(extraColors.codeExplanationBg)
                            .padding(14.dp)
                            .testTag("code_line_explanation")
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = extraColors.ciPassGreen,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = "Line ${selectedLine.lineNumber} Explanation (Hinglish):",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = extraColors.ciPassGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = selectedLine.explanationHinglish,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = extraColors.codePrimaryText,
                                lineHeight = 21.sp
                            )
                        )
                    }
                }
            }
        }
    }
}

private fun formatCodeLineAnnotated(
    raw: String,
    defaultText: Color,
    keyColor: Color,
    valueColor: Color,
    commentColor: Color,
    keywordColor: Color
) = buildAnnotatedString {
    val trimmed = raw.trimStart()
    when {
        trimmed.startsWith("#") || trimmed.startsWith("//") -> {
            withStyle(SpanStyle(color = commentColor)) {
                append(raw)
            }
        }
        raw.contains(":") && !trimmed.startsWith("http") -> {
            val colonIndex = raw.indexOf(":")
            val beforeColon = raw.substring(0, colonIndex + 1)
            val afterColon = raw.substring(colonIndex + 1)
            withStyle(SpanStyle(color = keyColor, fontWeight = FontWeight.Medium)) {
                append(beforeColon)
            }
            withStyle(SpanStyle(color = valueColor)) {
                append(afterColon)
            }
        }
        trimmed.startsWith("npm ") || trimmed.startsWith("npx ") ||
            trimmed.startsWith("git ") || trimmed.startsWith("./gradlew") ||
            trimmed.startsWith("chmod ") || trimmed.startsWith("cd ") ||
            trimmed.startsWith("let ") || trimmed.startsWith("const ") ||
            trimmed.startsWith("async ") || trimmed.startsWith("if ") -> {
            withStyle(SpanStyle(color = keywordColor, fontWeight = FontWeight.Medium)) {
                append(raw)
            }
        }
        else -> {
            withStyle(SpanStyle(color = defaultText)) {
                append(raw)
            }
        }
    }
}
