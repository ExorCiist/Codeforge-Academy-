package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AcademyModule
import com.example.data.CurriculumModules4To6
import com.example.data.Lesson
import com.example.data.ProgressRepository
import com.example.data.UserProgress
import com.example.data.VivaAndTemplatesData
import com.example.data.VivaEvaluation
import com.example.data.VivaQuestion
import com.example.data.YamlTemplate
import com.example.ui.screens.PracticeLabTool
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class AcademyTab(val route: String, val label: String) {
    HOME("home", "Home"),
    MODULES("modules", "Modules"),
    PRACTICE_LAB("practice_lab", "Practice Lab"),
    VOICE_EXAM("voice_exam", "Voice Exam")
}

data class VivaSessionState(
    val selectedModuleFilter: String = "all",
    val questions: List<VivaQuestion> = VivaAndTemplatesData.vivaQuestions,
    val currentIndex: Int = 0,
    val answerText: String = "",
    val currentEvaluation: VivaEvaluation? = null,
    val showHint: Boolean = false,
    val showSampleAnswer: Boolean = false,
    val sessionScores: List<Int> = emptyList(),
    val isSessionComplete: Boolean = false
) {
    val currentQuestion: VivaQuestion
        get() = questions[currentIndex.coerceIn(0, questions.lastIndex)]

    val averageScoreOutOfTen: Int
        get() = if (sessionScores.isEmpty()) 0 else (sessionScores.sum().toFloat() / sessionScores.size).toInt()
}

class AcademyViewModel(application: Application) : AndroidViewModel(application) {

    private val progressRepository = ProgressRepository(application.applicationContext)

    val modules: List<AcademyModule> = CurriculumModules4To6.allModules
    val allLessons: List<Lesson> = CurriculumModules4To6.allLessons
    val yamlTemplates: List<YamlTemplate> = VivaAndTemplatesData.yamlTemplates

