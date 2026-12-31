package com.notealone.presentation.auth.login.counselor

import androidx.compose.runtime.Immutable

/** 전화번호 인증을 붙이면 전화번호를 State에 추가한다. */
internal interface CounselorLoginContract {

    @Immutable
    data class State(val isLoading: Boolean = false)

    sealed interface Intent {
        data object LoginClick : Intent
    }

    // 로그인에 성공하면 저장된 역할을 보고 :app이 화면을 바꾸므로 이동 Effect는 없다.
    sealed interface Effect {
        data class ShowToast(val message: String) : Effect
    }
}
