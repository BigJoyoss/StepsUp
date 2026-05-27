package com.example.stepsup.screens.dashboard

class DashboardContract {
    interface View{
        fun showWelcome(message: String)
        fun showSteps(message: String)
        fun showStepGoal(message: String)
        fun showProgress(stepGoal: Int, steps: Int)
        fun showStreak(message: String)

        fun showAchievementsScreen()
        fun showProfileScreen()
        fun openNavSidePage()
        fun closeNavSidePage()
    }
    interface Presenter{
        fun displayDashboard()
        fun displaySideNav()
        fun displayAchievementsScreen()
        fun displayProfileScreen()
    }
}