package com.aimon.app.bluechat.navigation

sealed class NavigationItem(
    var route: String,
    var title: String
) {
    object setup: NavigationItem(
        route = "setup",
        title = "setup"
    )
    object home: NavigationItem(
        route = "home",
        title = "home"
    )
}