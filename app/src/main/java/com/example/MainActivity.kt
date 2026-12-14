package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.Science
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.CurriculumModules4To6
import com.example.speech.AcademySpeechManager
import com.example.ui.components.StreakBadgePill
import com.example.ui.components.XpBadgePill
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonDetailScreen
import com.example.ui.screens.LessonsScreen
import com.example.ui.screens.PracticeLabScreen
import com.example.ui.screens.PracticeLabTool
import com.example.ui.screens.VoiceExamScreen
import com.example.ui.theme.LocalAcademyColors
import com.example.ui.theme.ZeroToGitHubAcademyTheme
import com.example.viewmodel.AcademyTab
import com.example.viewmodel.AcademyViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val viewModel: AcademyViewModel by viewModels()
    private lateinit var speechManager: AcademySpeechManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        speechManager = AcademySpeechManager(this)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb()),
            navigationBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb())
        )

        setContent {
            val progress by viewModel.userProgress.collectAsStateWithLifecycle()

            LaunchedEffect(progress.isDarkMode) {
                if (progress.isDarkMode) {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb()),
                        navigationBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb())
                    )
                } else {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.light(
                            Color.Transparent.toArgb(),
                            Color.Transparent.toArgb()
                        ),
                        navigationBarStyle = SystemBarStyle.light(
                            Color.Transparent.toArgb(),
                            Color.Transparent.toArgb()
                        )
                    )
                }
            }

            ZeroToGitHubAcademyTheme(darkTheme = progress.isDarkMode) {
                AcademyAppRoot(
                    viewModel = viewModel,
                    speechManager = speechManager
                )
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::speechManager.isInitialized) {
            speechManager.release()
        }
    }
}

