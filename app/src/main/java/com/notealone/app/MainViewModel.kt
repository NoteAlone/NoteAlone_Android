package com.notealone.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.notealone.data.auth.model.UserRole
import com.notealone.data.auth.repository.api.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.retryWhen
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

sealed interface SessionState {
    /** 저장된 로그인 정보를 읽는 중 */
    data object Loading : SessionState

    /** 저장된 로그인 정보를 읽지 못함. 로그아웃된 것은 아니다. */
    data object Error : SessionState
    data object LoggedOut : SessionState
    data class LoggedIn(val role: UserRole) : SessionState
}

@HiltViewModel
class MainViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val retryCount = MutableStateFlow(0)

    @OptIn(ExperimentalCoroutinesApi::class)
    val sessionState: StateFlow<SessionState> = retryCount
        .flatMapLatest { readSession() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SessionState.Loading)

    fun retry() {
        retryCount.update { it + 1 }
    }

    private fun readSession(): Flow<SessionState> = authRepository.currentRole
        .map { role -> if (role == null) SessionState.LoggedOut else SessionState.LoggedIn(role) }
        .retryWhen { cause, attempt ->
            val canRetry = cause is IOException && attempt < MAX_RETRY
            if (canRetry) delay(RETRY_DELAY_MS)
            canRetry
        }
        .onStart { emit(SessionState.Loading) }
        .catch { cause -> if (cause is IOException) emit(SessionState.Error) else throw cause }

    private companion object {
        const val MAX_RETRY = 3
        const val RETRY_DELAY_MS = 300L
    }
}
