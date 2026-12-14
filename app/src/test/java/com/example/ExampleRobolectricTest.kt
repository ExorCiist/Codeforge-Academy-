package com.example

import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.ProgressRepository
import com.example.viewmodel.AcademyViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun appNameResourceMatchesCodeForgeAcademy() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("CodeForge Academy", appName)
    }

    @Test
    fun progressRepositoryPersistsLessonsFlashcardsStreakAndChecklistOffline() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val repo = ProgressRepository(context)

        repo.markLessonAndTaskCompleted("m1_l1", 50)
        repo.markFlashcardMastered("fc_01", 15)
        repo.toggleChecklistItem("chk_01")
        repo.toggleDarkMode()

        val saved = repo.userProgress.first()
        assertTrue(saved.completedLessonIds.contains("m1_l1"))
        assertTrue(saved.masteredFlashcardIds.contains("fc_01"))
        assertTrue(saved.completedChecklistIds.contains("chk_01"))
        assertTrue(saved.totalXp >= 65)
        assertTrue(saved.dailyStreak >= 1)
        assertFalse(saved.isDarkMode)

        // Toggle checklist item off cleanly
        repo.toggleChecklistItem("chk_01")
        val updated = repo.userProgress.first()
        assertFalse(updated.completedChecklistIds.contains("chk_01"))
    }

    @Test
    fun academyViewModelInitializesFullCurriculumSafely() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val viewModel = AcademyViewModel(app)

        assertEquals(8, viewModel.modules.size)
        assertEquals(28, viewModel.allLessons.size)
        assertTrue(viewModel.yamlTemplates.size >= 3)
        assertEquals("m1", viewModel.selectedModuleId.value)
    }
}