    val userProgress: StateFlow<UserProgress> = progressRepository.userProgress.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = UserProgress()
    )

    private val _selectedTab = MutableStateFlow(AcademyTab.HOME)
    val selectedTab: StateFlow<AcademyTab> = _selectedTab.asStateFlow()

    private val _selectedModuleId = MutableStateFlow(modules.first().id)
    val selectedModuleId: StateFlow<String> = _selectedModuleId.asStateFlow()

    private val _activeLessonId = MutableStateFlow<String?>(null)
    val activeLessonId: StateFlow<String?> = _activeLessonId.asStateFlow()

    private val _practiceLabTool = MutableStateFlow(PracticeLabTool.PREDICT)
    val practiceLabTool: StateFlow<PracticeLabTool> = _practiceLabTool.asStateFlow()

    private val _vivaState = MutableStateFlow(VivaSessionState())
    val vivaState: StateFlow<VivaSessionState> = _vivaState.asStateFlow()

    fun selectTab(tab: AcademyTab) {
        _activeLessonId.value = null
        _selectedTab.value = tab
    }

    fun selectModule(moduleId: String) {
        _selectedModuleId.value = moduleId
    }

    fun openModuleLessons(moduleId: String) {
        _selectedModuleId.value = moduleId
        _activeLessonId.value = null
        _selectedTab.value = AcademyTab.MODULES
    }

    fun openPracticeLabTool(tool: PracticeLabTool) {
        _practiceLabTool.value = tool
        _activeLessonId.value = null
        _selectedTab.value = AcademyTab.PRACTICE_LAB
    }

    fun openLesson(lessonId: String) {
        val lesson = CurriculumModules4To6.findLessonById(lessonId) ?: return
        _selectedModuleId.value = lesson.moduleId
        _activeLessonId.value = lesson.id
        _selectedTab.value = AcademyTab.MODULES
    }

    fun closeLesson() {
        _activeLessonId.value = null
    }

    fun openNextUnfinishedLesson() {
        val completed = userProgress.value.completedLessonIds
        val nextLesson = allLessons.firstOrNull { !completed.contains(it.id) } ?: allLessons.first()
        openLesson(nextLesson.id)
    }

    fun completeLessonTask(lesson: Lesson) {
        viewModelScope.launch {
            progressRepository.markLessonAndTaskCompleted(lesson.id, lesson.xpReward)
        }
    }

    fun markLessonAsRead(lesson: Lesson) {
        viewModelScope.launch {
            progressRepository.markLessonReadOnly(lesson.id)
        }
    }

    fun recordPracticeLabCompletion(labId: String, xpReward: Int) {
        viewModelScope.launch {
            progressRepository.recordPracticeLabCompletion(labId, xpReward)
        }
    }

    fun markFlashcardMastered(cardId: String, xpReward: Int) {
        viewModelScope.launch {
            progressRepository.markFlashcardMastered(cardId, xpReward)
        }
    }

    fun recordFlashcardPracticeTouch() {
        viewModelScope.launch {
            progressRepository.recordFlashcardPracticeTouch()
        }
    }

    fun toggleChecklistItem(itemId: String) {
        viewModelScope.launch {
            progressRepository.toggleChecklistItem(itemId)
        }
    }

    fun resetLaunchChecklist() {
        viewModelScope.launch {
            progressRepository.resetLaunchChecklist()
        }
    }

    fun selectVivaModule(moduleFilterId: String) {
        val list = VivaAndTemplatesData.questionsForFilter(moduleFilterId)
        _vivaState.value = VivaSessionState(
            selectedModuleFilter = moduleFilterId,
            questions = list.ifEmpty { VivaAndTemplatesData.vivaQuestions }
        )
    }

    fun openModuleViva(moduleId: String) {
        selectVivaModule(moduleId)
        _activeLessonId.value = null
        _selectedTab.value = AcademyTab.VOICE_EXAM
    }

    fun updateVivaAnswerText(newText: String) {
        _vivaState.update { it.copy(answerText = newText) }
    }

    fun toggleVivaHint() {
        _vivaState.update { it.copy(showHint = !it.showHint) }
    }

    fun toggleVivaSampleAnswer() {
        _vivaState.update { it.copy(showSampleAnswer = !it.showSampleAnswer) }
    }

    fun evaluateCurrentVivaAnswer(): VivaEvaluation {
        val state = _vivaState.value
        val evaluation = VivaAndTemplatesData.evaluateVivaAnswer(
            question = state.currentQuestion,
            rawAnswer = state.answerText
        )

        val shouldRecordNewScore = state.currentEvaluation == null
        val updatedScores = if (shouldRecordNewScore) {
            state.sessionScores + evaluation.scoreOutOfTen
        } else {
            state.sessionScores.dropLast(1) + evaluation.scoreOutOfTen
        }

        _vivaState.update {
            it.copy(
                currentEvaluation = evaluation,
                sessionScores = updatedScores
            )
        }

        if (evaluation.xpEarned > 0) {
            viewModelScope.launch {
                progressRepository.recordVivaResult(
                    scoreOutOfTen = evaluation.scoreOutOfTen,
                    xpEarned = if (shouldRecordNewScore) evaluation.xpEarned else 0
                )
            }
        }
        return evaluation
    }

    fun nextVivaQuestion() {
        _vivaState.update { state ->
            if (state.currentIndex + 1 >= state.questions.size) {
                state.copy(isSessionComplete = true)
            } else {
                state.copy(
                    currentIndex = state.currentIndex + 1,
                    answerText = "",
                    currentEvaluation = null,
                    showHint = false,
                    showSampleAnswer = false
                )
            }
        }
    }

    fun restartCurrentViva() {
        selectVivaModule(_vivaState.value.selectedModuleFilter)
    }

    fun toggleDarkMode() {
        viewModelScope.launch {
            progressRepository.toggleDarkMode()
        }
    }
}
