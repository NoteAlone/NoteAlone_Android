package com.notealone.presentation.user.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.notealone.core.ui.component.NoteAloneBottomBar
import com.notealone.presentation.user.counseling.counselingNavGraph
import com.notealone.presentation.user.diary.diaryNavGraph
import com.notealone.presentation.user.mypage.myPageNavGraph
import com.notealone.presentation.user.report.reportNavGraph

/** 일반 사용자에게만 보이는 화면들 */
@Composable
fun UserNavHost() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val selectedIndex = UserTab.entries.indexOfFirst { tab ->
        backStackEntry?.destination?.hasRoute(tab.route::class) == true
    }

    Column(modifier = Modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = UserTab.entries.first().route,
            modifier = Modifier.weight(1f)
        ) {
            diaryNavGraph()
            reportNavGraph()
            counselingNavGraph()
            myPageNavGraph()
        }

        // 탭 첫 화면에서만 하단 탭을 보여 준다. (일기 쓰기 같은 안쪽 화면에서는 숨김)
        if (selectedIndex != -1) {
            NoteAloneBottomBar(
                labels = UserTab.entries.map { it.label },
                selectedIndex = selectedIndex,
                onTabClick = { index ->
                    navController.navigate(UserTab.entries[index].route) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}
