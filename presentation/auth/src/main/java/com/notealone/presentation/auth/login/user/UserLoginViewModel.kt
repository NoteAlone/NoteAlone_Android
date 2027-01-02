package com.notealone.presentation.auth.login.user

import androidx.lifecycle.viewModelScope
import com.notealone.core.ui.base.BaseViewModel
import com.notealone.data.auth.model.UserRole
import com.notealone.data.auth.repository.api.AuthRepository
import com.notealone.presentation.auth.login.user.UserLoginContract.Effect
import com.notealone.presentation.auth.login.user.UserLoginContract.Intent
import com.notealone.presentation.auth.login.user.UserLoginContract.State
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
internal class UserLoginViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : BaseViewModel<State, Intent, Effect>(State()) {

    override fun onIntent(intent: Intent) {
        when (intent) {
            Intent.LoginClick -> login()
        }
    }

    private fun login() {
        if (uiState.value.isLoading) return
        updateState { copy(isLoading = true) }

        viewModelScope.launch {
            try {
                authRepository.login(UserRole.USER)
            } catch (_: IOException) {
                sendEffect(Effect.ShowToast("로그인에 실패했어요. 다시 시도해 주세요."))
            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }
}
