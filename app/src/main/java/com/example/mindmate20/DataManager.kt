package com.example.mindmate20

import android.content.Context
import android.content.SharedPreferences

class DataManager(context: Context) {
    private val sharedPreferences: SharedPreferences = context.getSharedPreferences("MindMateData", Context.MODE_PRIVATE)
    
    companion object {
        private const val KEY_DAILY_MOOD = "daily_mood"
        private const val KEY_DAILY_MOOD_EMOJI = "daily_mood_emoji"
        private const val KEY_MOOD_PERCENTAGE = "mood_percentage"
        private const val KEY_MOOD_STATUS = "mood_status"
        private const val KEY_KEY_FACTORS = "key_factors"
        private const val KEY_SLEEP_ANSWER = "sleep_answer"
        private const val KEY_HYDRATION_ANSWER = "hydration_answer"
        private const val KEY_EXERCISE_ANSWER = "exercise_answer"
        private const val KEY_HAS_ANALYSIS_DATA = "has_analysis_data"
        private const val KEY_LAST_SAVE_DATE = "last_save_date"
    }
    
    // Save daily mood data
    fun saveDailyMood(mood: String, emoji: String) {
        val today = java.time.LocalDate.now().toString()
        sharedPreferences.edit()
            .putString(KEY_DAILY_MOOD, mood)
            .putString(KEY_DAILY_MOOD_EMOJI, emoji)
            .putString(KEY_LAST_SAVE_DATE, today)
            .apply()
    }
    
    // Get daily mood data
    fun getDailyMood(): Pair<String?, String?> {
        // Check if data is from today
        if (!isDataFromToday()) {
            clearAllData()
            return Pair(null, null)
        }
        
        val mood = sharedPreferences.getString(KEY_DAILY_MOOD, null)
        val emoji = sharedPreferences.getString(KEY_DAILY_MOOD_EMOJI, null)
        return Pair(mood, emoji)
    }
    
    // Check if saved data is from today
    private fun isDataFromToday(): Boolean {
        val lastSaveDate = sharedPreferences.getString(KEY_LAST_SAVE_DATE, null)
        if (lastSaveDate == null) return false
        
        val today = java.time.LocalDate.now().toString()
        return lastSaveDate == today
    }
    
    // Save analysis results
    fun saveAnalysisResults(
        moodPercentage: Int,
        moodStatus: String,
        keyFactors: String,
        sleepAnswer: Int,
        hydrationAnswer: Int,
        exerciseAnswer: Int
    ) {
        val today = java.time.LocalDate.now().toString()
        sharedPreferences.edit()
            .putInt(KEY_MOOD_PERCENTAGE, moodPercentage)
            .putString(KEY_MOOD_STATUS, moodStatus)
            .putString(KEY_KEY_FACTORS, keyFactors)
            .putInt(KEY_SLEEP_ANSWER, sleepAnswer)
            .putInt(KEY_HYDRATION_ANSWER, hydrationAnswer)
            .putInt(KEY_EXERCISE_ANSWER, exerciseAnswer)
            .putBoolean(KEY_HAS_ANALYSIS_DATA, true)
            .putString(KEY_LAST_SAVE_DATE, today)
            .apply()
    }
    
    // Get analysis results
    fun getAnalysisResults(): AnalysisData? {
        // Check if data is from today
        if (!isDataFromToday()) {
            clearAllData()
            return null
        }
        
        if (!sharedPreferences.getBoolean(KEY_HAS_ANALYSIS_DATA, false)) {
            return null
        }
        
        return AnalysisData(
            moodPercentage = sharedPreferences.getInt(KEY_MOOD_PERCENTAGE, -1),
            moodStatus = sharedPreferences.getString(KEY_MOOD_STATUS, "") ?: "",
            keyFactors = sharedPreferences.getString(KEY_KEY_FACTORS, "") ?: "",
            sleepAnswer = sharedPreferences.getInt(KEY_SLEEP_ANSWER, -1),
            hydrationAnswer = sharedPreferences.getInt(KEY_HYDRATION_ANSWER, -1),
            exerciseAnswer = sharedPreferences.getInt(KEY_EXERCISE_ANSWER, -1)
        )
    }
    
    // Clear all data (useful for app restart or logout)
    fun clearAllData() {
        sharedPreferences.edit().clear().apply()
    }
    
    // Check if we have any saved data
    fun hasAnyData(): Boolean {
        return sharedPreferences.getString(KEY_DAILY_MOOD, null) != null ||
               sharedPreferences.getBoolean(KEY_HAS_ANALYSIS_DATA, false)
    }
}

// Data class to hold analysis results
data class AnalysisData(
    val moodPercentage: Int,
    val moodStatus: String,
    val keyFactors: String,
    val sleepAnswer: Int,
    val hydrationAnswer: Int,
    val exerciseAnswer: Int
)
