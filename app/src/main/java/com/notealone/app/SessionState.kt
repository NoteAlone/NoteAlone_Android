package com.notealone.app

import com.notealone.data.auth.model.UserRole

/** 앱을 켰을 때의 로그인 상태. 어떤 화면을 보여 줄지 정한다. */
sealed interface SessionState {
    /** 저장된 로그인 정보를 읽는 중 */
    data object Loading : SessionState

    /** 저장된 로그인 정보를 읽지 못함. 로그아웃된 것은 아니다. */
    data object Error : SessionState
    data object LoggedOut : SessionState
    data class LoggedIn(val role: UserRole) : SessionState
}
