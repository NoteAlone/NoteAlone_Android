package com.notealone.data.auth.repository.impl

import com.notealone.core.localstorage.SessionStorage
import com.notealone.data.auth.model.UserRole
import com.notealone.data.auth.repository.api.AuthRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

internal class AuthRepositoryImpl @Inject constructor(
    private val sessionStorage: SessionStorage
) : AuthRepository {

    override val currentRole: Flow<UserRole?> = sessionStorage.role.map { saved ->
        UserRole.entries.find { it.name == saved }
    }

    // TODO: 임시 로그인. 서버 API가 나오면 요청을 보내고, 응답으로 받은 역할과 토큰을 저장한다.
    override suspend fun login(role: UserRole) {
        sessionStorage.save(role = role.name, accessToken = null)
    }

    override suspend fun logout() {
        sessionStorage.clear()
    }
}
