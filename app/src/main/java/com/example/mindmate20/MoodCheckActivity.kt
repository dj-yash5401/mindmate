package com.example.mindmate20

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MoodCheckActivity : AppCompatActivity() {
    
    private var selectedMood: String = ""
    private var selectedMoodEmoji: String = ""
    private lateinit var dataManager: DataManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mood_check)
        
        // Initialize DataManager
        dataManager = DataManager(this)
        
        setupMoodButtons()
        setupContinueButton()
    }
    
    private fun setupMoodButtons() {
        // Mood buttons with emojis and descriptions
        val moodButtons = listOf(
            Triple("😠", "Angry", "I'm feeling frustrated and upset"),
            Triple("😢", "Sad", "I'm feeling down and blue"),
            Triple("😐", "Neutral", "I'm feeling okay, nothing special"),
            Triple("😊", "Happy", "I'm feeling good and content"),
            Triple("😍", "Amazing", "I'm feeling fantastic and excited")
        )
        
        val buttonIds = listOf(
            R.id.btnMoodAngry,
            R.id.btnMoodSad,
            R.id.btnMoodNeutral,
            R.id.btnMoodHappy,
            R.id.btnMoodAmazing
        )
        
        val cardIds = listOf(
            R.id.cardMoodAngry,
            R.id.cardMoodSad,
            R.id.cardMoodNeutral,
            R.id.cardMoodHappy,
            R.id.cardMoodAmazing
        )
        
        val descriptionIds = listOf(
            R.id.tvMoodAngryDesc,
            R.id.tvMoodSadDesc,
            R.id.tvMoodNeutralDesc,
            R.id.tvMoodHappyDesc,
            R.id.tvMoodAmazingDesc
        )
        
        // Set up each mood button
        for (i in moodButtons.indices) {
            val (emoji, mood, description) = moodButtons[i]
            val button = findViewById<Button>(buttonIds[i])
            val card = findViewById<CardView>(cardIds[i])
            val descriptionView = findViewById<TextView>(descriptionIds[i])
            
            // Set button text with emoji
            button.text = emoji
            
            // Set description
            descriptionView.text = description
            
            // Set click listener
            card.setOnClickListener {
                selectMood(emoji, mood, cardIds, i)
            }
        }
    }
    
    private fun selectMood(emoji: String, mood: String, cardIds: List<Int>, selectedIndex: Int) {
        selectedMood = mood
        selectedMoodEmoji = emoji
        
        // Reset all cards to unselected state
        for (i in cardIds.indices) {
            val card = findViewById<CardView>(cardIds[i])
            card.setCardBackgroundColor(resources.getColor(android.R.color.white, theme))
            card.elevation = 4f
        }
        
        // Highlight selected card
        val selectedCard = findViewById<CardView>(cardIds[selectedIndex])
        selectedCard.setCardBackgroundColor(resources.getColor(R.color.accent_coral, theme))
        selectedCard.elevation = 8f
        
        // Show continue button
        findViewById<Button>(R.id.btnContinue).visibility = View.VISIBLE
    }
    
    private fun setupContinueButton() {
        findViewById<Button>(R.id.btnContinue).setOnClickListener {
            if (selectedMood.isNotEmpty()) {
                // Save mood data using DataManager
                dataManager.saveDailyMood(selectedMood, selectedMoodEmoji)
                
                // Navigate to home
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                startActivity(intent)
                finish()
            }
        }
    }
}
