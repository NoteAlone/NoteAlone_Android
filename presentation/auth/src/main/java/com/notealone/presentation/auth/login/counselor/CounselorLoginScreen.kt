package com.notealone.presentation.auth.login.counselor

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.notealone.core.ui.theme.NoteAloneTheme

@Composable
internal fun CounselorLoginRoute(viewModel: CounselorLoginViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(viewModel) {
        viewModel.uiEffect.collect { effect ->
            when (effect) {
                is CounselorLoginContract.Effect.ShowToast ->
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    CounselorLoginScreen(state = state, onIntent = viewModel::onIntent)
}

@Composable
private fun CounselorLoginScreen(
    state: CounselorLoginContract.State,
    onIntent: (CounselorLoginContract.Intent) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "상담사 로그인", style = MaterialTheme.typography.headlineSmall)
        Button(
            onClick = { onIntent(CounselorLoginContract.Intent.LoginClick) },
            modifier = Modifier.fillMaxWidth(),
            enabled = !state.isLoading
        ) {
            Text("임시 로그인")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CounselorLoginScreenPreview() {
    NoteAloneTheme {
        CounselorLoginScreen(state = CounselorLoginContract.State(), onIntent = {})
    }
}
