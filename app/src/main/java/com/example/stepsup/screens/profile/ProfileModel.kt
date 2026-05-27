package com.example.stepsup.screens.profile

import com.example.stepsup.app.CustomApp

class ProfileModel(private val app: CustomApp) {
    fun getUser() : String{
        return app.registeredUser.username
    }

    fun getEmail() : String{
        return app.registeredUser.email
    }

    fun setNewGoal(goal:Int?){
        if(goal != null) app.stats.stepGoal = goal
    }
    fun checkGoalField(goal:Int?) : Boolean{
        if(goal == null) return false
        return true
    }

    fun validateGoalSetting(goal:Int?) : Boolean{
        if(goal != null) {
            if (goal < 0) return false
            return true
        }
        return false
    }

    fun setSteps(steps: Int) {
        app.stats.steps = 0
    }

    fun setStreak(streak: Int){
        app.stats.streak = 0
    }
}