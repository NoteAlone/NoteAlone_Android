package com.notealone.presentation.counselor.navigation

import com.notealone.presentation.counselor.availabletime.AvailableTime
import com.notealone.presentation.counselor.profile.Profile
import com.notealone.presentation.counselor.reservation.Reservation

/** 상담사 하단 탭. 적힌 순서대로 보이고, 맨 위가 첫 화면이다. */
internal enum class CounselorTab(val label: String, val route: Any) {
    RESERVATION("예약", Reservation),
    AVAILABLE_TIME("가능한 시간", AvailableTime),
    PROFILE("내 소개", Profile)
}
