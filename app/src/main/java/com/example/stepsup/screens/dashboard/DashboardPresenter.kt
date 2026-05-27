package com.example.stepsup.screens.dashboard

class DashboardPresenter(
    private val view: DashboardContract.View,
    private val model: DashboardModel
) : DashboardContract.Presenter{
    override fun displayDashboard() {
        val username = model.getUsername()
        val steps = model.getSteps()
        val stepGoal = model.getStepGoal()
        val streak = model.getStreak()

        if(username.isNotEmpty()){
            view.showWelcome("Welcome back, $username!")
        }else {
            view.showWelcome("Welcome back, user!")
        }

        view.showSteps("$steps")
        view.showStepGoal("Goal: $stepGoal steps")
        view.showProgress(stepGoal,steps)
        view.showStreak("$streak day/s")
    }

    override fun displaySideNav() {
        view.openNavSidePage()
    }

    override fun displayAchievementsScreen() {
        view.closeNavSidePage()
        view.showAchievementsScreen()
    }

    override fun displayProfileScreen() {
        view.closeNavSidePage()
        view.showProfileScreen()
    }

}