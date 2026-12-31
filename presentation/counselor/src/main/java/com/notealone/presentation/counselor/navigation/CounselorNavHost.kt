package com.notealone.presentation.counselor.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.notealone.presentation.counselor.home.CounselorHomeRoute
import kotlinx.serialization.Serializable

@Serializable
private data object CounselorHome

/** 상담사에게만 보이는 화면들. 새 화면은 여기에 composable<...>로 추가한다. */
@Composable
fun CounselorNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = CounselorHome) {
        composable<CounselorHome> { CounselorHomeRoute() }
    }
}
