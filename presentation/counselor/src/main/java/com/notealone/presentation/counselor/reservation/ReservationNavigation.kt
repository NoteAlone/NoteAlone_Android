package com.notealone.presentation.counselor.reservation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
internal data object Reservation

/** 예약 화면들. 예약에 화면을 추가할 때는 이 파일만 고치면 된다. */
internal fun NavGraphBuilder.reservationNavGraph() {
    composable<Reservation> { ReservationScreen() }
}
