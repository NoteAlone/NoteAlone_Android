package com.notealone.presentation.auth.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.notealone.presentation.auth.login.counselor.CounselorLoginRoute
import com.notealone.presentation.auth.login.user.UserLoginRoute
import com.notealone.presentation.auth.roleselect.RoleSelectScreen
import kotlinx.serialization.Serializable

@Serializable
private data object RoleSelect

@Serializable
private data object UserLogin

@Serializable
private data object CounselorLogin

/**
 * 로그인하지 않은 사람에게 보이는 화면들
 *
 * 로그인에 성공하면 저장된 역할이 바뀌고, :app이 그걸 보고 화면을 바꾼다.
 * 그래서 이 모듈은 일반 사용자/상담사 화면을 몰라도 된다.
 */
@Composable
fun AuthNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = RoleSelect) {
        composable<RoleSelect> {
            RoleSelectScreen(
                onUserClick = { navController.navigate(UserLogin) { launchSingleTop = true } },
                onCounselorClick = { navController.navigate(CounselorLogin) { launchSingleTop = true } }
            )
        }
        composable<UserLogin> { UserLoginRoute() }
        composable<CounselorLogin> { CounselorLoginRoute() }
    }
}
