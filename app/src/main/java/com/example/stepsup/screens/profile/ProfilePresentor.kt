package com.example.stepsup.screens.profile

class ProfilePresentor(
    private val view: ProfileContract.View,
    private val model: ProfileModel
) : ProfileContract.Presenter{
    override fun displayProfile() {
        view.showUser(model.getUser())
        view.showEmail(model.getEmail())
    }

    override fun displaySideNav() {
        view.openNavSidePage()
    }

    override fun displayDashboardScreen() {
        view.closeNavSidePage()
        view.showDashboardScreen()
    }

    override fun displayAchievementsScreen() {
        view.closeNavSidePage()
        view.showAchievementsScreen()
    }

    override fun saveNewStepGoal(goal: Int?) {
        if (model.checkGoalField(goal)) {
            if (model.validateGoalSetting(goal)) {
                view.showNewGoalSaved()
                model.setNewGoal(goal)
            }else{
                view.showImpossibleGoal()
            }
        }else{
            view.showEmptyGoal()
        }


    }

    override fun resetAll() {
        model.setNewGoal(0)
        model.setSteps(0)
        model.setStreak(0)
        view.successfulReset()
    }

    override fun logOut() {
        view.showLogout()
    }


}