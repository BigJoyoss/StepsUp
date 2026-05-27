package com.example.stepsup.screens.achievements

class AchievementsPresenter(
    private val view: AchievementsContract.View,
    private val model: AchievementsModel
) : AchievementsContract.Presenter {
    override fun initializeStatus(
        ID1: Int,
        ID2: Int,
        ID3: Int,
        ID4: Int,
        ID5: Int,
        ID6: Int,
        ID7: Int,
        ID8: Int,
        ID9: Int,
        ID10: Int
    ) {

        if(model.checkStatusOfFirstAchievement()){
            view.showUnlockedAchievement(ID1)
            view.showUnlockedAchievementBox(ID6)
        }else{
            view.showLockedAchievement(ID1)
        }

        if(model.checkStatusOfSecondAchievement()){
            view.showUnlockedAchievement(ID2)
            view.showUnlockedAchievementBox(ID7)
        }else{
            view.showLockedAchievement(ID2)
        }

        if(model.checkStatusOfThirdAchievement()){
            view.showUnlockedAchievement(ID3)
            view.showUnlockedAchievementBox(ID8)
        }else{
            view.showLockedAchievement(ID3)
        }

        if(model.checkStatusOfFourthAchievement()){
            view.showUnlockedAchievement(ID4)
            view.showUnlockedAchievementBox(ID9)
        }else{
            view.showLockedAchievement(ID4)
        }

        if(model.checkStatusOfFifthAchievement()){
            view.showUnlockedAchievement(ID5)
            view.showUnlockedAchievementBox(ID10)
        }else{
            view.showLockedAchievement(ID5)
        }

    }

    override fun displaySideNav() {
        view.openNavSidePage()
    }

    override fun displayDashboardScreen() {
        view.closeNavSidePage()
        view.showDashboardScreen()
    }

    override fun displayProfileScreen() {
        view.closeNavSidePage()
        view.showProfileScreen()
    }
}