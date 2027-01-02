package com.notealone.presentation.counselor.profile

import androidx.compose.runtime.Immutable

internal interface ProfileContract {

    @Immutable
    data class State(val isLoading: Boolean = false)

    sealed interface Intent {
        data object LogoutClick : Intent
    }

    // 로그아웃에 성공하면 :app이 화면을 바꾸므로 이동 Effect는 없다.
    sealed interface Effect {
        data class ShowToast(val message: String) : Effect
    }
}
