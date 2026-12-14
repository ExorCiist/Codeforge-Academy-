package com.example.data

data class AcademyModule(
    val id: String,
    val number: Int,
    val title: String,
    val hinglishSubtitle: String,
    val iconKey: String,
    val badgeLabel: String,
    val lessons: List<Lesson>,
    val moduleMiniTask: ModuleCapstoneTask
)

data class Lesson(
    val id: String,
    val moduleId: String,
    val lessonNumber: Int,
    val title: String,
    val durationMinutes: Int,
    val xpReward: Int = 50,
    val summaryHinglish: String,
    val indianAnalogyTitle: String,
    val indianAnalogyBody: String,
    val keyPoints: List<String>,
    val glossaryTerms: List<GlossaryTerm>,
    val codeFileName: String,
    val codeLines: List<CodeLine>,
    val executionTrace: ExecutionTrace? = null,
    val miniTask: MiniTask,
    val readAloudScript: String
)

data class CodeLine(
    val lineNumber: Int,
    val code: String,
    val explanationHinglish: String
)

data class ExecutionTrace(
    val title: String,
    val codeLines: List<String>,
    val steps: List<TraceStep>
)

data class TraceStep(
    val activeLineIndex: Int,
    val variables: Map<String, String>,
    val consoleOutput: String,
    val hinglishNote: String
)

data class GlossaryTerm(
    val term: String,
    val simpleHinglish: String
)

data class MiniTask(
    val title: String,
    val promptHinglish: String,
    val brokenOrBlankSnippet: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val successFeedbackHinglish: String,
    val wrongFeedbackHinglish: String
)

data class ModuleCapstoneTask(
    val id: String,
    val moduleId: String,
    val title: String,
    val taskBriefHinglish: String,
    val starterCode: String,
    val language: String, // "js", "yaml", "json"
    val requiredTokens: List<String>,
    val hintHinglish: String,
    val solutionCode: String,
    val xpReward: Int = 80
)

data class PredictChallenge(
    val id: String,
    val category: String, // "JavaScript" or "GitHub YAML"
    val title: String,
    val codeSnippet: String,
    val questionHinglish: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val actualOutput: String,
    val explanationHinglish: String,
    val xpReward: Int = 35
)

data class PlaygroundStarter(
    val id: String,
    val title: String,
    val mode: String, // "js", "html", "yaml", "json"
    val descriptionHinglish: String,
    val starterCode: String
)

data class PlaygroundRunResult(
    val isSuccess: Boolean,
    val title: String,
    val outputLines: List<String>,
    val hinglishFeedback: String
)

data class ErrorLogChallenge(
    val id: String,
    val title: String,
    val contextHinglish: String,
    val logLines: List<String>,
    val errorLineIndex: Int,
    val reasonOptions: List<String>,
    val correctReasonIndex: Int,
    val fixExplanationHinglish: String,
    val xpReward: Int = 40
)

data class IndentationLine(
    val text: String,
    val initialSpaces: Int,
    val expectedSpaces: Int
)

data class IndentationExercise(
    val id: String,
    val title: String,
    val instructionHinglish: String,
    val lines: List<IndentationLine>,
    val explanationHinglish: String,
    val xpReward: Int = 40
)

data class SequenceExercise(
    val id: String,
    val title: String,
    val instructionHinglish: String,
    val initialSteps: List<String>,
    val correctOrder: List<String>,
    val explanationHinglish: String,
    val xpReward: Int = 40
)

data class ConceptGroup(
    val conceptLabelHinglish: String,
    val keywords: List<String>
)

data class VivaQuestion(
    val id: String,
    val moduleId: String,
    val moduleTag: String,
    val questionHinglish: String,
    val spokenPrompt: String,
    val hintHinglish: String,
    val sampleIdealAnswer: String,
    val conceptGroups: List<ConceptGroup>
)

data class VivaEvaluation(
    val scoreOutOfTen: Int,
    val matchedConcepts: List<String>,
    val missedConcepts: List<String>,
    val feedbackHinglish: String,
    val xpEarned: Int
)

