package com.notealone.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.notealone.core.ui.theme.NoteAloneTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        // 로그인 정보를 읽는 동안 빈 화면 대신 스플래시를 계속 보여 준다.
        splashScreen.setKeepOnScreenCondition { viewModel.sessionState.value == SessionState.Loading }
        enableEdgeToEdge()
        setContent {
            val sessionState by viewModel.sessionState.collectAsStateWithLifecycle()

            NoteAloneTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Box(Modifier.safeDrawingPadding()) {
                        NoteAloneApp(sessionState = sessionState, onRetryClick = viewModel::retry)
                    }
                }
            }
        }
    }
}
