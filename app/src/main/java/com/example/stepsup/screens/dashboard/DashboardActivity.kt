package com.example.stepsup.screens.dashboard

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.example.stepsup.screens.achievements.AchievementsActivity
import com.example.stepsup.screens.profile.ProfileActivity
import com.example.stepsup.R
import com.example.stepsup.app.CustomApp
import org.w3c.dom.Text

class DashboardActivity : Activity(), DashboardContract.View {
    private lateinit var dashboardPresenter: DashboardPresenter
    lateinit var textViewWelcome: TextView
    lateinit var textViewStepCount: TextView
    lateinit var textViewStepGoal: TextView
    lateinit var textViewStreak: TextView
    lateinit var progressBar: ProgressBar
    lateinit var hamburger: Button
    lateinit var drawer: DrawerLayout
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)
        dashboardPresenter = DashboardPresenter(this, DashboardModel(application as CustomApp))

        textViewWelcome = findViewById<TextView>(R.id.tvWelcome)
        textViewStepCount = findViewById<TextView>(R.id.tvStepCount)
        textViewStepGoal = findViewById<TextView>(R.id.tvGoalLabel)
        textViewStreak = findViewById<TextView>(R.id.tvStreak)
        progressBar = findViewById<ProgressBar>(R.id.progressSteps)

        dashboardPresenter.displayDashboard()
        hamburger = findViewById<Button>(R.id.btnHamburger)
        drawer = findViewById<DrawerLayout>(R.id.drawerLayout)

        val btnAchievements = findViewById<TextView>(R.id.btnNavAchievements)
        val btnProfile = findViewById<TextView>(R.id.btnNavProfile)

        hamburger.setOnClickListener {
            dashboardPresenter.displaySideNav()
        }

        btnAchievements.setOnClickListener {
            dashboardPresenter.displayAchievementsScreen()
        }
        btnProfile.setOnClickListener {
            dashboardPresenter.displayProfileScreen()
        }


    }

    override fun showWelcome(message: String) {
        textViewWelcome.setText(message)
    }

    override fun showSteps(message: String) {
        textViewStepCount.setText(message)
    }

    override fun showStepGoal(message: String) {
        textViewStepGoal.setText(message)
    }

    override fun showProgress(stepGoal: Int, steps: Int) {
        val progress = if (stepGoal > 0) ((steps.toFloat() / stepGoal.toFloat()) * 100).toInt() else 0
        progressBar.progress = progress.coerceAtMost(100)
    }

    override fun showStreak(message: String) {
        textViewStreak.setText(message)
    }

    override fun showAchievementsScreen() {
        startActivity(Intent(this, AchievementsActivity::class.java))
    }

    override fun showProfileScreen() {
        startActivity(Intent(this, ProfileActivity::class.java))
    }

    override fun openNavSidePage() {
        drawer.openDrawer(GravityCompat.START)
    }

    override fun closeNavSidePage() {
        drawer.closeDrawers()
    }
}
