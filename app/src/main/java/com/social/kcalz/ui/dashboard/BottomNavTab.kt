package com.social.kcalz.ui.dashboard

import com.social.kcalz.R

enum class BottomNavTab(
    val title: String,
    val iconRes: Int
) {
    HOME("Home", R.drawable.ic_home),
    PROGRESS("Progress", R.drawable.ic_chart_line),
    GROUPS("Groups", R.drawable.ic_users),
    PROFILE("Profile", R.drawable.ic_user_circle)
}
