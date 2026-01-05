package com.example.mindmate20

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class TipsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tips)

        // Set up navigation buttons
        setupNavigation()
        
        // Set up settings button
        setupSettingsButton()
    }

    private fun setupNavigation() {
        // Home navigation
        findViewById<LinearLayout>(R.id.btnHome).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Tips navigation (already on tips screen)
        findViewById<LinearLayout>(R.id.btnTips).setOnClickListener {
            // Already on tips screen, no action needed
        }

        // Journal navigation
        findViewById<LinearLayout>(R.id.btnJournal).setOnClickListener {
            val intent = Intent(this, JournalActivity::class.java)
            startActivity(intent)
            finish()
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
}
