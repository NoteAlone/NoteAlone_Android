package com.notealone.presentation.user.mypage

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.notealone.core.ui.theme.NoteAloneTheme

@Composable
internal fun MyPageRoute(viewModel: MyPageViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(viewModel) {
        viewModel.uiEffect.collect { effect ->
            when (effect) {
                is MyPageContract.Effect.ShowToast ->
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    MyPageScreen(state = state, onIntent = viewModel::onIntent)
}

@Composable
private fun MyPageScreen(
    state: MyPageContract.State,
    onIntent: (MyPageContract.Intent) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "My 화면", style = MaterialTheme.typography.headlineSmall)
        TextButton(
            onClick = { onIntent(MyPageContract.Intent.LogoutClick) },
            enabled = !state.isLoading
        ) {
            Text("로그아웃")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MyPageScreenPreview() {
    NoteAloneTheme {
        MyPageScreen(state = MyPageContract.State(), onIntent = {})
    }
}
