package com.notealone.presentation.counselor.profile

import androidx.lifecycle.viewModelScope
import com.notealone.core.ui.base.BaseViewModel
import com.notealone.data.auth.repository.api.AuthRepository
import com.notealone.presentation.counselor.profile.ProfileContract.Effect
import com.notealone.presentation.counselor.profile.ProfileContract.Intent
import com.notealone.presentation.counselor.profile.ProfileContract.State
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
internal class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : BaseViewModel<State, Intent, Effect>(State()) {

    override fun onIntent(intent: Intent) {
        when (intent) {
            Intent.LogoutClick -> logout()
        }
    }

    private fun logout() {
        if (uiState.value.isLoading) return
        updateState { copy(isLoading = true) }

        viewModelScope.launch {
            try {
                authRepository.logout()
            } catch (_: IOException) {
                sendEffect(Effect.ShowToast("로그아웃에 실패했어요. 다시 시도해 주세요."))
            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }
}
