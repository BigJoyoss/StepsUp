package com.example.stepsup.screens.profile

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.example.stepsup.R
import com.example.stepsup.app.CustomApp
import com.example.stepsup.screens.achievements.AchievementsActivity
import com.example.stepsup.screens.dashboard.DashboardActivity
import com.example.stepsup.screens.login.LoginActivity
import com.example.stepsup.utils.getEditTextValue
import com.example.stepsup.utils.toast

class ProfileActivity : Activity(), ProfileContract.View {
    lateinit var profilePresentor: ProfilePresentor
    lateinit var textViewProfileUsername: TextView
    lateinit var textViewProfileEmail: TextView
    lateinit var hamburger : Button
    lateinit var drawer: DrawerLayout
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)
        profilePresentor = ProfilePresentor(this, ProfileModel(application as CustomApp))

        textViewProfileUsername = findViewById<TextView>(R.id.tvProfileUsername)
        textViewProfileEmail = findViewById<TextView>(R.id.tvProfileEmail)

        profilePresentor.displayProfile()

        hamburger = findViewById<Button>(R.id.btnHamburger)
        drawer = findViewById<DrawerLayout>(R.id.drawerLayout)

        val btnDashboard = findViewById<TextView>(R.id.btnNavDashboard)
        val btnAchievements = findViewById<TextView>(R.id.btnNavAchievements)

        hamburger.setOnClickListener {
            profilePresentor.displaySideNav()
        }
        btnDashboard.setOnClickListener {
            profilePresentor.displayDashboardScreen()
        }
        btnAchievements.setOnClickListener {
            profilePresentor.displayAchievementsScreen()
        }

        val btnSaveGoal = findViewById<Button>(R.id.btnSaveGoal)
        val btnReset = findViewById<Button>(R.id.btnResetProgress)
        val btnLogOut = findViewById<Button>(R.id.btnLogout)


        btnSaveGoal.setOnClickListener {
            val input = getEditTextValue(R.id.etStepGoal)
            val goal = input.toIntOrNull()
            profilePresentor.saveNewStepGoal(goal)
        }

        btnReset.setOnClickListener {
            profilePresentor.resetAll()
        }

        btnLogOut.setOnClickListener {
            profilePresentor.logOut()
        }

    }

    override fun showUser(message: String) {
        textViewProfileUsername.setText(message)
    }

    override fun showEmail(message: String) {
        textViewProfileEmail.setText(message)
    }

    override fun showDashboardScreen() {
        startActivity(Intent(this, DashboardActivity::class.java))
    }

    override fun showAchievementsScreen() {
        startActivity(Intent(this, AchievementsActivity::class.java))
    }

    override fun openNavSidePage() {
        drawer.openDrawer(GravityCompat.START)
    }

    override fun closeNavSidePage() {
        drawer.closeDrawers()
    }

    override fun showEmptyGoal() {
        toast("Please enter a goal")
    }

    override fun showImpossibleGoal() {
        toast("How will you be doing that?")
    }

    override fun showNewGoalSaved() {
        toast("Goal saved!")
    }

    override fun successfulReset() {
        toast("Reset Everything!")
    }

    override fun showLogout() {
        toast("Goodbye!")
        startActivity(Intent(this, LoginActivity::class.java))
    }
}
