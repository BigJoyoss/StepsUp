package com.example.stepsup.screens.achievements

import android.widget.TextView

class AchievementsContract {
    interface View{
        fun showLockedAchievement(ID: Int)
        fun showUnlockedAchievement(ID: Int)

        fun showDashboardScreen()
        fun showProfileScreen()
        fun openNavSidePage()
        fun closeNavSidePage()
        fun showUnlockedAchievementBox(ID: Int)

    }

    interface Presenter{
        fun initializeStatus(achvmnt1ID: Int,
                      achvmnt2ID: Int,
                      achvmnt3ID: Int,
                      achvmnt4ID: Int,
                      achvmnt5ID: Int,
                             achvmnt1BoxId: Int,
                             achvmnt2BoxId: Int,
                             achvmnt3BoxId: Int,
                             achvmnt4BoxId: Int,
                             achvmnt5BoxId: Int,
        )
        fun displaySideNav()
        fun displayDashboardScreen()
        fun displayProfileScreen()
    }
}