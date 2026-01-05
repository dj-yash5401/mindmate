package com.example.mindmate20

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class JournalActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_journal)

        // Set up navigation buttons
        setupNavigation()
        
        // Set up settings button
        setupSettingsButton()
        
        // Set up journal functionality
        setupJournalFunctionality()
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

        // Journal navigation (already on journal screen)
        findViewById<LinearLayout>(R.id.btnJournal).setOnClickListener {
            // Already on journal screen, no action needed
        }

        // Profile navigation
        findViewById<LinearLayout>(R.id.btnProfile).setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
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

    private fun setupJournalFunctionality() {
        // Add Note button - shows overlay
        findViewById<Button>(R.id.btnAddNote).setOnClickListener {
            findViewById<LinearLayout>(R.id.overlayTextEntry).visibility = View.VISIBLE
        }

        // Close overlay button
        findViewById<ImageButton>(R.id.btnCloseOverlay).setOnClickListener {
            findViewById<LinearLayout>(R.id.overlayTextEntry).visibility = View.GONE
        }

        // Save entry button
        findViewById<Button>(R.id.btnSaveEntry).setOnClickListener {
            // Here you would save the journal entry
            // For now, just close the overlay
            findViewById<LinearLayout>(R.id.overlayTextEntry).visibility = View.GONE
        }

        // Delete entry buttons
        findViewById<ImageButton>(R.id.btnDeleteEntry1).setOnClickListener {
            // Here you would delete entry 1
        }

        findViewById<ImageButton>(R.id.btnDeleteEntry2).setOnClickListener {
            // Here you would delete entry 2
        }
    }
}
