package com.example.stepsup.screens.dashboard

import com.example.stepsup.app.CustomApp

class DashboardModel(private val app: CustomApp) {
    fun getUsername(): String{
        return app.registeredUser.username
    }

    fun getSteps(): Int{
        return app.stats.steps
    }
    fun getStepGoal(): Int{
        return app.stats.stepGoal
    }
    fun getStreak(): Int{
        return app.stats.streak
    }
}