data class YamlTemplate(
    val id: String,
    val title: String,
    val filePath: String,
    val category: String,
    val descriptionHinglish: String,
    val rawCopyableCode: String,
    val lines: List<CodeLine>
)

data class RevisionFlashcard(
    val id: String,
    val moduleTag: String,
    val frontTitle: String,
    val frontQuestionHinglish: String,
    val backAnswerHinglish: String,
    val exampleCode: String,
    val xpReward: Int = 15
)

data class BlueprintStep(
    val stepNumber: Int,
    val title: String,
    val goalHinglish: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanationHinglish: String,
    val unlockedFeatureLabel: String
)

data class MiniAppBlueprint(
    val id: String,
    val title: String,
    val subtitleHinglish: String,
    val previewType: String, // "expense", "notes", "ai_chat"
    val difficulty: String,
    val steps: List<BlueprintStep>,
    val xpReward: Int = 75
)

data class BugLineSpec(
    val lineIndex: Int,
    val bugTitle: String,
    val hintHinglish: String,
    val fixOptions: List<String>,
    val correctFixIndex: Int,
    val fixedLineCode: String,
    val explanationHinglish: String
)

data class BugHuntChallenge(
    val id: String,
    val title: String,
    val fileName: String,
    val contextHinglish: String,
    val codeLines: List<String>,
    val bugs: List<BugLineSpec>,
    val xpReward: Int = 60
)

data class LaunchChecklistItem(
    val id: String,
    val stageNumber: Int,
    val stageTitle: String,
    val title: String,
    val hinglishTip: String
)

fun calculateUpdatedStreak(
    currentStreak: Int,
    lastActiveEpochDay: Long,
    todayEpochDay: Long
): Pair<Int, Long> {
    if (todayEpochDay <= 0L) return maxOf(currentStreak, 1) to lastActiveEpochDay
    return when {
        lastActiveEpochDay == todayEpochDay -> maxOf(currentStreak, 1) to todayEpochDay
        lastActiveEpochDay == todayEpochDay - 1L -> (maxOf(currentStreak, 0) + 1) to todayEpochDay
        else -> 1 to todayEpochDay
    }
}

fun currentUtcEpochDay(): Long = System.currentTimeMillis() / 86_400_000L

data class UserProgress(
    val completedLessonIds: Set<String> = emptySet(),
    val completedTaskIds: Set<String> = emptySet(),
    val completedLabIds: Set<String> = emptySet(),
    val masteredFlashcardIds: Set<String> = emptySet(),
    val completedChecklistIds: Set<String> = emptySet(),
    val practiceLabScore: Int = 0,
    val totalXp: Int = 0,
    val bestVivaScoreOutOfTen: Int = 0,
    val lastVivaScoreOutOfTen: Int = 0,
    val vivaAttempts: Int = 0,
    val dailyStreak: Int = 0,
    val lastActiveEpochDay: Long = 0L,
    val isDarkMode: Boolean = true
) {
    val level: Int
        get() = (totalXp / 250) + 1

    val xpInsideCurrentLevel: Int
        get() = totalXp % 250

    fun activeStreakForDay(todayEpochDay: Long = currentUtcEpochDay()): Int {
        if (dailyStreak <= 0 || lastActiveEpochDay <= 0L) return 0
        return if (todayEpochDay - lastActiveEpochDay <= 1L) dailyStreak else 0
    }

    val levelTitleHinglish: String
        get() = when {
            level <= 1 -> "Level 1: Code Beginner"
            level == 2 -> "Level 2: Web & React Builder"
            level == 3 -> "Level 3: Git & Log Detective"
            level == 4 -> "Level 4: YAML Automation Pro"
            level == 5 -> "Level 5: Android APK Builder"
            level == 6 -> "Level 6: AI & Release Engineer"
            else -> "Level $level: CodeForge Production Master"
        }
}
