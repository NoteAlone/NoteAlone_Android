package com.notealone.app

import androidx.compose.runtime.Composable
import com.notealone.data.auth.model.UserRole
import com.notealone.presentation.auth.navigation.AuthNavHost
import com.notealone.presentation.counselor.navigation.CounselorNavHost
import com.notealone.presentation.user.navigation.UserNavHost

/**
 * 역할에 맞는 화면 묶음 하나만 보여 준다.
 *
 * 나머지 묶음은 아예 만들어지지 않아서, 다른 역할의 화면으로 이동할 방법이 없다.
 */
@Composable
fun NoteAloneApp(
    sessionState: SessionState,
    onRetryClick: () -> Unit
) {
    when (sessionState) {
        SessionState.Loading -> Unit
        SessionState.Error -> SessionErrorScreen(onRetryClick = onRetryClick)
        SessionState.LoggedOut -> AuthNavHost()
        is SessionState.LoggedIn -> when (sessionState.role) {
            UserRole.USER -> UserNavHost()
            UserRole.COUNSELOR -> CounselorNavHost()
        }
    }
}
