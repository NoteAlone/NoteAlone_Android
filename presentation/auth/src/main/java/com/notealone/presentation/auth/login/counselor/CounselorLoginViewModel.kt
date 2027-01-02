package com.notealone.presentation.auth.login.counselor

import androidx.lifecycle.viewModelScope
import com.notealone.core.ui.base.BaseViewModel
import com.notealone.data.auth.model.UserRole
import com.notealone.data.auth.repository.api.AuthRepository
import com.notealone.presentation.auth.login.counselor.CounselorLoginContract.Effect
import com.notealone.presentation.auth.login.counselor.CounselorLoginContract.Intent
import com.notealone.presentation.auth.login.counselor.CounselorLoginContract.State
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
internal class CounselorLoginViewModel @Inject constructor(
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
                authRepository.login(UserRole.COUNSELOR)
            } catch (_: IOException) {
                sendEffect(Effect.ShowToast("로그인에 실패했어요. 다시 시도해 주세요."))
            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }
}
