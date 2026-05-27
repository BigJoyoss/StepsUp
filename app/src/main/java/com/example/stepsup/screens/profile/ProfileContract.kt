package com.example.stepsup.screens.profile

class ProfileContract {
    interface View{
        fun showUser(message: String)
        fun showEmail(message: String)
        fun showDashboardScreen()
        fun showAchievementsScreen()
        fun openNavSidePage()
        fun closeNavSidePage()
        fun showEmptyGoal()
        fun showImpossibleGoal()
        fun showNewGoalSaved()
        fun successfulReset()
        fun showLogout()
    }
    interface Presenter{
        fun displayProfile()
        fun displaySideNav()
        fun displayDashboardScreen()
        fun displayAchievementsScreen()
        fun saveNewStepGoal(goal:Int?)
        fun resetAll()
        fun logOut()
    }
}