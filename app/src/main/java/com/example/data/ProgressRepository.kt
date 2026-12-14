package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.academyDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "codeforge_academy_offline_prefs"
)

class ProgressRepository(private val context: Context) {

    private object Keys {
        val COMPLETED_LESSONS = stringSetPreferencesKey("completed_lessons")
        val COMPLETED_TASKS = stringSetPreferencesKey("completed_tasks")
        val COMPLETED_LABS = stringSetPreferencesKey("completed_labs")
        val MASTERED_FLASHCARDS = stringSetPreferencesKey("mastered_flashcards")
        val COMPLETED_CHECKLIST = stringSetPreferencesKey("completed_checklist")
        val PRACTICE_LAB_SCORE = intPreferencesKey("practice_lab_score")
        val TOTAL_XP = intPreferencesKey("total_xp")
        val BEST_VIVA_SCORE = intPreferencesKey("best_viva_score")
        val LAST_VIVA_SCORE = intPreferencesKey("last_viva_score")
        val VIVA_ATTEMPTS = intPreferencesKey("viva_attempts")
        val DAILY_STREAK = intPreferencesKey("daily_streak")
        val LAST_ACTIVE_EPOCH_DAY = longPreferencesKey("last_active_epoch_day")
        val IS_DARK_MODE = booleanPreferencesKey("is_dark_mode")
    }

    val userProgress: Flow<UserProgress> = context.academyDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { prefs ->
            UserProgress(
                completedLessonIds = prefs[Keys.COMPLETED_LESSONS] ?: emptySet(),
                completedTaskIds = prefs[Keys.COMPLETED_TASKS] ?: emptySet(),
                completedLabIds = prefs[Keys.COMPLETED_LABS] ?: emptySet(),
                masteredFlashcardIds = prefs[Keys.MASTERED_FLASHCARDS] ?: emptySet(),
                completedChecklistIds = prefs[Keys.COMPLETED_CHECKLIST] ?: emptySet(),
                practiceLabScore = prefs[Keys.PRACTICE_LAB_SCORE] ?: 0,
                totalXp = prefs[Keys.TOTAL_XP] ?: 0,
                bestVivaScoreOutOfTen = prefs[Keys.BEST_VIVA_SCORE] ?: 0,
                lastVivaScoreOutOfTen = prefs[Keys.LAST_VIVA_SCORE] ?: 0,
                vivaAttempts = prefs[Keys.VIVA_ATTEMPTS] ?: 0,
                dailyStreak = prefs[Keys.DAILY_STREAK] ?: 0,
                lastActiveEpochDay = prefs[Keys.LAST_ACTIVE_EPOCH_DAY] ?: 0L,
                isDarkMode = prefs[Keys.IS_DARK_MODE] ?: true
            )
        }

    private fun touchDailyStreak(prefs: MutablePreferences, todayEpochDay: Long = currentUtcEpochDay()) {
        val currentStreak = prefs[Keys.DAILY_STREAK] ?: 0
        val lastDay = prefs[Keys.LAST_ACTIVE_EPOCH_DAY] ?: 0L
        val (newStreak, newDay) = calculateUpdatedStreak(currentStreak, lastDay, todayEpochDay)
        prefs[Keys.DAILY_STREAK] = newStreak
        prefs[Keys.LAST_ACTIVE_EPOCH_DAY] = newDay
    }

    suspend fun markLessonAndTaskCompleted(lessonId: String, xpReward: Int) {
        context.academyDataStore.edit { prefs ->
            val currentLessons = prefs[Keys.COMPLETED_LESSONS]?.toMutableSet() ?: mutableSetOf()
            val currentTasks = prefs[Keys.COMPLETED_TASKS]?.toMutableSet() ?: mutableSetOf()
            val alreadyDone = currentLessons.contains(lessonId)
            currentLessons.add(lessonId)
            currentTasks.add(lessonId)
            prefs[Keys.COMPLETED_LESSONS] = currentLessons
            prefs[Keys.COMPLETED_TASKS] = currentTasks
            if (!alreadyDone) {
                prefs[Keys.TOTAL_XP] = (prefs[Keys.TOTAL_XP] ?: 0) + xpReward
            }
            touchDailyStreak(prefs)
        }
    }

