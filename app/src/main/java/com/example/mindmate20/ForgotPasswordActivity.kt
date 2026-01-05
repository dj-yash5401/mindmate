package com.example.mindmate20

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ForgotPasswordActivity : AppCompatActivity() {
    
    private lateinit var etEmail: EditText
    private lateinit var btnSendResetLink: Button
    private lateinit var tvBackToLogin: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)
        
        // Initialize views
        initializeViews()
        
        // Set up click listeners
        setupClickListeners()
    }
    
    private fun initializeViews() {
        etEmail = findViewById(R.id.etEmail)
        btnSendResetLink = findViewById(R.id.btnSendResetLink)
        tvBackToLogin = findViewById(R.id.tvBackToLogin)
    }
    
    private fun setupClickListeners() {
        // Send reset link button
        btnSendResetLink.setOnClickListener {
            performPasswordReset()
        }
        
        // Back to login link
        tvBackToLogin.setOnClickListener {
            finish() // Go back to login screen
        }
    }
    
    private fun performPasswordReset() {
        val email = etEmail.text.toString().trim()
        
        // Basic validation
        if (email.isEmpty()) {
            etEmail.error = "Email is required"
            return
        }
        
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Please enter a valid email"
            return
        }
        
        // For demo purposes, show success message
        // In a real app, you would send a reset link to the email
        Toast.makeText(this, getString(R.string.password_reset_sent), Toast.LENGTH_LONG).show()
        
        // Clear the email field
        etEmail.text.clear()
        
        // Optionally, go back to login screen after a delay
        etEmail.postDelayed({
            finish()
        }, 2000)
    }
}
