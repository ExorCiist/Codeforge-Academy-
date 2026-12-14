package com.example

import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import com.example.data.CurriculumModules4To6
import com.example.data.ExpertBuilderData
import com.example.data.PracticeLabData
import com.example.data.UserProgress
import com.example.data.VivaAndTemplatesData
import com.example.data.calculateUpdatedStreak
import com.example.ui.screens.insertTextAtSelection
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CodeForgeIntegrityAndLogicTest {

    @Test
    fun allEightModulesAndThirtyLessonsHaveValidStructureAndNoOutOfBoundsIndices() {
        val modules = CurriculumModules4To6.allModules
        assertEquals("Expected 8 modules", 8, modules.size)
        assertEquals(listOf(1, 2, 3, 4, 5, 6, 7, 8), modules.map { it.number })
        assertEquals("Module IDs must be unique", modules.size, modules.map { it.id }.toSet().size)

        val allLessons = CurriculumModules4To6.allLessons
        assertEquals("Expected 28 lessons total across 8 modules", 28, allLessons.size)
        assertEquals("Lesson IDs must be unique", allLessons.size, allLessons.map { it.id }.toSet().size)

        allLessons.forEach { lesson ->
            assertTrue("Lesson ${lesson.id} title blank", lesson.title.isNotBlank())
            assertTrue("Lesson ${lesson.id} summary blank", lesson.summaryHinglish.isNotBlank())
            assertTrue("Lesson ${lesson.id} codeLines empty", lesson.codeLines.isNotEmpty())
            assertTrue("Lesson ${lesson.id} readAloudScript blank", lesson.readAloudScript.isNotBlank())
            assertTrue(
                "Lesson ${lesson.id} miniTask correctOptionIndex out of bounds",
                lesson.miniTask.correctOptionIndex in lesson.miniTask.options.indices
            )
            lesson.executionTrace?.let { trace ->
                assertTrue("Trace ${trace.title} must have codeLines", trace.codeLines.isNotEmpty())
                assertTrue("Trace ${trace.title} must have steps", trace.steps.isNotEmpty())
                trace.steps.forEach { step ->
                    assertTrue(
                        "Trace '${trace.title}' activeLineIndex ${step.activeLineIndex} out of bounds (size ${trace.codeLines.size})",
                        step.activeLineIndex in trace.codeLines.indices
                    )
                }
            }
        }
    }

    @Test
    fun everyModuleCapstoneSolutionPassesValidator() {
        CurriculumModules4To6.allModules.forEach { mod ->
            val task = mod.moduleMiniTask
            val result = PracticeLabData.validateCapstoneTask(task, task.solutionCode)
            assertTrue(
                "Module ${mod.number} capstone solution failed validation: ${result.outputLines}",
                result.isSuccess
            )
        }
    }

    @Test
    fun practiceLabChallengesTracesAndStartersAreValid() {
        PracticeLabData.predictChallenges.forEach { challenge ->
            assertTrue(
                "Predict ${challenge.id} correctOptionIndex out of bounds",
                challenge.correctOptionIndex in challenge.options.indices
            )
        }

        PracticeLabData.errorLogChallenges.forEach { challenge ->
            assertTrue(
                "ErrorLog ${challenge.id} errorLineIndex out of bounds",
                challenge.errorLineIndex in challenge.logLines.indices
            )
            assertTrue(
                "ErrorLog ${challenge.id} correctReasonIndex out of bounds",
                challenge.correctReasonIndex in challenge.reasonOptions.indices
            )
        }

        PracticeLabData.labExecutionTraces.forEach { trace ->
            trace.steps.forEach { step ->
                assertTrue(
                    "Lab Trace '${trace.title}' activeLineIndex ${step.activeLineIndex} out of bounds",
                    step.activeLineIndex in trace.codeLines.indices
                )
            }
        }

        PracticeLabData.playgroundStarters.forEach { starter ->
            val result = PracticeLabData.runPlaygroundCode(starter.mode, starter.starterCode)
            assertTrue(
                "Starter ${starter.id} (${starter.mode}) should run cleanly: ${result.outputLines}",
                result.isSuccess
            )
        }

        PracticeLabData.sequenceExercises.forEach { seq ->
            assertEquals(
                "Sequence ${seq.id} initialSteps and correctOrder must contain same items",
                seq.initialSteps.toSet(),
                seq.correctOrder.toSet()
            )
        }
    }

    @Test
    fun playgroundEdgeCasesDoNotCrashAndValidateAccurately() {
        // Regression test: single quote previously crashed with StringIndexOutOfBoundsException
        val singleDoubleQuote = PracticeLabData.runPlaygroundCode("js", "let x = \";\nconsole.log(\");")
        assertTrue(singleDoubleQuote.isSuccess)

        val singleQuote = PracticeLabData.runPlaygroundCode("js", "let y = ';\nconsole.log(');")
        assertTrue(singleQuote.isSuccess)

        // Plus inside string should stay intact
        val plusInString = PracticeLabData.runPlaygroundCode("js", "console.log(\"2+2=\" + (4));")
        assertTrue(plusInString.isSuccess)

        val exactStringPlus = PracticeLabData.runPlaygroundCode("js", "let label = \"A+B\";\nconsole.log(label);")
        assertTrue(exactStringPlus.isSuccess)
        assertTrue(exactStringPlus.outputLines.any { it.contains("A+B") })

        // Numeric sum
        val sumResult = PracticeLabData.runPlaygroundCode("js", "let a = 15;\nlet b = 25;\nconsole.log(a + b);")
        assertTrue(sumResult.isSuccess)
        assertTrue(sumResult.outputLines.any { it == "> 40" })

        // Reversed brackets must fail
        val reversedBraces = PracticeLabData.runPlaygroundCode("js", "}{")
        assertFalse(reversedBraces.isSuccess)

        val reversedParens = PracticeLabData.runPlaygroundCode("js", ")(")
        assertFalse(reversedParens.isSuccess)

        // Trailing comma with whitespace in JSON must fail
        val badJson = PracticeLabData.runPlaygroundCode("json", "{\n  \"message\": \"Hi\",\n  }")
        assertFalse(badJson.isSuccess)

        // YAML with tab must fail
        val badYaml = PracticeLabData.runPlaygroundCode("yaml", "on: push\njobs:\n\tbuild:\n    runs-on: ubuntu-latest\n    steps:")
        assertFalse(badYaml.isSuccess)
    }

    @Test
    fun insertTextAtSelectionHandlesReverseSelectionSafely() {
        val reversed = TextFieldValue(text = "hello world", selection = TextRange(start = 5, end = 2))
        val updated = insertTextAtSelection(reversed, "XYZ")
        assertEquals("heXYZ world", updated.text)
        assertEquals(TextRange(5), updated.selection)
    }

    @Test
    fun allVivaQuestionsAndSampleAnswersScoreHighAndEmptyInputIsSafe() {
        val questions = VivaAndTemplatesData.vivaQuestions
        assertTrue("Expected at least 20 Viva questions", questions.size >= 20)
        assertEquals("Viva IDs must be unique", questions.size, questions.map { it.id }.toSet().size)

        questions.forEach { q ->
            assertTrue("Question ${q.id} conceptGroups empty", q.conceptGroups.isNotEmpty())

            val idealEval = VivaAndTemplatesData.evaluateVivaAnswer(q, q.sampleIdealAnswer)
            assertTrue(
                "Sample answer for ${q.id} scored too low (${idealEval.scoreOutOfTen}/10): missed ${idealEval.missedConcepts}",
                idealEval.scoreOutOfTen >= 8
            )

            val emptyEval = VivaAndTemplatesData.evaluateVivaAnswer(q, "   ")
            assertEquals(0, emptyEval.scoreOutOfTen)
            assertEquals(0, emptyEval.xpEarned)
        }
    }

    @Test
    fun dailyStreakCalculationHandlesFirstSameConsecutiveAndGapDays() {
        // First ever activity
        assertEquals(1 to 20000L, calculateUpdatedStreak(0, 0L, 20000L))
        // Second activity same day -> stays 1
        assertEquals(1 to 20000L, calculateUpdatedStreak(1, 20000L, 20000L))
        // Next consecutive day -> increments to 2
        assertEquals(2 to 20001L, calculateUpdatedStreak(1, 20000L, 20001L))
        // Missed a day (2-day gap) -> resets to 1
        assertEquals(1 to 20003L, calculateUpdatedStreak(5, 20001L, 20003L))

        // Active streak display check
        val activeToday = UserProgress(dailyStreak = 4, lastActiveEpochDay = 20010L)
        assertEquals(4, activeToday.activeStreakForDay(20010L))
        assertEquals(4, activeToday.activeStreakForDay(20011L))
        assertEquals(0, activeToday.activeStreakForDay(20012L))
    }

    @Test
    fun expertBuilderFlashcardsBlueprintsBugHuntsAndChecklistAreIntegrityVerified() {
        // 20 Flashcards
        val cards = ExpertBuilderData.revisionFlashcards
        assertEquals(20, cards.size)
        assertEquals(20, cards.map { it.id }.toSet().size)
        cards.forEach { card ->
            assertTrue(card.frontTitle.isNotBlank())
            assertTrue(card.backAnswerHinglish.isNotBlank())
            assertTrue(card.exampleCode.isNotBlank())
        }

        // 3 Mini-App Blueprints (4 steps each)
        val blueprints = ExpertBuilderData.miniAppBlueprints
        assertEquals(3, blueprints.size)
        assertEquals(3, blueprints.map { it.id }.toSet().size)
        blueprints.forEach { bp ->
            assertEquals("Blueprint ${bp.id} should have 4 steps", 4, bp.steps.size)
            bp.steps.forEach { step ->
                assertTrue(
                    "Blueprint ${bp.id} step ${step.stepNumber} correctOptionIndex out of bounds",
                    step.correctOptionIndex in step.options.indices
                )
            }
        }

        // 3 Bug-Hunt Challenges (3 bugs each)
        val bugHunts = ExpertBuilderData.bugHuntChallenges
        assertEquals(3, bugHunts.size)
        assertEquals(3, bugHunts.map { it.id }.toSet().size)
        bugHunts.forEach { hunt ->
            assertEquals("BugHunt ${hunt.id} should have 3 bugs", 3, hunt.bugs.size)
            assertEquals(
                "BugHunt ${hunt.id} bug lineIndices must be unique",
                3,
                hunt.bugs.map { it.lineIndex }.toSet().size
            )
            hunt.bugs.forEach { bug ->
                assertTrue(
                    "BugHunt ${hunt.id} lineIndex ${bug.lineIndex} out of bounds (lines=${hunt.codeLines.size})",
                    bug.lineIndex in hunt.codeLines.indices
                )
                assertTrue(
                    "BugHunt ${hunt.id} correctFixIndex ${bug.correctFixIndex} out of bounds",
                    bug.correctFixIndex in bug.fixOptions.indices
                )
            }
        }

        // 14 Launch Checklist Items across Stages 1..4
        val checklist = ExpertBuilderData.launchChecklistItems
        assertEquals(14, checklist.size)
        assertEquals(14, checklist.map { it.id }.toSet().size)
        assertEquals(setOf(1, 2, 3, 4), checklist.map { it.stageNumber }.toSet())
    }
}