private data class NavDestination(
    val tab: AcademyTab,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val academyDestinations = listOf(
    NavDestination(AcademyTab.HOME, Icons.Filled.Home, Icons.Outlined.Home),
    NavDestination(AcademyTab.MODULES, Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
    NavDestination(AcademyTab.PRACTICE_LAB, Icons.Filled.Science, Icons.Outlined.Science),
    NavDestination(AcademyTab.VOICE_EXAM, Icons.Filled.Mic, Icons.Outlined.Mic)
)

@Composable
private fun AcademyAppRoot(
    viewModel: AcademyViewModel,
    speechManager: AcademySpeechManager
) {
    val progress by viewModel.userProgress.collectAsStateWithLifecycle()
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val selectedModuleId by viewModel.selectedModuleId.collectAsStateWithLifecycle()
    val activeLessonId by viewModel.activeLessonId.collectAsStateWithLifecycle()
    val practiceLabTool by viewModel.practiceLabTool.collectAsStateWithLifecycle()
    val vivaState by viewModel.vivaState.collectAsStateWithLifecycle()

    val isSpeaking by speechManager.isSpeaking.collectAsStateWithLifecycle()
    val isListening by speechManager.isListening.collectAsStateWithLifecycle()
    val speechStatusMessage by speechManager.speechStatusMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    val extraColors = LocalAcademyColors.current

    BackHandler(enabled = activeLessonId == null && selectedTab != AcademyTab.HOME) {
        speechManager.stopSpeaking()
        speechManager.stopListening()
        viewModel.selectTab(AcademyTab.HOME)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                if (activeLessonId == null) {
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        tonalElevation = 1.dp
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().statusBarsPadding()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "CodeForge Academy",
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "Zero to APK & AI Apps",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = extraColors.ciPassGreen
                                    )
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    StreakBadgePill(streakDays = progress.activeStreakForDay())
                                    XpBadgePill(xp = progress.totalXp)
                                    FilledTonalIconButton(
                                        onClick = { viewModel.toggleDarkMode() },
                                        modifier = Modifier
                                            .size(48.dp)
                                            .testTag("theme_toggle_button")
                                    ) {
                                        Icon(
                                            imageVector = if (progress.isDarkMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                                            contentDescription = if (progress.isDarkMode) "Switch to Light Mode" else "Switch to Dark Mode"
                                        )
                                    }
                                }
                            }
                            HorizontalDivider(color = extraColors.borderSubtle, thickness = 1.dp)
                        }
                    }
                }
            },
            bottomBar = {
                if (!useNavigationRail && activeLessonId == null) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp
                    ) {
                        academyDestinations.forEach { dest ->
                            val selected = selectedTab == dest.tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    speechManager.stopSpeaking()
                                    speechManager.stopListening()
                                    viewModel.selectTab(dest.tab)
                                },
                                modifier = Modifier.testTag("nav_${dest.tab.route}"),
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.tab.label
                                    )
                                },
                                label = { Text(dest.tab.label) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = extraColors.ciPassGreen,
                                    selectedTextColor = extraColors.ciPassGreen,
                                    indicatorColor = extraColors.ciPassContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        modifier = Modifier.fillMaxHeight(),
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        Spacer(Modifier.width(4.dp))
                        academyDestinations.forEach { dest ->
                            val selected = selectedTab == dest.tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = {
                                    speechManager.stopSpeaking()
                                    speechManager.stopListening()
                                    viewModel.selectTab(dest.tab)
                                },
                                modifier = Modifier.testTag("rail_${dest.tab.route}"),
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.tab.label
                                    )
                                },
                                label = { Text(dest.tab.label) }
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    val activeLesson = activeLessonId?.let { CurriculumModules4To6.findLessonById(it) }
                    if (activeLesson != null) {
                        LessonDetailScreen(
                            lesson = activeLesson,
                            isCompleted = progress.completedLessonIds.contains(activeLesson.id),
                            isSpeaking = isSpeaking,
                            onToggleReadAloud = { script ->
                                if (isSpeaking) speechManager.stopSpeaking()
                                else speechManager.speak(script)
                            },
                            onStopReadAloud = { speechManager.stopSpeaking() },
                            onCompleteTask = { lesson ->
                                viewModel.completeLessonTask(lesson)
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar("Shabaash! +${lesson.xpReward} XP offline save ho gaya!")
                                }
                            },
                            onMarkRead = { lesson ->
                                viewModel.markLessonAsRead(lesson)
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar("Lesson complete (+25 XP)!")
                                }
                            },
                            onBack = { viewModel.closeLesson() },
                            onOpenNextLesson = { nextId -> viewModel.openLesson(nextId) }
                        )
                    } else {
                        when (selectedTab) {
                            AcademyTab.HOME -> HomeScreen(
                                modules = viewModel.modules,
                                allLessons = viewModel.allLessons,
                                progress = progress,
                                onContinueLearning = { viewModel.openNextUnfinishedLesson() },
                                onOpenModule = { moduleId -> viewModel.openModuleLessons(moduleId) },
                                onOpenPracticeLab = { tool -> viewModel.openPracticeLabTool(tool) },
                                onOpenVoiceExam = { viewModel.selectTab(AcademyTab.VOICE_EXAM) }
                            )

                            AcademyTab.MODULES -> LessonsScreen(
                                modules = viewModel.modules,
                                selectedModuleId = selectedModuleId,
                                progress = progress,
                                onSelectModule = { viewModel.selectModule(it) },
                                onOpenLesson = { viewModel.openLesson(it) },
                                onOpenModuleMiniTask = { viewModel.openPracticeLabTool(PracticeLabTool.MODULE_TASKS) },
                                onOpenModuleViva = { modId -> viewModel.openModuleViva(modId) }
                            )

                            AcademyTab.PRACTICE_LAB -> PracticeLabScreen(
                                modules = viewModel.modules,
                                yamlTemplates = viewModel.yamlTemplates,
                                progress = progress,
                                initialTool = practiceLabTool,
                                onRecordLabCompletion = { id, xp -> viewModel.recordPracticeLabCompletion(id, xp) },
                                onMarkCardMastered = { cardId, xp -> viewModel.markFlashcardMastered(cardId, xp) },
                                onCardRevisedAgain = { viewModel.recordFlashcardPracticeTouch() },
                                onToggleChecklistItem = { itemId -> viewModel.toggleChecklistItem(itemId) },
                                onResetChecklist = { viewModel.resetLaunchChecklist() },
                                onShowMessage = { msg ->
                                    coroutineScope.launch {
                                        snackbarHostState.showSnackbar(msg)
                                    }
                                }
                            )

                            AcademyTab.VOICE_EXAM -> VoiceExamScreen(
                                modules = viewModel.modules,
                                vivaState = vivaState,
                                progress = progress,
                                isSpeaking = isSpeaking,
                                isListening = isListening,
                                speechStatusMessage = speechStatusMessage,
                                onSelectVivaModule = { modId ->
                                    speechManager.clearTranscript()
                                    viewModel.selectVivaModule(modId)
                                },
                                onSpeakText = { text -> speechManager.speak(text) },
                                onStopAudio = { speechManager.stopSpeaking() },
                                onStartListening = {
                                    speechManager.startListening { spokenText ->
                                        viewModel.updateVivaAnswerText(spokenText)
                                    }
                                },
                                onStopListening = { speechManager.stopListening() },
                                onAnswerTextChange = { viewModel.updateVivaAnswerText(it) },
                                onSubmitAnswer = { viewModel.evaluateCurrentVivaAnswer() },
                                onNextQuestion = {
                                    speechManager.clearTranscript()
                                    viewModel.nextVivaQuestion()
                                },
                                onToggleHint = { viewModel.toggleVivaHint() },
                                onToggleSampleAnswer = { viewModel.toggleVivaSampleAnswer() },
                                onRestartViva = {
                                    speechManager.clearTranscript()
                                    viewModel.restartCurrentViva()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
