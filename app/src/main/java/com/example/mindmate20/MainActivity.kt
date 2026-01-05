package com.example.mindmate20

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {
    private lateinit var dataManager: DataManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Initialize DataManager
        dataManager = DataManager(this)

        // Set up navigation buttons
        setupNavigation()
        
        // Set up settings button
        setupSettingsButton()
        
        // Check for analysis results
        checkAnalysisResults()
    }
    
    override fun onResume() {
        super.onResume()
        // Refresh the display when returning to this activity
        checkAnalysisResults()
    }

    private fun setupNavigation() {
        // Home navigation (already on home screen)
        findViewById<LinearLayout>(R.id.btnHome).setOnClickListener {
            // Already on home screen, no action needed
        }

        // Tips navigation
        findViewById<LinearLayout>(R.id.btnTips).setOnClickListener {
            val intent = Intent(this, TipsActivity::class.java)
            startActivity(intent)
        }

        // Journal navigation
        findViewById<LinearLayout>(R.id.btnJournal).setOnClickListener {
            val intent = Intent(this, JournalActivity::class.java)
            startActivity(intent)
        }

        // Profile navigation
        findViewById<LinearLayout>(R.id.btnProfile).setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        // Analyze button
        findViewById<Button>(R.id.btnAnalyze).setOnClickListener {
            val intent = Intent(this, AnalysisActivity::class.java)
            startActivity(intent)
        }

        // Change Mood button
        findViewById<Button>(R.id.btnChangeMood).setOnClickListener {
            val intent = Intent(this, MoodCheckActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun setupSettingsButton() {
        findViewById<ImageButton>(R.id.btnSettings).setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }
    }

    private fun checkAnalysisResults() {
        // Get daily mood from DataManager
        val (dailyMood, dailyMoodEmoji) = dataManager.getDailyMood()
        
        // Always check for mood data first, regardless of analysis results
        if (dailyMood != null && dailyMoodEmoji != null) {
            updateDailyMood(dailyMood, dailyMoodEmoji)
        }

        // Get analysis results from DataManager
        val analysisData = dataManager.getAnalysisResults()
        
        if (analysisData != null) {
            // Show the analysis results card
            findViewById<CardView>(R.id.moodAnalysisCard).visibility = View.VISIBLE
            
            // Show the wellness tracker card
            findViewById<CardView>(R.id.wellnessTrackerCard).visibility = View.VISIBLE
            
            // Update the results
            findViewById<TextView>(R.id.tvMoodPercentage).text = "${analysisData.moodPercentage}%"
            findViewById<TextView>(R.id.tvMoodStatus).text = analysisData.moodStatus
            findViewById<TextView>(R.id.tvKeyFactors).text = analysisData.keyFactors
            
            // Update wellness tracker values based on analysis answers
            updateWellnessTracker(analysisData.sleepAnswer, analysisData.hydrationAnswer, analysisData.exerciseAnswer)
        }
    }
    
    private fun updateDailyMood(mood: String, emoji: String) {
        // Get mood descriptions
        val moodDescriptions = mapOf(
            "Angry" to "I'm feeling frustrated and upset",
            "Sad" to "I'm feeling down and blue",
            "Neutral" to "I'm feeling okay, nothing special",
            "Happy" to "I'm feeling good and content",
            "Amazing" to "I'm feeling fantastic and excited"
        )
        
        // Update the mood display
        findViewById<TextView>(R.id.tvSelectedMoodEmoji).text = emoji
        findViewById<TextView>(R.id.tvSelectedMoodLabel).text = mood
        findViewById<TextView>(R.id.tvSelectedMoodDesc).text = moodDescriptions[mood] ?: ""
        
        // Show mood display, hide default container
        findViewById<LinearLayout>(R.id.moodDisplayContainer).visibility = View.VISIBLE
        findViewById<LinearLayout>(R.id.moodDefaultContainer).visibility = View.GONE
    }
    
    private fun updateWellnessTracker(sleepAnswer: Int, hydrationAnswer: Int, exerciseAnswer: Int) {
        // Update Sleep value
        val sleepValue = when (sleepAnswer) {
            0 -> "Less than 4 hours"
            1 -> "4-6 hours"
            2 -> "6-8 hours"
            3 -> "More than 8 hours"
            else -> "Not analyzed"
        }
        findViewById<TextView>(R.id.tvSleepValue).text = sleepValue
        
        // Update Hydration value
        val hydrationValue = when (hydrationAnswer) {
            0 -> "Less than 1L"
            1 -> "1-2L"
            2 -> "2-3L"
            3 -> "More than 3L"
            else -> "Not analyzed"
        }
        findViewById<TextView>(R.id.tvHydrationValue).text = hydrationValue
        
        // Update Energy value based on exercise and overall wellness
        val energyValue = when {
            exerciseAnswer >= 2 -> "High"
            exerciseAnswer == 1 -> "Moderate"
            exerciseAnswer == 0 -> "Low"
            else -> "Not analyzed"
        }
        findViewById<TextView>(R.id.tvEnergyValue).text = energyValue
    }
}