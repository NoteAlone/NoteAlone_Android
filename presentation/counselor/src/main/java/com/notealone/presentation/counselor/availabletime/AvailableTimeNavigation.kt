package com.notealone.presentation.counselor.availabletime

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
internal data object AvailableTime

/** 가능한 시간 화면들. 가능한 시간에 화면을 추가할 때는 이 파일만 고치면 된다. */
internal fun NavGraphBuilder.availableTimeNavGraph() {
    composable<AvailableTime> { AvailableTimeScreen() }
}
