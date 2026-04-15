package com.example.stepsup

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)



        val prefs = getSharedPreferences("stepsup_prefs", MODE_PRIVATE)
        val username = prefs.getString("USERNAME", "User")

        val stepGoal = prefs.getInt("STEP_GOAL", 10000)
        val streak = prefs.getInt("STREAK", 0)
        val currentSteps = prefs.getInt("CURRENT_STEPS", 0)

        findViewById<TextView>(R.id.tvWelcome).text = "Welcome back, $username!"
        findViewById<TextView>(R.id.tvStepCount).text = "$currentSteps"
        // Update goal label
        findViewById<TextView>(R.id.tvGoalLabel).text = "Goal: $stepGoal steps"
        findViewById<TextView>(R.id.tvStreak).text = "$streak days"



        // Calculate percentage and update progress bar
        val progress = if (stepGoal > 0) ((currentSteps.toFloat() / stepGoal.toFloat()) * 100).toInt() else 0
        val progressBar = findViewById<ProgressBar>(R.id.progressSteps)
        progressBar.progress = progress.coerceAtMost(100)


        val hamburger = findViewById<Button>(R.id.btnHamburger)
        val drawer = findViewById<DrawerLayout>(R.id.drawerLayout)

        hamburger.setOnClickListener {
            drawer.openDrawer(GravityCompat.START)
        }

        findViewById<TextView>(R.id.btnNavAchievements).setOnClickListener {
            drawer.closeDrawers()
            startActivity(Intent(this, AchievementsActivity::class.java))
        }
        findViewById<TextView>(R.id.btnNavProfile).setOnClickListener {
            drawer.closeDrawers()
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        findViewById<TextView>(R.id.tvGoalLabel).text = "Goal: $stepGoal steps"

    }
}
