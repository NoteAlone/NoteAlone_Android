package com.notealone.presentation.user.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.notealone.presentation.user.home.UserHomeRoute
import kotlinx.serialization.Serializable

@Serializable
private data object UserHome

/** 일반 사용자에게만 보이는 화면들. 새 화면은 여기에 composable<...>로 추가한다. */
@Composable
fun UserNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = UserHome) {
        composable<UserHome> { UserHomeRoute() }
    }
}
