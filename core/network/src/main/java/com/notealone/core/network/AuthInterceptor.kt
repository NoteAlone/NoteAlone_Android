package com.notealone.core.network

import com.notealone.core.localstorage.SessionStorage
import javax.inject.Inject
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

/** 저장된 토큰이 있으면 모든 요청에 자동으로 붙인다. */
internal class AuthInterceptor @Inject constructor(
    private val sessionStorage: SessionStorage
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        // OkHttp의 백그라운드 스레드에서 실행되므로 화면을 막지 않는다.
        val token = runBlocking { sessionStorage.accessToken.first() }
            ?: return chain.proceed(chain.request())

        return chain.proceed(
            chain.request().newBuilder()
                .header("Authorization", "Bearer $token")
                .build()
        )
    }
}
