package com.example.stepsup

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout

class AchievementsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_achievements)

        val prefs = getSharedPreferences("stepsup_prefs", MODE_PRIVATE)
        val username = prefs.getString("USERNAME", "User")
        val drawer = findViewById<DrawerLayout>(R.id.drawerLayout)
        val hamburger = findViewById<Button>(R.id.btnHamburger)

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

        fun setStatus(id: Int, key: String) {
            val tv = findViewById<TextView>(id)
            val unlocked = prefs.getBoolean(key, false)
            if (unlocked) {
                tv.text = "Unlocked"
                tv.setTextColor(android.graphics.Color.parseColor("#4CAF50"))
            } else {
                tv.text = "Locked"
                tv.setTextColor(android.graphics.Color.parseColor("#EE4B2B"))
            }
        }

        setStatus(R.id.tvAch1Status, "ACH_1")
        setStatus(R.id.tvAch2Status, "ACH_2")
        setStatus(R.id.tvAch3Status, "ACH_3")
        setStatus(R.id.tvAch4Status, "ACH_4")
        setStatus(R.id.tvAch5Status, "ACH_5")
    }
}