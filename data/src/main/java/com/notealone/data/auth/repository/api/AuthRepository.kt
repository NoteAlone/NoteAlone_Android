package com.notealone.data.auth.repository.api

import com.notealone.data.auth.model.UserRole
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    /** 로그인한 사람의 역할. 로그인하지 않았으면 null */
    val currentRole: Flow<UserRole?>

    suspend fun login(role: UserRole)

    suspend fun logout()
}
