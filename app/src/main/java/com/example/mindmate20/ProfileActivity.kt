package com.example.mindmate20

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    private lateinit var dataManager: DataManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Initialize DataManager
        dataManager = DataManager(this)

        // Set up navigation buttons
        setupNavigation()
        
        // Set up settings button
        setupSettingsButton()
        
        // Set up logout button
        setupLogoutButton()
        
        // Check and display current mood
        checkCurrentMood()
        
        // Set up change mood button (always visible)
        setupChangeMoodButton()
    }
    
    override fun onResume() {
        super.onResume()
        // Refresh the mood display when returning to this activity
        checkCurrentMood()
    }

    private fun setupNavigation() {
        // Home navigation
        findViewById<LinearLayout>(R.id.btnHome).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Tips navigation
        findViewById<LinearLayout>(R.id.btnTips).setOnClickListener {
            val intent = Intent(this, TipsActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Journal navigation
        findViewById<LinearLayout>(R.id.btnJournal).setOnClickListener {
            val intent = Intent(this, JournalActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Profile navigation (already on profile screen)
        findViewById<LinearLayout>(R.id.btnProfile).setOnClickListener {
            // Already on profile screen, no action needed
        }
    }

    private fun setupSettingsButton() {
        findViewById<ImageButton>(R.id.btnSettings).setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupLogoutButton() {
        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            // Clear all saved data
            dataManager.clearAllData()
            
            // Navigate to login screen
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun checkCurrentMood() {
        // Get daily mood from DataManager
        val (dailyMood, dailyMoodEmoji) = dataManager.getDailyMood()

        if (dailyMood != null && dailyMoodEmoji != null) {
            updateDailyMood(dailyMood, dailyMoodEmoji)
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

    private fun setupChangeMoodButton() {
        findViewById<Button>(R.id.btnChangeMood).setOnClickListener {
            val intent = Intent(this, MoodCheckActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
