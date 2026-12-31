package com.notealone.presentation.auth.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.notealone.core.ui.theme.NoteAloneTheme
import com.notealone.data.auth.model.UserRole

@Composable
internal fun CounselorLoginRoute(viewModel: LoginViewModel = hiltViewModel()) {
    CounselorLoginScreen(onLoginClick = { viewModel.login(UserRole.COUNSELOR) })
}

@Composable
private fun CounselorLoginScreen(
    onLoginClick: () -> Unit,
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
        Button(onClick = onLoginClick, modifier = Modifier.fillMaxWidth()) {
            Text("임시 로그인")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CounselorLoginScreenPreview() {
    NoteAloneTheme {
        CounselorLoginScreen(onLoginClick = {})
    }
}
