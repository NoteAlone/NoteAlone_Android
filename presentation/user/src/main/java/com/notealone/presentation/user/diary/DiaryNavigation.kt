package com.notealone.presentation.user.diary

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
internal data object Diary

/** 일기 화면들. 일기에 화면을 추가할 때는 이 파일만 고치면 된다. */
internal fun NavGraphBuilder.diaryNavGraph() {
    composable<Diary> { DiaryScreen() }
}
