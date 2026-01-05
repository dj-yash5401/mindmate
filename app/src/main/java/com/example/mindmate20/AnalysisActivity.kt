package com.example.mindmate20

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class AnalysisActivity : AppCompatActivity() {
    
    private var currentQuestionIndex = 0
    private val answers = mutableMapOf<Int, Int>()
    private lateinit var dataManager: DataManager
    
    private val questions = listOf(
        "How much sleep did you get last night?",
        "How much water did you drink today?",
        "How much exercise did you do today?",
        "How productive was your work today?",
        "How much time did you spend on hobbies/activities you enjoy?",
        "How social were you today?"
    )
    
    private val options = listOf(
        listOf("Less than 4 hours", "4-6 hours", "6-8 hours", "More than 8 hours"),
        listOf("Less than 1L", "1-2L", "2-3L", "More than 3L"),
        listOf("No exercise", "Light exercise (15-30 min)", "Moderate exercise (30-60 min)", "Intense exercise (60+ min)"),
        listOf("Very unproductive", "Somewhat unproductive", "Moderately productive", "Very productive"),
        listOf("No time for hobbies", "Some time (15-30 min)", "Good amount (30-60 min)", "Lots of time (60+ min)"),
        listOf("No social interaction", "Minimal interaction", "Some social time", "Very social")
    )
    
    private val scores = listOf(
        listOf(20, 40, 80, 100), // Sleep scores
        listOf(30, 60, 85, 100), // Water scores
        listOf(40, 70, 90, 100), // Exercise scores
        listOf(30, 60, 80, 100), // Work productivity scores
        listOf(40, 70, 85, 100), // Hobbies scores
        listOf(50, 70, 85, 100)  // Social scores
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_analysis)

        // Initialize DataManager
        dataManager = DataManager(this)

        setupNavigation()
        showQuestion()
    }

    private fun setupNavigation() {
        findViewById<LinearLayout>(R.id.btnHome).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        findViewById<LinearLayout>(R.id.btnTips).setOnClickListener {
            val intent = Intent(this, TipsActivity::class.java)
            startActivity(intent)
            finish()
        }

        findViewById<LinearLayout>(R.id.btnJournal).setOnClickListener {
            val intent = Intent(this, JournalActivity::class.java)
            startActivity(intent)
            finish()
        }

        findViewById<LinearLayout>(R.id.btnProfile).setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun showQuestion() {
        if (currentQuestionIndex >= questions.size) {
            showResults()
            return
        }

        val questionText = findViewById<TextView>(R.id.tvQuestion)
        questionText.text = questions[currentQuestionIndex]

        val optionButtons = listOf(
            findViewById<Button>(R.id.btnOption1),
            findViewById<Button>(R.id.btnOption2),
            findViewById<Button>(R.id.btnOption3),
            findViewById<Button>(R.id.btnOption4)
        )

        for (i in 0..3) {
            optionButtons[i].text = options[currentQuestionIndex][i]
            optionButtons[i].setOnClickListener {
                answers[currentQuestionIndex] = i
                currentQuestionIndex++
                showQuestion()
            }
        }

        // Update progress
        val progressText = findViewById<TextView>(R.id.tvProgress)
        progressText.text = "Question ${currentQuestionIndex + 1} of ${questions.size}"
    }

    private fun showResults() {
        val analysisCard = findViewById<CardView>(R.id.analysisCard)
        val questionCard = findViewById<CardView>(R.id.questionCard)
        
        questionCard.visibility = View.GONE
        analysisCard.visibility = View.VISIBLE

        val totalScore = calculateTotalScore()
        val percentage = totalScore
        val moodStatus = getMoodStatus(percentage)
        val keyFactors = getKeyFactors()

        findViewById<TextView>(R.id.tvResultPercentage).text = "$percentage%"
        findViewById<TextView>(R.id.tvResultStatus).text = moodStatus
        findViewById<TextView>(R.id.tvResultFactors).text = keyFactors

        findViewById<Button>(R.id.btnSaveResults).setOnClickListener {
            // Save results using DataManager
            dataManager.saveAnalysisResults(
                moodPercentage = percentage,
                moodStatus = moodStatus,
                keyFactors = keyFactors,
                sleepAnswer = answers[0] ?: -1,
                hydrationAnswer = answers[1] ?: -1,
                exerciseAnswer = answers[2] ?: -1
            )
            
            // Go back to home
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun calculateTotalScore(): Int {
        var total = 0
        for (i in 0 until questions.size) {
            val answer = answers[i] ?: 0
            total += scores[i][answer]
        }
        return total / questions.size
    }

    private fun getMoodStatus(percentage: Int): String {
        return when {
            percentage >= 90 -> "Excellent! 😍"
            percentage >= 80 -> "Feeling Great! 😊"
            percentage >= 70 -> "Pretty Good! 🙂"
            percentage >= 60 -> "Okay 😐"
            percentage >= 50 -> "Could be Better 😕"
            else -> "Need Some Support 😢"
        }
    }

    private fun getKeyFactors(): String {
        val factors = mutableListOf<String>()
        
        val sleepAnswer = answers[0] ?: 0
        if (sleepAnswer >= 2) factors.add("Good sleep")
        else factors.add("Need more sleep")

        val waterAnswer = answers[1] ?: 0
        if (waterAnswer >= 2) factors.add("Proper hydration")
        else factors.add("Drink more water")

        val exerciseAnswer = answers[2] ?: 0
        if (exerciseAnswer >= 1) factors.add("Regular exercise")
        else factors.add("Try some exercise")

        val workAnswer = answers[3] ?: 0
        if (workAnswer >= 2) factors.add("Productive work")
        else factors.add("Work-life balance needed")

        return factors.joinToString("\n") { "• $it" }
    }
}
