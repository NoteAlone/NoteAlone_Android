package com.notealone.presentation.counselor.profile

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
internal data object Profile

/** 내 소개 화면들. 내 소개에 화면을 추가할 때는 이 파일만 고치면 된다. */
internal fun NavGraphBuilder.profileNavGraph() {
    composable<Profile> { ProfileRoute() }
}
