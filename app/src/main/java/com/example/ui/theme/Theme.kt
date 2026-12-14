package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class AcademyExtraColors(
    val codeBackground: Color,
    val codeHeaderBackground: Color,
    val codePrimaryText: Color,
    val codeSelectedLine: Color,
    val codeExplanationBg: Color,
    val codeLineNumber: Color,
    val yamlKey: Color,
    val yamlValue: Color,
    val yamlComment: Color,
    val yamlKeyword: Color,
    val xpAmber: Color,
    val xpAmberContainer: Color,
    val ciPassGreen: Color,
    val ciPassContainer: Color,
    val borderSubtle: Color
)

val LocalAcademyColors = staticCompositionLocalOf {
    AcademyExtraColors(
        codeBackground = CodeBgDark,
        codeHeaderBackground = CodeHeaderDark,
        codePrimaryText = CodeTextDark,
        codeSelectedLine = CodeSelectedLineBgDark,
        codeExplanationBg = CodeExplanationBgDark,
        codeLineNumber = CodeLineNumberDark,
        yamlKey = YamlKeyDark,
        yamlValue = YamlValueDark,
        yamlComment = YamlCommentDark,
        yamlKeyword = YamlKeywordDark,
        xpAmber = SaffronAmber,
        xpAmberContainer = SaffronAmberContainer,
        ciPassGreen = DevMint,
        ciPassContainer = DevMintContainer,
        borderSubtle = SubtleBorder
    )
}

private val AcademyDarkColorScheme = darkColorScheme(
    primary = DevMint,
    onPrimary = OnDevMint,
    primaryContainer = DevMintContainer,
    onPrimaryContainer = DevMint,
    secondary = SaffronAmber,
    onSecondary = OnSaffronAmber,
    secondaryContainer = SaffronAmberContainer,
    onSecondaryContainer = SaffronAmber,
    tertiary = ActionCyan,
    onTertiary = OnActionCyan,
    tertiaryContainer = ActionCyanContainer,
    onTertiaryContainer = ActionCyan,
    background = ObsidianCanvas,
    onBackground = CrispWhite,
    surface = TerminalSurface,
    onSurface = CrispWhite,
    surfaceVariant = ElevatedCard,
    onSurfaceVariant = MutedText,
    outline = SubtleBorder,
    outlineVariant = Color(0xFF21262D),
    error = BuildFailCoral,
    onError = Color(0xFF330605),
    errorContainer = BuildFailContainer,
    onErrorContainer = BuildFailCoral
)

private val AcademyLightColorScheme = lightColorScheme(
    primary = LightDevMint,
    onPrimary = Color.White,
    primaryContainer = LightDevMintContainer,
    onPrimaryContainer = LightDevMint,
    secondary = LightAmber,
    onSecondary = Color.White,
    secondaryContainer = LightAmberContainer,
    onSecondaryContainer = LightAmber,
    tertiary = LightCyan,
    onTertiary = Color.White,
    tertiaryContainer = LightCyanContainer,
    onTertiaryContainer = LightCyan,
    background = LightCanvas,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightMuted,
    outline = LightBorder,
    outlineVariant = Color(0xFFE2E8F0),
    error = Color(0xFFDC2626),
    onError = Color.White,
    errorContainer = Color(0xFFFEE2E2),
    onErrorContainer = Color(0xFFB91C1C)
)

@Composable
fun ZeroToGitHubAcademyTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) AcademyDarkColorScheme else AcademyLightColorScheme
    val extraColors = if (darkTheme) {
        AcademyExtraColors(
            codeBackground = CodeBgDark,
            codeHeaderBackground = CodeHeaderDark,
            codePrimaryText = CodeTextDark,
            codeSelectedLine = CodeSelectedLineBgDark,
            codeExplanationBg = CodeExplanationBgDark,
            codeLineNumber = CodeLineNumberDark,
            yamlKey = YamlKeyDark,
            yamlValue = YamlValueDark,
            yamlComment = YamlCommentDark,
            yamlKeyword = YamlKeywordDark,
            xpAmber = SaffronAmber,
            xpAmberContainer = SaffronAmberContainer,
            ciPassGreen = DevMint,
            ciPassContainer = DevMintContainer,
            borderSubtle = SubtleBorder
        )
    } else {
        AcademyExtraColors(
            codeBackground = CodeBgLight,
            codeHeaderBackground = CodeHeaderLight,
            codePrimaryText = CodeTextLight,
            codeSelectedLine = CodeSelectedLineBgLight,
            codeExplanationBg = CodeExplanationBgLight,
            codeLineNumber = CodeLineNumberLight,
            yamlKey = YamlKeyLight,
            yamlValue = YamlValueLight,
            yamlComment = YamlCommentLight,
            yamlKeyword = YamlKeywordLight,
            xpAmber = LightAmber,
            xpAmberContainer = LightAmberContainer,
            ciPassGreen = LightDevMint,
            ciPassContainer = LightDevMintContainer,
            borderSubtle = LightBorder
        )
    }

    CompositionLocalProvider(LocalAcademyColors provides extraColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
