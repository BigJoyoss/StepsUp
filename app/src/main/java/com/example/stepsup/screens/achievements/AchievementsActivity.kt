package com.example.stepsup.screens.achievements

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.example.stepsup.screens.profile.ProfileActivity
import com.example.stepsup.R
import com.example.stepsup.app.CustomApp
import com.example.stepsup.screens.dashboard.DashboardActivity
import com.example.stepsup.utils.setBackgroundColor
import com.example.stepsup.utils.setTextColor

class AchievementsActivity : Activity(), AchievementsContract.View {
    lateinit var achievementsPresenter: AchievementsPresenter
    lateinit var hamburger: Button
    lateinit var drawer: DrawerLayout
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_achievements)
        achievementsPresenter = AchievementsPresenter(this, AchievementsModel(application as CustomApp))

        val Ach1Id = R.id.tvAch1Status
        val Ach2Id = R.id.tvAch2Status
        val Ach3Id = R.id.tvAch3Status
        val Ach4Id = R.id.tvAch4Status
        val Ach5Id = R.id.tvAch5Status
        val Ach1BoxId = R.id.Ach1Box
        val Ach2BoxId = R.id.Ach2Box
        val Ach3BoxId = R.id.Ach3Box
        val Ach4BoxId = R.id.Ach4Box
        val Ach5BoxId = R.id.Ach5Box

        achievementsPresenter.initializeStatus(Ach1Id,Ach2Id,Ach3Id,Ach4Id,Ach5Id,Ach1BoxId,Ach2BoxId,Ach3BoxId,Ach4BoxId,Ach5BoxId)


        drawer = findViewById<DrawerLayout>(R.id.drawerLayout)
        hamburger = findViewById<Button>(R.id.btnHamburger)
        val btnDashboard = findViewById<TextView>(R.id.btnNavDashboard)
        val btnProfile = findViewById<TextView>(R.id.btnNavProfile)

        hamburger.setOnClickListener {
            achievementsPresenter.displaySideNav()
        }
        btnDashboard.setOnClickListener {
            achievementsPresenter.displayDashboardScreen()
        }
        btnProfile.setOnClickListener {
            achievementsPresenter.displayProfileScreen()
        }

    }

    override fun showLockedAchievement(ID: Int) {
        val tv = findViewById<TextView>(ID)
        tv.text = "Locked"
        setTextColor(tv,"#EE4B2B")

    }

    override fun showUnlockedAchievement(ID: Int) {
        val tv = findViewById<TextView>(ID)
        tv.text = "Unlocked"
        setTextColor(tv,"#4CAF50")
    }

    override fun showDashboardScreen() {
        startActivity(Intent(this, DashboardActivity::class.java))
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

    override fun showUnlockedAchievementBox(ID: Int) {
        val box = findViewById<LinearLayout>(ID)
        setBackgroundColor(box, R.drawable.green_box)
    }

}