    suspend fun markLessonReadOnly(lessonId: String) {
        context.academyDataStore.edit { prefs ->
            val currentLessons = prefs[Keys.COMPLETED_LESSONS]?.toMutableSet() ?: mutableSetOf()
            if (!currentLessons.contains(lessonId)) {
                currentLessons.add(lessonId)
                prefs[Keys.COMPLETED_LESSONS] = currentLessons
                prefs[Keys.TOTAL_XP] = (prefs[Keys.TOTAL_XP] ?: 0) + 25
            }
            touchDailyStreak(prefs)
        }
    }

    suspend fun recordPracticeLabCompletion(labId: String, xpReward: Int) {
        context.academyDataStore.edit { prefs ->
            val currentLabs = prefs[Keys.COMPLETED_LABS]?.toMutableSet() ?: mutableSetOf()
            val alreadyDone = currentLabs.contains(labId)
            currentLabs.add(labId)
            prefs[Keys.COMPLETED_LABS] = currentLabs
            if (!alreadyDone) {
                prefs[Keys.PRACTICE_LAB_SCORE] = (prefs[Keys.PRACTICE_LAB_SCORE] ?: 0) + xpReward
                prefs[Keys.TOTAL_XP] = (prefs[Keys.TOTAL_XP] ?: 0) + xpReward
            }
            touchDailyStreak(prefs)
        }
    }

    suspend fun markFlashcardMastered(cardId: String, xpReward: Int) {
        context.academyDataStore.edit { prefs ->
            val current = prefs[Keys.MASTERED_FLASHCARDS]?.toMutableSet() ?: mutableSetOf()
            val alreadyMastered = current.contains(cardId)
            current.add(cardId)
            prefs[Keys.MASTERED_FLASHCARDS] = current
            if (!alreadyMastered) {
                prefs[Keys.PRACTICE_LAB_SCORE] = (prefs[Keys.PRACTICE_LAB_SCORE] ?: 0) + xpReward
                prefs[Keys.TOTAL_XP] = (prefs[Keys.TOTAL_XP] ?: 0) + xpReward
            }
            touchDailyStreak(prefs)
        }
    }

    suspend fun recordFlashcardPracticeTouch() {
        context.academyDataStore.edit { prefs ->
            touchDailyStreak(prefs)
        }
    }

    suspend fun toggleChecklistItem(itemId: String) {
        context.academyDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_CHECKLIST]?.toMutableSet() ?: mutableSetOf()
            if (current.contains(itemId)) {
                current.remove(itemId)
            } else {
                current.add(itemId)
                touchDailyStreak(prefs)
            }
            prefs[Keys.COMPLETED_CHECKLIST] = current
        }
    }

    suspend fun resetLaunchChecklist() {
        context.academyDataStore.edit { prefs ->
            prefs[Keys.COMPLETED_CHECKLIST] = emptySet()
        }
    }

    suspend fun recordVivaResult(scoreOutOfTen: Int, xpEarned: Int) {
        context.academyDataStore.edit { prefs ->
            val currentBest = prefs[Keys.BEST_VIVA_SCORE] ?: 0
            prefs[Keys.BEST_VIVA_SCORE] = maxOf(currentBest, scoreOutOfTen)
            prefs[Keys.LAST_VIVA_SCORE] = scoreOutOfTen
            prefs[Keys.VIVA_ATTEMPTS] = (prefs[Keys.VIVA_ATTEMPTS] ?: 0) + 1
            prefs[Keys.TOTAL_XP] = (prefs[Keys.TOTAL_XP] ?: 0) + xpEarned
            touchDailyStreak(prefs)
        }
    }

    suspend fun toggleDarkMode() {
        context.academyDataStore.edit { prefs ->
            val current = prefs[Keys.IS_DARK_MODE] ?: true
            prefs[Keys.IS_DARK_MODE] = !current
        }
    }
}
