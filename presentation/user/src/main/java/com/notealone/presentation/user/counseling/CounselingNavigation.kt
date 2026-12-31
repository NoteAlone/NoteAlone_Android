package com.notealone.presentation.user.counseling

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
internal data object Counseling

/** 상담 화면들. 상담에 화면을 추가할 때는 이 파일만 고치면 된다. */
internal fun NavGraphBuilder.counselingNavGraph() {
    composable<Counseling> { CounselingScreen() }
}
