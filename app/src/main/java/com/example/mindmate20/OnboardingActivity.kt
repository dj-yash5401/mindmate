package com.example.mindmate20

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import android.widget.ProgressBar

class OnboardingActivity : AppCompatActivity() {
    
    private lateinit var viewPager: ViewPager2
    private lateinit var progressBar: ProgressBar
    private lateinit var btnGetStarted: Button
    private lateinit var btnSkip: Button
    
    private val onboardingData = listOf(
        OnboardingItem(
            "Smart Journals",
            "Our smart journals help you track your mood, identify patterns, and gain insights into your emotional well-being.",
            R.drawable.gratitude_journal,
            "Next"
        ),
        OnboardingItem(
            "Find your calm",
            "Follow the circle as it expands and contracts to guide your breathing.",
            R.drawable.breathing_exercise,
            "Next"
        ),
        OnboardingItem(
            "Mindful Moments",
            "Your daily guide to emotional well-being",
            R.drawable.meditation_tip,
            "Let's get started"
        )
    )
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)
        
        initializeViews()
        setupViewPager()
        setupClickListeners()
    }
    
    private fun initializeViews() {
        viewPager = findViewById(R.id.viewPager)
        progressBar = findViewById(R.id.progressBar)
        btnGetStarted = findViewById(R.id.btnGetStarted)
        btnSkip = findViewById(R.id.btnSkip)
    }
    
    private fun setupViewPager() {
        val adapter = OnboardingAdapter(onboardingData)
        viewPager.adapter = adapter
        
        // Update button visibility and text based on current page
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                val currentItem = onboardingData[position]
                btnGetStarted.text = currentItem.buttonText
                
                // Update progress bar
                val progress = ((position + 1) * 100) / onboardingData.size
                progressBar.progress = progress
                
                if (position == onboardingData.size - 1) {
                    // Last screen - show "Let's get started" button, hide skip
                    btnGetStarted.visibility = View.VISIBLE
                    btnSkip.visibility = View.GONE
                } else {
                    // Not last screen - show "Next" button and skip
                    btnGetStarted.visibility = View.VISIBLE
                    btnSkip.visibility = View.VISIBLE
                }
            }
        })
    }
    
    private fun setupClickListeners() {
        btnGetStarted.setOnClickListener {
            if (viewPager.currentItem == onboardingData.size - 1) {
                // Last screen - navigate to home
                navigateToHome()
            } else {
                // Not last screen - go to next screen
                viewPager.currentItem = viewPager.currentItem + 1
            }
        }
        
        btnSkip.setOnClickListener {
            navigateToHome()
        }
        
        // Back button functionality
        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            if (viewPager.currentItem > 0) {
                viewPager.currentItem = viewPager.currentItem - 1
            } else {
                finish()
            }
        }
    }
    
    private fun navigateToHome() {
        val intent = Intent(this, MoodCheckActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }
    
    data class OnboardingItem(
        val title: String,
        val description: String,
        val imageRes: Int,
        val buttonText: String
    )
    
    inner class OnboardingAdapter(private val items: List<OnboardingItem>) : 
        RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {
        
        inner class OnboardingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            private val imageView: ImageView = itemView.findViewById(R.id.ivOnboarding)
            private val titleView: TextView = itemView.findViewById(R.id.tvTitle)
            private val descriptionView: TextView = itemView.findViewById(R.id.tvDescription)
            
            fun bind(item: OnboardingItem) {
                imageView.setImageResource(item.imageRes)
                titleView.text = item.title
                descriptionView.text = item.description
            }
        }
        
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_onboarding, parent, false)
            return OnboardingViewHolder(view)
        }
        
        override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
            holder.bind(items[position])
        }
        
        override fun getItemCount(): Int = items.size
    }
}
