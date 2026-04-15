package com.example.stepsup

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val prefs = getSharedPreferences("stepsup_prefs", MODE_PRIVATE)
        val username = prefs.getString("USERNAME", "-")
        val email = prefs.getString("EMAIL", "-")



        findViewById<TextView>(R.id.tvProfileUsername).text = username
        findViewById<TextView>(R.id.tvProfileEmail).text = email

        val hamburger = findViewById<Button>(R.id.btnHamburger)
        val drawer = findViewById<DrawerLayout>(R.id.drawerLayout)
        hamburger.setOnClickListener {
            drawer.openDrawer(GravityCompat.START)
        }
        findViewById<TextView>(R.id.btnNavDashboard).setOnClickListener {
            startActivity(Intent(this, DashboardActivity::class.java))
            drawer.closeDrawers()
        }
        findViewById<TextView>(R.id.btnNavAchievements).setOnClickListener {
            startActivity(Intent(this, AchievementsActivity::class.java))
            drawer.closeDrawers()
        }
        findViewById<TextView>(R.id.btnNavProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            drawer.closeDrawers()
        }


        val etStepGoal = findViewById<EditText>(R.id.etStepGoal)
        val btnLogOut = findViewById<Button>(R.id.btnLogout)
        val btnReset = findViewById<Button>(R.id.btnResetProgress)
        val btnSaveGoal = findViewById<Button>(R.id.btnSaveGoal)

        btnSaveGoal.setOnClickListener {
            val input = etStepGoal.text.toString().trim()
            val goal = input.toIntOrNull()

            if (goal == null) {
                Toast.makeText(this, "Please enter a goal", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (goal <= 0) {
                Toast.makeText(this, "How will you be doing that?", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val prefs = getSharedPreferences("stepsup_prefs", MODE_PRIVATE)
            prefs.edit().putInt("STEP_GOAL", goal).apply()

            Toast.makeText(this, "Goal saved!", Toast.LENGTH_SHORT).show()
        }



        btnReset.setOnClickListener {
            // Show confirmation dialog first so user doesn't accidentally reset
            android.app.AlertDialog.Builder(this)
                .setTitle("Reset All Progress")
                .setMessage("This will reset your step goal, streak, and all achievements. Are you sure?")
                .setPositiveButton("Reset") { _, _ ->
                    val prefs = getSharedPreferences("stepsup_prefs", MODE_PRIVATE)
                    prefs.edit()
                        .putInt("STEP_GOAL", 10000)
                        .putInt("STREAK", 0)
                        .putBoolean("ACH_1", false)
                        .putBoolean("ACH_2", false)
                        .putBoolean("ACH_3", false)
                        .putBoolean("ACH_4", false)
                        .putBoolean("ACH_5", false)
                        .apply()

                    Toast.makeText(this, "Progress reset!", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        btnLogOut.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

    }
}
