package com.notealone.presentation.counselor.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.notealone.data.auth.repository.api.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
internal class CounselorHomeViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    fun logout() {
        viewModelScope.launch { authRepository.logout() }
    }
}
