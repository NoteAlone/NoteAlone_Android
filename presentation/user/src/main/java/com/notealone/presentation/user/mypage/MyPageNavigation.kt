package com.notealone.presentation.user.mypage

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
internal data object MyPage

/** My 화면들. My에 화면을 추가할 때는 이 파일만 고치면 된다. */
internal fun NavGraphBuilder.myPageNavGraph() {
    composable<MyPage> { MyPageRoute() }
}
