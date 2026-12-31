package com.notealone.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.notealone.data.auth.model.UserRole
import com.notealone.data.auth.repository.api.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

sealed interface SessionState {
    /** 저장된 로그인 정보를 읽는 중 */
    data object Loading : SessionState
    data object LoggedOut : SessionState
    data class LoggedIn(val role: UserRole) : SessionState
}

@HiltViewModel
class MainViewModel @Inject constructor(
    authRepository: AuthRepository
) : ViewModel() {

    val sessionState: StateFlow<SessionState> = authRepository.currentRole
        .map { role -> if (role == null) SessionState.LoggedOut else SessionState.LoggedIn(role) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SessionState.Loading)
}
