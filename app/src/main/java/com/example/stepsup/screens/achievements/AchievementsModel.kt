package com.example.stepsup.screens.achievements

import com.example.stepsup.app.CustomApp

class AchievementsModel(private val app: CustomApp) {
    fun checkStatusOfFirstAchievement() : Boolean {
        if(app.stats.steps > 1000 || app.achvmnts.FirstStepsAchievement){
            app.achvmnts.FirstStepsAchievement = true
            return true
        }
        return false
    }

    fun checkStatusOfSecondAchievement() : Boolean {
        if(app.stats.streak >= 3 || app.achvmnts.ThreeDayStreakAchievement){
            app.achvmnts.ThreeDayStreakAchievement = true
            return true
        }
        return false
    }

    fun checkStatusOfThirdAchievement() : Boolean {
        if(app.stats.streak >= 7 || app.achvmnts.OneWeekStreakAchievement){
            app.achvmnts.OneWeekStreakAchievement = true
            return true
        }
        return false
    }

    fun checkStatusOfFourthAchievement() : Boolean {
        if(app.stats.streak >= 30 || app.achvmnts.OneMonthStreakAchievement){
            app.achvmnts.OneMonthStreakAchievement = true
            return true
        }
        return false
    }

    fun checkStatusOfFifthAchievement() : Boolean {
        if(app.stats.streak >= 60 || app.achvmnts.SixtyDayStreakAchievement){
            app.achvmnts.SixtyDayStreakAchievement = true
            return true
        }
        return false
    }
}