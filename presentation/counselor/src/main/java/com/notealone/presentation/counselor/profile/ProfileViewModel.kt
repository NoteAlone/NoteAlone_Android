package com.notealone.presentation.counselor.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.notealone.data.auth.repository.api.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
internal class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    fun logout() {
        viewModelScope.launch { authRepository.logout() }
    }
}
